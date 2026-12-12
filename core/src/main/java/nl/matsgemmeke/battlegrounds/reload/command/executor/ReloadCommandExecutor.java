package nl.matsgemmeke.battlegrounds.reload.command.executor;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import org.bukkit.command.CommandSender;

public class ReloadCommandExecutor {

    private final ReloadService reloadService;
    private final Translator translator;

    @Inject
    public ReloadCommandExecutor(ReloadService reloadService, Translator translator) {
        this.reloadService = reloadService;
        this.translator = translator;
    }

    public void reloadAll(CommandSender sender) {
        reloadService.reloadAll();
    }

    public void reload(CommandSender sender, String reloadTask) {
        sender.sendMessage("hi");
    }
}
