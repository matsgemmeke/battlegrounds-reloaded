package nl.matsgemmeke.battlegrounds.item.configuration.spec.effect;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.potion.PotionEffectSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class FlashEffectSpec extends ItemEffectSpec {

    @Required
    public Double range;

    @Required
    public Float power;

    @Required
    public Boolean damageBlocks;

    @Required
    public Boolean spreadFire;

    @Required
    @Valid
    public PotionEffectSpec potionEffect;
}
