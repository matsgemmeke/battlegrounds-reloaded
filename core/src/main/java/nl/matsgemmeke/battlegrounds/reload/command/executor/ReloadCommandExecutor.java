package nl.matsgemmeke.battlegrounds.reload.command.executor;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.i18n.Replacement;
import nl.matsgemmeke.battlegrounds.i18n.TranslationKey;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadResult;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import org.bukkit.command.CommandSender;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class ReloadCommandExecutor {

    private final Logger logger;
    private final ReloadService reloadService;
    private final Translator translator;

    @Inject
    public ReloadCommandExecutor(@Named("Battlegrounds") Logger logger, ReloadService reloadService, Translator translator) {
        this.logger = logger;
        this.reloadService = reloadService;
        this.translator = translator;
    }

    public void reloadAll(CommandSender sender) {
        List<ReloadResult> results = reloadService.reloadAll();
        List<ReloadResult> failedResults = results.stream().filter(result -> !result.success()).toList();

        if (failedResults.isEmpty()) {
            translator.translateMessage(TranslationKey.RELOAD_ALL_SUCCESS.getPath()).ifPresent(message -> message.send(sender));
        } else {
            String targets = failedResults.stream()
                    .map(ReloadResult::name)
                    .collect(Collectors.joining(", "));
            Replacement targetsReplacement = Replacement.parsed("targets", targets);

            translator.translateMessage(TranslationKey.RELOAD_ALL_FAILED.getPath(), targetsReplacement).ifPresent(message -> message.send(sender));

            failedResults.forEach(result -> logger.log(Level.SEVERE, "Failed to reload entry " + result.name(), result.exception()));
        }
    }

    public void reload(CommandSender sender, String target) {
        ReloadResult reloadResult = reloadService.reload(target);
        Replacement targetReplacement = Replacement.parsed("target", reloadResult.name());

        if (reloadResult.success()) {
            translator.translateMessage(TranslationKey.RELOAD_TARGET_SUCCESS.getPath(), targetReplacement).ifPresent(message -> message.send(sender));
        } else {
            translator.translateMessage(TranslationKey.RELOAD_TARGET_FAILED.getPath(), targetReplacement).ifPresent(message -> message.send(sender));

            logger.log(Level.SEVERE, "Failed to reload entry " + reloadResult.name(), reloadResult.exception());
        }
    }
}
