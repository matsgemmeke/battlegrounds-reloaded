package nl.matsgemmeke.battlegrounds.reload;

public record ReloadableEntry(String name, int priority, Reloadable component) {
}
