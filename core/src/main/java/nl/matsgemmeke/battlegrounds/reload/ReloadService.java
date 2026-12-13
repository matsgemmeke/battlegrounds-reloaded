package nl.matsgemmeke.battlegrounds.reload;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReloadService {

    private final Set<ReloadEntry> entries;

    public ReloadService() {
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

    public ReloadResult reload(String name) {
        ReloadEntry entry = entries.stream()
                .filter(e -> e.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new ReloadEntryNotFoundException("A reload entry by the name of \"%s\" doesn’t exist".formatted(name)));

        return this.reload(entry);
    }

    public List<ReloadResult> reloadAll() {
        return entries.stream()
                .sorted(Comparator.comparingInt(ReloadEntry::priority))
                .map(this::reload)
                .toList();
    }

    private ReloadResult reload(ReloadEntry entry) {
        try {
            entry.reloader().reload();
            return ReloadResult.success(entry.name());
        } catch (Exception ex) {
            return ReloadResult.failure(entry.name(), ex);
        }
    }
}
