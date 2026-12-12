package nl.matsgemmeke.battlegrounds.configuration;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.name.Names;
import nl.matsgemmeke.battlegrounds.configuration.reload.ConfigReloader;
import nl.matsgemmeke.battlegrounds.configuration.reload.ConfigReloaderProvider;

public class ConfigurationModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(BattlegroundsConfiguration.class).in(Singleton.class);
        binder.bind(ConfigReloader.class).toProvider(ConfigReloaderProvider.class).asEagerSingleton();

        binder.bind(ConfigurationFile.class).annotatedWith(Names.named("config")).toProvider(BattlegroundsConfigurationFileProvider.class).in(Singleton.class);
    }
}
