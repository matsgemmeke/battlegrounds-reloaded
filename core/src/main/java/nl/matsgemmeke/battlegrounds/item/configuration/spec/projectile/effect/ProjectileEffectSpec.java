package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger.TriggerSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

import java.util.HashMap;
import java.util.Map;

public abstract class ProjectileEffectSpec {

    @Required
    @EnumValue(type = ProjectileEffectType.class)
    public String type;

    public Map<String, @Valid TriggerSpec> triggers = new HashMap<>();

    private enum ProjectileEffectType {

        BOUNCE, SOUND, STICK, TRAIL
    }
}
