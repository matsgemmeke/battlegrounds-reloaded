package nl.matsgemmeke.battlegrounds.item.configuration.spec.effect;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.damage.RangeProfileSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class ExplosionEffectSpec extends ItemEffectSpec {

    @Required
    @Valid
    public RangeProfileSpec range;

    @Required
    public Float power;

    @Required
    public Boolean damageBlocks;

    @Required
    public Boolean spreadFire;
}
