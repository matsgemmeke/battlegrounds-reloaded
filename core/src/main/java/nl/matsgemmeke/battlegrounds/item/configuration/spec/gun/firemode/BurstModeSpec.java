package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.firemode;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class BurstModeSpec extends FireModeSpec {

    @Required
    public Integer amountOfShots;

    @Required
    public Integer rateOfFire;

    @Required
    public Long cycleCooldown;
}
