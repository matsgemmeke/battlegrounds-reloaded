package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.PaperCommandManager;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.CommandExtension;
import nl.matsgemmeke.battlegrounds.reload.command.completion.ReloadTaskCommandCompletionHandler;

public class ReloadCommandExtension implements CommandExtension {

    private final ReloadCommand reloadCommand;
    private final ReloadTaskCommandCompletionHandler reloadTaskCommandCompletionHandler;

    @Inject
    public ReloadCommandExtension(ReloadCommand reloadCommand, ReloadTaskCommandCompletionHandler reloadTaskCommandCompletionHandler) {
        this.reloadCommand = reloadCommand;
        this.reloadTaskCommandCompletionHandler = reloadTaskCommandCompletionHandler;
    }

    @Override
    public void configure(PaperCommandManager commandManager) {
        commandManager.registerCommand(reloadCommand);

        var commandCompletions = commandManager.getCommandCompletions();
        commandCompletions.registerCompletion("reload-tasks", reloadTaskCommandCompletionHandler);
    }
}
