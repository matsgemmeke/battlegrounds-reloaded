package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.firemode;

import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public abstract class FireModeSpec {

    @Required
    @EnumValue(type = FireModeType.class)
    public String type;

    private enum FireModeType {

        BURST, FULLY_AUTOMATIC, SEMI_AUTOMATIC
    }
}
