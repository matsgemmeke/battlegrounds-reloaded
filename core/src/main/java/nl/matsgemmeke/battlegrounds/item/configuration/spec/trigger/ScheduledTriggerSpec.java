package nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger;

import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

import java.util.List;

public class ScheduledTriggerSpec extends TriggerSpec {

    @Required
    public List<Long> offsetDelays;
}
