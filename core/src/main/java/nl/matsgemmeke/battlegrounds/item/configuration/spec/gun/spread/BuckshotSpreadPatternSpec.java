package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.spread;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class BuckshotSpreadPatternSpec extends SpreadPatternSpec {

    @Required
    public Integer projectileAmount;

    @Required
    public Float horizontalSpread;

    @Required
    public Float verticalSpread;
}
