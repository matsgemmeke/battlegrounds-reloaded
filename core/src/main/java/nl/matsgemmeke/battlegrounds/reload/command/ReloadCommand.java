package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.reload.command.executor.ReloadCommandExecutor;
import org.bukkit.command.CommandSender;

@Subcommand("reload")
@CommandAlias("battlegrounds|bg|battle")
@CommandPermission("battlegrounds.reload")
public class ReloadCommand extends BaseCommand {

    private final ReloadCommandExecutor reloadCommandExecutor;

    @Inject
    public ReloadCommand(ReloadCommandExecutor reloadCommandExecutor) {
        this.reloadCommandExecutor = reloadCommandExecutor;
    }

    @Default
    @Syntax("<target>")
    @CommandCompletion("@reload-targets @nothing")
    public void onDefault(CommandSender sender, @Optional @Conditions("existent-reload-target") String target) {
        if (target == null) {
            reloadCommandExecutor.reloadAll(sender);
        } else {
            reloadCommandExecutor.reload(sender, target);
        }
    }
}
