package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.Location;
import org.bukkit.entity.Enderman;

public class EndermanHitboxResolver implements HitboxResolver<Enderman> {

    private final RelativeHitbox carryingHitbox;
    private final RelativeHitbox standingHitbox;

    public EndermanHitboxResolver(RelativeHitbox standingHitbox, RelativeHitbox carryingHitbox) {
        this.standingHitbox = standingHitbox;
        this.carryingHitbox = carryingHitbox;
    }

    @Override
    public Hitbox resolveHitbox(Enderman enderman) {
        Location baseLocation = enderman.getLocation();

        if (enderman.getCarriedBlock() != null) {
            return new Hitbox(baseLocation, carryingHitbox);
        }

        return new Hitbox(baseLocation, standingHitbox);
    }
}
