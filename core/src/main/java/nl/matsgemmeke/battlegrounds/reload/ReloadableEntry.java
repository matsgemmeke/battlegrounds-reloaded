package nl.matsgemmeke.battlegrounds.reload;

public record ReloadableEntry(String name, int priority, Reloader reloader) {
}
