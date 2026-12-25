package nl.matsgemmeke.battlegrounds.item.configuration.spec.effect;

import jakarta.validation.constraints.NotNull;

public class SoundNotificationEffectSpec extends ItemEffectSpec {

    @NotNull
    public String soundSequence;
}
