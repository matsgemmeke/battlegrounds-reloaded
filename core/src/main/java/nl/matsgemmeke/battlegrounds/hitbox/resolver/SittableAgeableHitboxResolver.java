package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.Location;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Sittable;

/**
 * Hitbox resolver for ageable entities that are able to stand and sit.
 */
public class SittableAgeableHitboxResolver<T extends Ageable & Sittable> implements HitboxResolver<T> {

    private final RelativeHitbox adultStandingHitbox;
    private final RelativeHitbox adultSittingHitbox;
    private final RelativeHitbox babyStandingHitbox;
    private final RelativeHitbox babySittingHitbox;

    public SittableAgeableHitboxResolver(RelativeHitbox adultStandingHitbox, RelativeHitbox adultSittingHitbox, RelativeHitbox babyStandingHitbox, RelativeHitbox babySittingHitbox) {
        this.adultStandingHitbox = adultStandingHitbox;
        this.adultSittingHitbox = adultSittingHitbox;
        this.babyStandingHitbox = babyStandingHitbox;
        this.babySittingHitbox = babySittingHitbox;
    }

    @Override
    public Hitbox resolveHitbox(T entity) {
        Location baseLocation = entity.getLocation();

        if (entity.isAdult()) {
            return this.createAdultHitbox(baseLocation, entity);
        } else {
            return this.createBabyHitbox(baseLocation, entity);
        }
    }

    private Hitbox createAdultHitbox(Location baseLocation, T entity) {
        if (entity.isSitting()) {
            return new Hitbox(baseLocation, adultSittingHitbox);
        } else {
            return new Hitbox(baseLocation, adultStandingHitbox);
        }
    }

    private Hitbox createBabyHitbox(Location baseLocation, T entity) {
        if (entity.isSitting()) {
            return new Hitbox(baseLocation, babySittingHitbox);
        } else {
            return new Hitbox(baseLocation, babyStandingHitbox);
        }
    }
}
