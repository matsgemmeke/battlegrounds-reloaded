package nl.matsgemmeke.battlegrounds.item.melee;

import nl.matsgemmeke.battlegrounds.item.BaseWeapon;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadPerformer;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.throwing.ThrowHandler;
import nl.matsgemmeke.battlegrounds.item.throwing.ThrowPerformer;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class DefaultMeleeWeapon extends BaseWeapon implements MeleeWeapon {

    private double attackDamage;
    @Nullable
    private ItemPresenter itemPresenter;
    @Nullable
    private MeleeWeaponUser user;
    private ReloadSystem reloadSystem;
    private ResourceContainer resourceContainer;
    @Nullable
    private ThrowHandler throwHandler;

    @Override
    public double getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(double attackDamage) {
        this.attackDamage = attackDamage;
    }

    public Optional<ItemPresenter> getItemPresenter() {
        return Optional.ofNullable(itemPresenter);
    }

    public void setItemPresenter(@Nullable ItemPresenter itemPresenter) {
        this.itemPresenter = itemPresenter;
    }

    public ReloadSystem getReloadSystem() {
        return reloadSystem;
    }

    public void setReloadSystem(ReloadSystem reloadSystem) {
        this.reloadSystem = reloadSystem;
    }

    @Override
    public ResourceContainer getResourceContainer() {
        return resourceContainer;
    }

    @Override
    public void setResourceContainer(ResourceContainer resourceContainer) {
        this.resourceContainer = resourceContainer;
    }

    @Override
    public Optional<MeleeWeaponUser> getUser() {
        return Optional.ofNullable(user);
    }

    public void configureThrowHandler(ThrowHandler throwHandler) {
        this.throwHandler = throwHandler;
    }

    @Override
    public void assign(MeleeWeaponUser user) {
        this.user = user;
    }

    @Override
    public void unassign() {
        user = null;
    }

    @Override
    public boolean isMatching(ItemStack itemStack) {
        return itemPresenter != null && itemPresenter.matches(itemStack);
    }

    @Override
    public boolean isSelfContained() {
        return resourceContainer.getMaxReserveAmount() == 0;
    }

    @Override
    public boolean cancelReload() {
        return reloadSystem.cancelReload();
    }

    @Override
    public boolean isReloadAvailable() {
        return !reloadSystem.isPerforming()
                && resourceContainer.getLoadedAmount() < resourceContainer.getCapacity()
                && resourceContainer.getReserveAmount() > 0;
    }

    @Override
    public boolean isReloading() {
        return reloadSystem.isPerforming();
    }

    @Override
    public void reload(ReloadPerformer performer) {
        reloadSystem.performReload(performer, () -> {
            this.update();
            performer.setHeldItem(itemStack);
        });
    }

    @Override
    public void performThrow(ThrowPerformer performer) {
        if (throwHandler == null) {
            return;
        }

        throwHandler.performThrow(performer);

        if (resourceContainer.getLoadedAmount() + resourceContainer.getReserveAmount() <= 0) {
            // The melee weapon is out of resources, so we unassign the user
            user = null;
        }
    }

    @Override
    public boolean update() {
        if (itemPresenter == null) {
            return false;
        }

        itemPresenter.setPlaceholderValue("loaded-amount", String.valueOf(resourceContainer.getLoadedAmount()));
        itemPresenter.setPlaceholderValue("reserve-amount", String.valueOf(resourceContainer.getReserveAmount()));
        itemStack = itemPresenter.update();
        return true;
    }
}
