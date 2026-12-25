package nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger;

import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public abstract class TriggerSpec {

    @Required
    @EnumValue(type = TriggerType.class)
    public String type;

    public Boolean repeating = false;

    private enum TriggerType {

        BLOCK_IMPACT, ENEMY_PROXIMITY, ENTITY_IMPACT, FLOOR_HIT, SCHEDULED
    }
}
