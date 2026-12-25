package nl.matsgemmeke.battlegrounds.item.configuration.spec.damage;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class HitboxDamageProfileSpec {

    @Required
    public Double head;

    @Required
    public Double torso;

    @Required
    public Double limbs;
}
