package nl.matsgemmeke.battlegrounds.configuration.reload;

import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class ConfigReloader implements Reloader {

    private final ConfigurationFile configurationFile;

    public ConfigReloader(@Named("Battlegrounds") ConfigurationFile configurationFile) {
        this.configurationFile = configurationFile;
    }

    @Override
    public void reload() {
        configurationFile.load();
    }
}
