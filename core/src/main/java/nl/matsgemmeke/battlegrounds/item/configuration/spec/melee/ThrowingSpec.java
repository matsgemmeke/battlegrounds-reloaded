package nl.matsgemmeke.battlegrounds.item.configuration.spec.melee;

import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.ProjectileSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class ThrowingSpec {

    @Required
    public ProjectileSpec projectile;
}
