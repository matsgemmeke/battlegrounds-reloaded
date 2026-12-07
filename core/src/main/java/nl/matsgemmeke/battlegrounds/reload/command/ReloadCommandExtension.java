package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.PaperCommandManager;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.CommandExtension;

public class ReloadCommandExtension implements CommandExtension {

    private final ReloadCommand reloadCommand;

    @Inject
    public ReloadCommandExtension(ReloadCommand reloadCommand) {
        this.reloadCommand = reloadCommand;
    }

    @Override
    public void configure(PaperCommandManager commandManager) {
        commandManager.registerCommand(reloadCommand);
    }
}
