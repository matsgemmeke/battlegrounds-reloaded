package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxUtil;
import nl.matsgemmeke.battlegrounds.hitbox.StaticBoundingBox;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.BoundingBox;

/**
 * A fallback hitbox resolver that creates a hitbox based on the entity's bounding box.
 */
public class DefaultEntityHitboxResolver<T extends Entity> implements HitboxResolver<T> {

    @Override
    public Hitbox resolveHitbox(Entity entity) {
        Location baseLocation = entity.getLocation();
        BoundingBox boundingBox = entity.getBoundingBox();
        StaticBoundingBox staticBoundingBox = new StaticBoundingBox(baseLocation, boundingBox.getWidthX(), boundingBox.getHeight(), boundingBox.getWidthZ());

        return HitboxUtil.createHitbox(staticBoundingBox);
    }
}
