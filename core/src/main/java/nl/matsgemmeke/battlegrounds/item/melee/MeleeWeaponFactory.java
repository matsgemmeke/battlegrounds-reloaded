package nl.matsgemmeke.battlegrounds.item.melee;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.game.component.item.MeleeWeaponRegistry;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.MeleeWeaponSpec;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenterFactory;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplate;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplateFactory;
import nl.matsgemmeke.battlegrounds.item.melee.controls.MeleeWeaponControllerFactory;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystemFactory;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.throwing.ThrowHandler;
import nl.matsgemmeke.battlegrounds.item.throwing.ThrowHandlerFactory;

public class MeleeWeaponFactory {

    private final ItemPresenterFactory itemPresenterFactory;
    private final ItemTemplateFactory itemTemplateFactory;
    private final MeleeWeaponControllerFactory controllerFactory;
    private final MeleeWeaponRegistry meleeWeaponRegistry;
    private final ReloadSystemFactory reloadSystemFactory;
    private final ThrowHandlerFactory throwHandlerFactory;

    @Inject
    public MeleeWeaponFactory(
            ItemPresenterFactory itemPresenterFactory,
            ItemTemplateFactory itemTemplateFactory,
            MeleeWeaponControllerFactory controllerFactory,
            MeleeWeaponRegistry meleeWeaponRegistry,
            ReloadSystemFactory reloadSystemFactory,
            ThrowHandlerFactory throwHandlerFactory
    ) {
        this.itemPresenterFactory = itemPresenterFactory;
        this.itemTemplateFactory = itemTemplateFactory;
        this.controllerFactory = controllerFactory;
        this.meleeWeaponRegistry = meleeWeaponRegistry;
        this.reloadSystemFactory = reloadSystemFactory;
        this.throwHandlerFactory = throwHandlerFactory;
    }

    public MeleeWeapon create(MeleeWeaponSpec spec) {
        MeleeWeapon meleeWeapon = this.createInstance(spec);

        meleeWeaponRegistry.register(meleeWeapon);

        return meleeWeapon;
    }

    private MeleeWeapon createInstance(MeleeWeaponSpec spec) {
        String name = spec.name;
        String description = spec.description;
        double attackDamage = spec.damage.meleeDamage;

        DefaultMeleeWeapon meleeWeapon = new DefaultMeleeWeapon();
        meleeWeapon.setName(name);
        meleeWeapon.setDescription(description);
        meleeWeapon.setAttackDamage(attackDamage);

        ItemTemplate itemTemplate = itemTemplateFactory.create(spec.item);
        ItemPresenter itemPresenter = itemPresenterFactory.create(itemTemplate);

        meleeWeapon.setItemPresenter(itemPresenter);

        int loadedAmount = spec.ammo.loadedAmount;
        int maxLoadedAmount = spec.ammo.maxLoadedAmount;
        int defaultReserveAmount = spec.ammo.defaultReserveAmount;
        int maxReserveAmount = spec.ammo.maxReserveAmount;

        ResourceContainer resourceContainer = new ResourceContainer(maxLoadedAmount, loadedAmount, defaultReserveAmount, maxReserveAmount);
        meleeWeapon.setResourceContainer(resourceContainer);

        if (spec.reloading != null) {
            ReloadSystem reloadSystem = reloadSystemFactory.create(spec.reloading, resourceContainer);
            meleeWeapon.setReloadSystem(reloadSystem);
        }

        if (spec.throwing != null) {
            ThrowHandler throwHandler = throwHandlerFactory.create(spec.throwing, itemPresenter, resourceContainer, name);
            meleeWeapon.configureThrowHandler(throwHandler);
        }

        if (spec.controls != null) {
            controllerFactory.create(spec.controls, meleeWeapon);
        }

        meleeWeapon.update();

        return meleeWeapon;
    }
}
