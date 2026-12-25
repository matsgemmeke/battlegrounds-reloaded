package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile;

import nl.matsgemmeke.battlegrounds.item.configuration.spec.ItemSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class ItemProjectileSpec extends ProjectileSpec {

    @Required
    public ItemSpec item;

    @Required
    public Double velocity;

    @Required
    public Integer pickupDelay;
}
