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
    private final Set<ReloadableEntry> entries;

    @Inject
    public ReloadService(@Named("Battlegrounds") Logger logger) {
        this.logger = logger;
        this.entries = new HashSet<>();
    }

    public List<String> getReloadTaskNames() {
        return entries.stream().map(ReloadableEntry::name).toList();
    }

    public void register(ReloadableEntry entry) {
        entries.add(entry);
    }

    public void reload(String name) {
        ReloadableEntry entry = entries.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);

        if (entry == null) {
            return;
        }

        this.reload(entry);
    }

    public void reloadAll() {
        entries.stream().sorted(Comparator.comparingInt(ReloadableEntry::priority)).forEach(this::reload);
    }

    private void reload(ReloadableEntry entry) {
        logger.info("Attempting to reload component " + entry.name());

        entry.component().reload();

        logger.info("Successfully reloaded component " + entry.name());
    }
}
