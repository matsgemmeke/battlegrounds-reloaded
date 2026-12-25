package nl.matsgemmeke.battlegrounds.item.configuration.spec.melee;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class AmmoSpec {

    @Required
    public Integer loadedAmount;

    @Required
    public Integer maxLoadedAmount;

    @Required
    public Integer defaultReserveAmount;

    @Required
    public Integer maxReserveAmount;
}
