package nl.matsgemmeke.battlegrounds.reload.command.condition;

import co.aikar.commands.BukkitCommandExecutionContext;
import co.aikar.commands.BukkitCommandIssuer;
import co.aikar.commands.ConditionContext;
import co.aikar.commands.ConditionFailedException;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.condition.ParameterCondition;
import nl.matsgemmeke.battlegrounds.i18n.Replacement;
import nl.matsgemmeke.battlegrounds.i18n.TranslationKey;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class ExistentReloadTargetCondition implements ParameterCondition<String> {

    private final ReloadService reloadService;
    private final Translator translator;

    @Inject
    public ExistentReloadTargetCondition(ReloadService reloadService, Translator translator) {
        this.reloadService = reloadService;
        this.translator = translator;
    }

    @Override
    public void validateCondition(ConditionContext<BukkitCommandIssuer> context, BukkitCommandExecutionContext execContext, String target) {
        if (target == null || reloadService.exists(target)) {
            return;
        }

        Replacement targetReplacement = Replacement.parsed("target", target);

        throw translator.translateLegacyText(TranslationKey.RELOAD_TARGET_NOT_EXISTS.getPath(), targetReplacement)
                .map(ConditionFailedException::new)
                .orElseGet(ConditionFailedException::new);
    }
}
