package nl.matsgemmeke.battlegrounds.item.gun;

import nl.matsgemmeke.battlegrounds.item.BaseWeapon;
import nl.matsgemmeke.battlegrounds.item.RangeProfile;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.recoil.Recoil;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadPerformer;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.scope.ScopeAttachment;
import nl.matsgemmeke.battlegrounds.item.scope.ScopeUser;
import nl.matsgemmeke.battlegrounds.item.shoot.ShootHandler;
import nl.matsgemmeke.battlegrounds.item.shoot.ShotPerformer;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.Nullable;

public class DefaultGun extends BaseWeapon implements Gun {

    @Nullable
    private GunUser user;
    @Nullable
    private ItemPresenter itemPresenter;
    private RangeProfile rangeProfile;
    @Nullable
    private Recoil recoil;
    private ReloadSystem reloadSystem;
    private ResourceContainer resourceContainer;
    @Nullable
    private ScopeAttachment scopeAttachment;
    private ShootHandler shootHandler;

    @Override
    public ResourceContainer getResourceContainer() {
        return resourceContainer;
    }

    @Override
    public void setResourceContainer(ResourceContainer resourceContainer) {
        this.resourceContainer = resourceContainer;
    }

    @Nullable
    public ItemPresenter getItemPresenter() {
        return itemPresenter;
    }

    public void setItemPresenter(@Nullable ItemPresenter itemPresenter) {
        this.itemPresenter = itemPresenter;
    }

    public RangeProfile getRangeProfile() {
        return rangeProfile;
    }

    public void setRangeProfile(RangeProfile rangeProfile) {
        this.rangeProfile = rangeProfile;
    }

    @Nullable
    public Recoil getRecoil() {
        return recoil;
    }

    public void setRecoil(@Nullable Recoil recoil) {
        this.recoil = recoil;
    }

    public ReloadSystem getReloadSystem() {
        return reloadSystem;
    }

    public void setReloadSystem(ReloadSystem reloadSystem) {
        this.reloadSystem = reloadSystem;
    }

    @Nullable
    public ScopeAttachment getScopeAttachment() {
        return scopeAttachment;
    }

    public void setScopeAttachment(@Nullable ScopeAttachment scopeAttachment) {
        this.scopeAttachment = scopeAttachment;
    }

    public ShootHandler getShootHandler() {
        return shootHandler;
    }

    public void setShootHandler(ShootHandler shootHandler) {
        this.shootHandler = shootHandler;
    }

    @Nullable
    public GunUser getUser() {
        return user;
    }

    public void setUser(@Nullable GunUser user) {
        this.user = user;
    }

    public boolean applyScope(ScopeUser scopeUser) {
        return scopeAttachment != null && scopeAttachment.applyEffect(scopeUser);
    }

    public boolean canShoot() {
        return resourceContainer.getLoadedAmount() > 0;
    }

    public boolean cancelReload() {
        return reloadSystem.cancelReload();
    }

    public boolean cancelScope() {
        return scopeAttachment != null && scopeAttachment.removeEffect();
    }

    public void cancelShooting() {
        shootHandler.cancel();
    }

    public boolean changeScopeMagnification() {
        return scopeAttachment != null && scopeAttachment.nextMagnification();
    }

    public int getRateOfFire() {
        return shootHandler.getRateOfFire();
    }

    public boolean isMatching(ItemStack itemStack) {
        return itemPresenter != null && itemPresenter.matches(itemStack);
    }

    public boolean isReloadAvailable() {
        return !reloadSystem.isPerforming()
                && resourceContainer.getLoadedAmount() < resourceContainer.getCapacity()
                && resourceContainer.getReserveAmount() > 0;
    }

    public boolean isReloading() {
        return reloadSystem.isPerforming();
    }

    public boolean isShooting() {
        return shootHandler.isShooting();
    }

    public boolean isUsingScope() {
        return scopeAttachment != null && scopeAttachment.isScoped();
    }

    @Override
    public void reload(ReloadPerformer performer) {
        reloadSystem.performReload(performer, () -> {
            this.update();
            performer.setHeldItem(itemStack);
        });
    }

    @Override
    public void shoot(ShotPerformer performer) {
        shootHandler.shoot(performer);
    }

    public boolean update() {
        if (itemPresenter == null) {
            return false;
        }

        itemPresenter.setPlaceholderValue("magazine-ammo", String.valueOf(resourceContainer.getLoadedAmount()));
        itemPresenter.setPlaceholderValue("reserve-ammo", String.valueOf(resourceContainer.getReserveAmount()));
        itemStack = itemPresenter.update();
        return true;
    }
}
