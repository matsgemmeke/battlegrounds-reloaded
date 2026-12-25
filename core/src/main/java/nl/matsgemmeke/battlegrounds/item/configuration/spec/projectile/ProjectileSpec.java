package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.effect.ItemEffectSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.particle.ParticleEffectSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger.TriggerSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

import java.util.HashMap;
import java.util.Map;

public abstract class ProjectileSpec {

    @Required
    @EnumValue(type = ProjectileType.class)
    public String type;

    @Required
    @Valid
    public ItemEffectSpec effect;

    @Valid
    public ParticleEffectSpec trajectoryParticleEffect;

    public String soundSequence;

    public Map<String, @Valid TriggerSpec> triggers = new HashMap<>();

    private enum ProjectileType {
        ARROW, FIREBALL, HITSCAN, ITEM
    }
}
