package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.Location;
import org.bukkit.entity.Ageable;

/**
 * Hitbox resolver for ageable entities with only a standing pose.
 */
public class AgeableHitboxResolver<T extends Ageable> implements HitboxResolver<T> {

    private final RelativeHitbox standingHitboxAdult;
    private final RelativeHitbox standingHitboxBaby;

    public AgeableHitboxResolver(RelativeHitbox standingHitboxAdult, RelativeHitbox standingHitboxBaby) {
        this.standingHitboxAdult = standingHitboxAdult;
        this.standingHitboxBaby = standingHitboxBaby;
    }

    @Override
    public Hitbox resolveHitbox(Ageable ageableEntity) {
        Location baseLocation = ageableEntity.getLocation();

        if (!ageableEntity.isAdult()) {
            return new Hitbox(baseLocation, standingHitboxBaby);
        }

        return new Hitbox(baseLocation, standingHitboxAdult);
    }
}
