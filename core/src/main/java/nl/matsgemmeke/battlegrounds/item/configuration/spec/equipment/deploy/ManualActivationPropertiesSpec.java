package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy;

import jakarta.validation.constraints.NotNull;

public class ManualActivationPropertiesSpec {

    @NotNull
    public Long delay;

    public String activationSoundSequence;
}
