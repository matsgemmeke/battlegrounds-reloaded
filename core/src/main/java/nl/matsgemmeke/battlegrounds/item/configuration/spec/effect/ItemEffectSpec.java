package nl.matsgemmeke.battlegrounds.item.configuration.spec.effect;

import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public abstract class ItemEffectSpec {

    @Required
    @EnumValue(type = ItemEffectType.class)
    public String type;

    private enum ItemEffectType {

        COMBUSTION, DAMAGE, EXPLOSION, FLASH, GUN_FIRE_SIMULATION, MARK_SPAWN_POINT, SMOKE_SCREEN, SOUND_NOTIFICATION
    }
}
