package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxUtil;
import nl.matsgemmeke.battlegrounds.hitbox.StaticBoundingBox;

public class StaticBoundingBoxHitboxResolver implements HitboxResolver<StaticBoundingBox> {

    @Override
    public Hitbox resolveHitbox(StaticBoundingBox boundingBox) {
        return HitboxUtil.createHitbox(boundingBox);
    }
}
