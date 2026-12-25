package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class AmmoSpec {

    @Required
    public Integer magazineSize;

    @Required
    public Integer defaultMagazineAmount;

    @Required
    public Integer maxMagazineAmount;
}
