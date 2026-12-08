package nl.matsgemmeke.battlegrounds.reload;

import com.google.inject.Inject;
import com.google.inject.name.Named;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class ReloadManager {

    private final Logger logger;
    private final Map<String, Reloadable> reloadables;

    @Inject
    public ReloadManager(@Named("Battlegrounds") Logger logger) {
        this.logger = logger;
        this.reloadables = new HashMap<>();
    }

    public void register(Reloadable reloadable) {
        reloadables.put(reloadable.name().toLowerCase(), reloadable);
    }

    public void reload(String name) {
        Reloadable reloadable = reloadables.get(name.toLowerCase());

        if (reloadable == null) {
            return;
        }

        this.reload(reloadable);
    }

    public void reloadAll() {
        reloadables.values().forEach(this::reload);
    }

    private void reload(Reloadable reloadable) {
        logger.info("Attempting to reload component " + reloadable.name());

        reloadable.reload();

        logger.info("Successfully reloaded component " + reloadable.name());
    }
}
