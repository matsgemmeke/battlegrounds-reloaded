package nl.matsgemmeke.battlegrounds.item.configuration.melee;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.configuration.item.ItemSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.gun.ReloadingSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.melee.AmmoSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.melee.ControlsSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.melee.DamageSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.melee.ThrowingSpec;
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
