package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.PaperCommandManager;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.CommandExtension;
import nl.matsgemmeke.battlegrounds.reload.command.completion.ReloadTargetCommandCompletionHandler;

public class ReloadCommandExtension implements CommandExtension {

    private final ReloadCommand reloadCommand;
    private final ReloadTargetCommandCompletionHandler reloadTargetCommandCompletionHandler;

    @Inject
    public ReloadCommandExtension(ReloadCommand reloadCommand, ReloadTargetCommandCompletionHandler reloadTargetCommandCompletionHandler) {
        this.reloadCommand = reloadCommand;
        this.reloadTargetCommandCompletionHandler = reloadTargetCommandCompletionHandler;
    }

    @Override
    public void configure(PaperCommandManager commandManager) {
        commandManager.registerCommand(reloadCommand);

        var commandCompletions = commandManager.getCommandCompletions();
        commandCompletions.registerCompletion("reload-targets", reloadTargetCommandCompletionHandler);
    }
}
