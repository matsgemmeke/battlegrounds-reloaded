package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.particle.ParticleEffectSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class TrailEffectSpec extends ProjectileEffectSpec {

    @Required
    public Integer maxActivations;

    @Required
    @Valid
    public ParticleEffectSpec particleEffect;
}
