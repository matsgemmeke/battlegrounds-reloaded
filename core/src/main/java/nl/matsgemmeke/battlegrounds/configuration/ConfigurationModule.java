package nl.matsgemmeke.battlegrounds.configuration;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.name.Names;
import nl.matsgemmeke.battlegrounds.configuration.reload.ConfigReload;
import nl.matsgemmeke.battlegrounds.configuration.reload.ConfigReloadProvider;

public class ConfigurationModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(BattlegroundsConfiguration.class).in(Singleton.class);
        binder.bind(ConfigReload.class).toProvider(ConfigReloadProvider.class).asEagerSingleton();

        binder.bind(ConfigurationFile.class).annotatedWith(Names.named("config")).toProvider(BattlegroundsConfigurationFileProvider.class).in(Singleton.class);
    }
}
