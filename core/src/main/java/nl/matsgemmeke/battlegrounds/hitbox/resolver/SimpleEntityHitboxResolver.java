package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.entity.Entity;

/**
 * Hitbox resolver for entities with only a standing pose.
 */
public class SimpleEntityHitboxResolver implements HitboxResolver<Entity> {

    private final RelativeHitbox standingHitbox;

    public SimpleEntityHitboxResolver(RelativeHitbox standingHitbox) {
        this.standingHitbox = standingHitbox;
    }

    @Override
    public Hitbox resolveHitbox(Entity entity) {
        return new Hitbox(entity.getLocation(), standingHitbox);
    }
}
