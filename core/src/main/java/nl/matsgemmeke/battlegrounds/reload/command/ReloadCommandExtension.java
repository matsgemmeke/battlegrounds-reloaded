package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.PaperCommandManager;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.CommandExtension;
import nl.matsgemmeke.battlegrounds.reload.command.completion.ReloadTargetCommandCompletionHandler;
import nl.matsgemmeke.battlegrounds.reload.command.condition.ExistentReloadTargetCondition;

public class ReloadCommandExtension implements CommandExtension {

    private final ExistentReloadTargetCondition existentReloadTargetCondition;
    private final ReloadCommand reloadCommand;
    private final ReloadTargetCommandCompletionHandler reloadTargetCommandCompletionHandler;

    @Inject
    public ReloadCommandExtension(
            ExistentReloadTargetCondition existentReloadTargetCondition,
            ReloadCommand reloadCommand,
            ReloadTargetCommandCompletionHandler reloadTargetCommandCompletionHandler
    ) {
        this.existentReloadTargetCondition = existentReloadTargetCondition;
        this.reloadCommand = reloadCommand;
        this.reloadTargetCommandCompletionHandler = reloadTargetCommandCompletionHandler;
    }

    @Override
    public void configure(PaperCommandManager commandManager) {
        commandManager.registerCommand(reloadCommand);

        var commandCompletions = commandManager.getCommandCompletions();
        commandCompletions.registerCompletion("reload-targets", reloadTargetCommandCompletionHandler);

        var commandConditions = commandManager.getCommandConditions();
        commandConditions.addCondition(String.class, "existent-reload-target", existentReloadTargetCondition);
    }
}
