package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy;

import jakarta.validation.constraints.NotNull;

public class ThrowPropertiesSpec {

    @NotNull
    public Double velocity;

    @NotNull
    public Long cooldown;

    public String soundSequence;
}
