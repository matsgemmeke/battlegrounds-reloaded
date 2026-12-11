package nl.matsgemmeke.battlegrounds.configuration.reload;

import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.Reloadable;

public class ConfigReload implements Reloadable {

    private final ConfigurationFile configurationFile;

    public ConfigReload(@Named("Battlegrounds") ConfigurationFile configurationFile) {
        this.configurationFile = configurationFile;
    }

    @Override
    public String name() {
        return "config";
    }

    @Override
    public void reload() {
        configurationFile.load();
    }
}
