package nl.matsgemmeke.battlegrounds.item.configuration.spec.gun;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.configuration.item.recoil.RecoilSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.firemode.FireModeSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.spread.SpreadPatternSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.ProjectileSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class ShootingSpec {

    @Required
    @Valid
    public FireModeSpec fireMode;

    @Required
    @Valid
    public ProjectileSpec projectile;

    @Valid
    public RecoilSpec recoil;

    @Required
    @Valid
    public SpreadPatternSpec spreadPattern;
}
