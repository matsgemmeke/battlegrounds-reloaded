package nl.matsgemmeke.battlegrounds.hitbox;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.hitbox.factory.HitboxResolverFactory;

public class HitboxResolverRegistryProvider implements Provider<HitboxResolverRegistry> {

    private final HitboxResolverFactory hitboxResolverFactory;

    @Inject
    public HitboxResolverRegistryProvider(HitboxResolverFactory hitboxResolverFactory) {
        this.hitboxResolverFactory = hitboxResolverFactory;
    }

    @Override
    public HitboxResolverRegistry get() {
        HitboxResolverRegistry registry = new HitboxResolverRegistry();

        hitboxResolverFactory.createEntityHitboxResolvers().forEach(registry::addEntityHitboxResolver);

        return registry;
    }
}
