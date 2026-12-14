package nl.matsgemmeke.battlegrounds.hitbox;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.name.Names;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxesConfigurationFileProvider;

public class HitboxModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(HitboxResolverRegistry.class).toProvider(HitboxResolverRegistryProvider.class).asEagerSingleton();

        binder.bind(ConfigurationFile.class).annotatedWith(Names.named("hitboxes")).toProvider(HitboxesConfigurationFileProvider.class).in(Singleton.class);
    }
}
