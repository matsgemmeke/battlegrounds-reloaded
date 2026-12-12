package nl.matsgemmeke.battlegrounds.configuration.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;

public class ConfigReloadProvider implements Provider<ConfigReload> {

    private final ConfigurationFile configurationFile;
    private final ReloadService reloadService;

    @Inject
    public ConfigReloadProvider(@Named("config") ConfigurationFile configurationFile, ReloadService reloadService) {
        this.configurationFile = configurationFile;
        this.reloadService = reloadService;
    }

    @Override
    public ConfigReload get() {
        ConfigReload configReload = new ConfigReload(configurationFile);
        ReloadableEntry reloadableEntry = new ReloadableEntry("config", 1, configReload);

        reloadService.register(reloadableEntry);

        return configReload;
    }
}
