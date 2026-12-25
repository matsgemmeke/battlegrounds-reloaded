package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class BounceEffectSpec extends ProjectileEffectSpec {

    @Required
    public Double horizontalFriction;

    @Required
    public Double verticalFriction;

    @Required
    public Integer maxActivations;
}
