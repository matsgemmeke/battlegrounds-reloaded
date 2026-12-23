package nl.matsgemmeke.battlegrounds.reload;

/**
 * Performs the reload of a single part of the plugin, such as a configuration file or a manager.
 */
public interface Reloader {

    /**
     * Reloads the part of the plugin this reloader is responsible for.
     */
    void reload();
}
