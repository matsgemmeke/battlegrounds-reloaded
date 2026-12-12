package nl.matsgemmeke.battlegrounds.configuration.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;

public class ConfigReloaderProvider implements Provider<ConfigReloader> {

    private final ConfigurationFile configurationFile;
    private final ReloadService reloadService;

    @Inject
    public ConfigReloaderProvider(@Named("config") ConfigurationFile configurationFile, ReloadService reloadService) {
        this.configurationFile = configurationFile;
        this.reloadService = reloadService;
    }

    @Override
    public ConfigReloader get() {
        ConfigReloader configReloader = new ConfigReloader(configurationFile);
        ReloadableEntry reloadableEntry = new ReloadableEntry("config", 1, configReloader);

        reloadService.register(reloadableEntry);

        return configReloader;
    }
}
