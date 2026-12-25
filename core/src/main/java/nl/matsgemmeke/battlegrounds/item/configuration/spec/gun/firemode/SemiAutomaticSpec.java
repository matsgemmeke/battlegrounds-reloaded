package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.firemode;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class SemiAutomaticSpec extends FireModeSpec {

    @Required
    public Long cycleCooldown;
}
