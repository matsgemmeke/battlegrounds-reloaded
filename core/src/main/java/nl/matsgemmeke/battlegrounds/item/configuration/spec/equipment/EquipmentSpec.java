package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.configuration.item.equipment.ControlsSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.equipment.DeploymentSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.equipment.EquipmentItemsSpec;
import nl.matsgemmeke.battlegrounds.configuration.validation.constraint.ValidDropping;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.effect.ItemEffectSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect.ProjectileEffectSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

import java.util.HashMap;
import java.util.Map;

@ValidDropping
public class EquipmentSpec {

    @Required
    public String name;

    public String description;

    @Required
    public String equipmentType;

    @Required
    @Valid
    public EquipmentItemsSpec items;

    @Required
    @Valid
    public ControlsSpec controls;

    @Required
    @Valid
    public DeploymentSpec deploy;

    @Required
    @Valid
    public ItemEffectSpec effect;

    public Map<String, @Valid ProjectileEffectSpec> projectileEffects = new HashMap<>();
}
