package nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect;

import jakarta.validation.constraints.NotBlank;

public class SoundEffectSpec extends ProjectileEffectSpec {

    @NotBlank(message = "sound sequence id is required")
    public String soundSequence;
}
