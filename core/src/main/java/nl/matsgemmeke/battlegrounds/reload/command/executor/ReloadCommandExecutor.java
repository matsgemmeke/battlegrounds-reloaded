package nl.matsgemmeke.battlegrounds.reload.command.executor;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.reload.ReloadManager;
import org.bukkit.command.CommandSender;

public class ReloadCommandExecutor {

    private final ReloadManager reloadManager;
    private final Translator translator;

    @Inject
    public ReloadCommandExecutor(ReloadManager reloadManager, Translator translator) {
        this.reloadManager = reloadManager;
        this.translator = translator;
    }

    public void execute(CommandSender sender) {
        reloadManager.reloadAll();
    }
}
