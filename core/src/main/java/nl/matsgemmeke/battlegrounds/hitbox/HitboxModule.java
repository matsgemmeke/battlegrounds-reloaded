package nl.matsgemmeke.battlegrounds.hitbox;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxConfiguration;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxConfigurationProvider;

public class HitboxModule implements Module {

    @Override
    public void configure(Binder binder) {
        binder.bind(HitboxConfiguration.class).toProvider(HitboxConfigurationProvider.class).in(Singleton.class);
    }
}
