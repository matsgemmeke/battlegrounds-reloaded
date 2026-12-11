package nl.matsgemmeke.battlegrounds.configuration.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.ReloadManager;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;

public class ConfigReloadProvider implements Provider<ConfigReload> {

    private final ConfigurationFile configurationFile;
    private final ReloadManager reloadManager;

    @Inject
    public ConfigReloadProvider(@Named("config") ConfigurationFile configurationFile, ReloadManager reloadManager) {
        this.configurationFile = configurationFile;
        this.reloadManager = reloadManager;
    }

    @Override
    public ConfigReload get() {
        ConfigReload configReload = new ConfigReload(configurationFile);
        ReloadableEntry reloadableEntry = new ReloadableEntry("config", 1, configReload);

        reloadManager.register(reloadableEntry);

        return configReload;
    }
}
