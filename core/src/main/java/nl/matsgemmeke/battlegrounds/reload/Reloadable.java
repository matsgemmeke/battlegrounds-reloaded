package nl.matsgemmeke.battlegrounds.reload;

/**
 * Represents a reloadable component.
 */
public interface Reloadable {

    /**
     * Returns the reloadable component name.
     *
     * @return the name
     */
    String name();

    /**
     * Performs a reload on the component.
     */
    void reload();
}
