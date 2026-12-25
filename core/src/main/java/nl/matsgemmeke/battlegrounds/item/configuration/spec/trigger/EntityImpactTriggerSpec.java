package nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class EntityImpactTriggerSpec extends TriggerSpec {

    @Required
    public Long delay;

    @Required
    public Long interval;
}
