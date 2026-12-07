package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Subcommand;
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
    public void onDefault(CommandSender sender) {
        reloadCommandExecutor.execute(sender);
    }
}
