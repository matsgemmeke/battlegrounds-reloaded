package nl.matsgemmeke.battlegrounds.hitbox.reload;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.factory.HitboxResolverFactory;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class HitboxesReloader implements Reloader {

    private final ConfigurationFile hitboxesConfigurationFile;
    private final HitboxResolverFactory hitboxResolverFactory;
    private final HitboxResolverRegistry hitboxResolverRegistry;

    @Inject
    public HitboxesReloader(@Named("hitboxes") ConfigurationFile hitboxesConfigurationFile, HitboxResolverFactory hitboxResolverFactory, HitboxResolverRegistry hitboxResolverRegistry) {
        this.hitboxesConfigurationFile = hitboxesConfigurationFile;
        this.hitboxResolverFactory = hitboxResolverFactory;
        this.hitboxResolverRegistry = hitboxResolverRegistry;
    }

    @Override
    public void reload() {
        hitboxesConfigurationFile.load();
        hitboxResolverRegistry.clear();
        hitboxResolverFactory.createEntityHitboxResolvers().forEach(hitboxResolverRegistry::addEntityHitboxResolver);
    }
}
