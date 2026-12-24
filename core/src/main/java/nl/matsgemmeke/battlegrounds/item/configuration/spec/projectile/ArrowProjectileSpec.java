package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class ArrowProjectileSpec extends ProjectileSpec {

    @Required
    public Double velocity;
}
