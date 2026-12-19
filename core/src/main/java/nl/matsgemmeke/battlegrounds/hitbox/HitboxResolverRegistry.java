package nl.matsgemmeke.battlegrounds.hitbox;

import nl.matsgemmeke.battlegrounds.hitbox.resolver.DefaultEntityHitboxResolver;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.StaticBoundingBoxHitboxResolver;
import org.bukkit.entity.*;

import java.util.HashMap;
import java.util.Map;

public class HitboxResolverRegistry {

    private static final HitboxResolver<StaticBoundingBox> DEPLOYMENT_OBJECT_HITBOX_RESOLVER = new StaticBoundingBoxHitboxResolver();

    private final Map<EntityType, HitboxResolver<? extends Entity>> entityHitboxResolvers;

    public HitboxResolverRegistry() {
        this.entityHitboxResolvers = new HashMap<>();
    }

    public void addEntityHitboxResolver(EntityType entityType, HitboxResolver<? extends Entity> hitboxResolver) {
        entityHitboxResolvers.put(entityType, hitboxResolver);
    }

    public void clear() {
        entityHitboxResolvers.clear();
    }

    public HitboxResolver<StaticBoundingBox> getDeploymentObjectHitboxResolver() {
        return DEPLOYMENT_OBJECT_HITBOX_RESOLVER;
    }

    @SuppressWarnings("unchecked")
    public <T extends Entity> HitboxResolver<T> getHitboxResolver(T entity) {
        if (!entityHitboxResolvers.containsKey(entity.getType())) {
            return new DefaultEntityHitboxResolver<>();
        }

        return (HitboxResolver<T>) entityHitboxResolvers.get(entity.getType());
    }
}
