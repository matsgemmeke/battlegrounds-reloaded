package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.ItemSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class EquipmentItemsSpec {

    @Required
    @Valid
    public ItemSpec displayItem;

    @Valid
    public ItemSpec activatorItem;

    @Valid
    public ItemSpec throwItem;

    @Valid
    public ItemSpec dropItem;
}
