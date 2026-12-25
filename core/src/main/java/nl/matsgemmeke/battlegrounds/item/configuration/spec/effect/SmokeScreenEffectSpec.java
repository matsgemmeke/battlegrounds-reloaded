package nl.matsgemmeke.battlegrounds.item.configuration.spec.effect;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.particle.ParticleEffectSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class SmokeScreenEffectSpec extends ItemEffectSpec {

    public String activationSoundSequence;

    @Required
    public Double minSize;

    @Required
    public Double maxSize;

    @Required
    public Double density;

    @Required
    public Double growth;

    @Required
    public Long growthInterval;

    @Required
    public Long minDuration;

    @Required
    public Long maxDuration;

    @Required
    @Valid
    public ParticleEffectSpec particleEffect;
}
