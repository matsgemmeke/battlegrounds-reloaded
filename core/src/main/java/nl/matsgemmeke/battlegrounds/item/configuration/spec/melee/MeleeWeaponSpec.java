package nl.matsgemmeke.battlegrounds.item.configuration.spec.melee;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.ItemSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.reloading.ReloadingSpec;
import nl.matsgemmeke.battlegrounds.validation.constraint.Required;

public class MeleeWeaponSpec {

    @Required
    public String name;

    public String description;

    @Valid
    public ControlsSpec controls;

    @Required
    @Valid
    public AmmoSpec ammo;

    @Required
    @Valid
    public DamageSpec damage;

    @Required
    @Valid
    public ItemSpec item;

    @Valid
    public ReloadingSpec reloading;

    @Valid
    public ThrowingSpec throwing;
}
