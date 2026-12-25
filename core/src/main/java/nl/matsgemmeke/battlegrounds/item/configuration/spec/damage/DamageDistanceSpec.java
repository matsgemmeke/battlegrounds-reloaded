package nl.matsgemmeke.battlegrounds.item.configuration.spec.damage;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class DamageDistanceSpec {

    @Required
    public Double damage;

    @Required
    public Double distance;
}
