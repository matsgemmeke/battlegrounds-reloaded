package nl.matsgemmeke.battlegrounds.reload;

import com.google.inject.Inject;
import com.google.inject.name.Named;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

public class ReloadService {

    private final Logger logger;
    private final Set<ReloadEntry> entries;

    @Inject
    public ReloadService(@Named("Battlegrounds") Logger logger) {
        this.logger = logger;
        this.entries = new HashSet<>();
    }

    public boolean exists(String name) {
        return entries.stream().anyMatch(entry -> entry.name().equalsIgnoreCase(name));
    }

    public List<String> getReloadEntryNames() {
        return entries.stream().map(ReloadEntry::name).toList();
    }

    public void register(ReloadEntry entry) {
        entries.add(entry);
    }

    public void reload(String name) {
        ReloadEntry entry = entries.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);

        if (entry == null) {
            return;
        }

        this.reload(entry);
    }

    public void reloadAll() {
        entries.stream().sorted(Comparator.comparingInt(ReloadEntry::priority)).forEach(this::reload);
    }

    private void reload(ReloadEntry entry) {
        logger.info("Attempting to reload " + entry.name());

        entry.reloader().reload();

        logger.info("Successfully reloaded " + entry.name());
    }
}
