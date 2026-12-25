package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.particle.ParticleEffectSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class DestructionPropertiesSpec {

    @Required
    public Boolean activateEffect;

    @Required
    public Boolean removeDeployment;

    @Required
    public Boolean undoEffect;

    @Valid
    public ParticleEffectSpec particleEffect;
}
