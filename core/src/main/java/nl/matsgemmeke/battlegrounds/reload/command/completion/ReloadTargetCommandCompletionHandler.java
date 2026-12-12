package nl.matsgemmeke.battlegrounds.reload.command.completion;

import co.aikar.commands.BukkitCommandCompletionContext;
import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.command.CommandCompletionHandler;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

import java.util.Collection;

public class ReloadTargetCommandCompletionHandler implements CommandCompletionHandler {

    private final ReloadService reloadService;

    @Inject
    public ReloadTargetCommandCompletionHandler(ReloadService reloadService) {
        this.reloadService = reloadService;
    }

    @Override
    public Collection<String> getCompletions(BukkitCommandCompletionContext context) {
        return reloadService.getReloadEntryNames();
    }
}
