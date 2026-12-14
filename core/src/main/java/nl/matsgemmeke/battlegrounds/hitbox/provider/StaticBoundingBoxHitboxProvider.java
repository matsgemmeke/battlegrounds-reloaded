package nl.matsgemmeke.battlegrounds.hitbox.provider;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxUtil;
import nl.matsgemmeke.battlegrounds.hitbox.StaticBoundingBox;

public class StaticBoundingBoxHitboxProvider implements HitboxProvider<StaticBoundingBox> {

    @Override
    public Hitbox provideHitbox(StaticBoundingBox boundingBox) {
        return HitboxUtil.createHitbox(boundingBox);
    }
}
