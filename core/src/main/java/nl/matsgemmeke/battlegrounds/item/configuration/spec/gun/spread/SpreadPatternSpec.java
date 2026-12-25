package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.spread;

import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public abstract class SpreadPatternSpec {

    @Required
    @EnumValue(type = SpreadPatternType.class)
    public String type;

    private enum SpreadPatternType {

        SINGLE_PROJECTILE, BUCKSHOT
    }
}
