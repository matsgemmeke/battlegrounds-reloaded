package nl.matsgemmeke.battlegrounds.reload.command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.configuration.BattlegroundsConfiguration;
import nl.matsgemmeke.battlegrounds.reload.command.executor.ReloadCommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Subcommand("reload")
@CommandAlias("battlegrounds|bg|battle")
@CommandPermission("battlegrounds.reload")
public class ReloadCommand extends BaseCommand {

    private final BattlegroundsConfiguration battlegroundsConfiguration;
    private final ReloadCommandExecutor reloadCommandExecutor;

    @Inject
    public ReloadCommand(BattlegroundsConfiguration battlegroundsConfiguration, ReloadCommandExecutor reloadCommandExecutor) {
        this.battlegroundsConfiguration = battlegroundsConfiguration;
        this.reloadCommandExecutor = reloadCommandExecutor;
    }

    @Default
    public void onDefault(CommandSender sender) {
        reloadCommandExecutor.execute(sender);
    }

    @Subcommand("test")
    public void onTest(Player player) {
        player.sendMessage(battlegroundsConfiguration.getLanguage());
    }
}
