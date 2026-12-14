package nl.matsgemmeke.battlegrounds.hitbox.provider;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.entity.Entity;

/**
 * Hitbox provider for entities with only a standing pose.
 */
public class SimpleEntityHitboxProvider implements HitboxProvider<Entity> {

    private final RelativeHitbox standingHitbox;

    public SimpleEntityHitboxProvider(RelativeHitbox standingHitbox) {
        this.standingHitbox = standingHitbox;
    }

    @Override
    public Hitbox provideHitbox(Entity entity) {
        return new Hitbox(entity.getLocation(), standingHitbox);
    }
}
