package nl.matsgemmeke.battlegrounds.item.equipment;

import nl.matsgemmeke.battlegrounds.item.BaseWeapon;
import nl.matsgemmeke.battlegrounds.item.deploy.Deployment;
import nl.matsgemmeke.battlegrounds.item.deploy.DeploymentContext;
import nl.matsgemmeke.battlegrounds.item.deploy.DeploymentResult;
import nl.matsgemmeke.battlegrounds.item.deploy.DestructionListener;
import nl.matsgemmeke.battlegrounds.item.deploy.action.DeploymentAction;
import nl.matsgemmeke.battlegrounds.item.deploy.activator.Activator;
import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.Nullable;

public class DefaultEquipment extends BaseWeapon implements Equipment {

    @Nullable
    private Activator activator;
    private Deployment deployment;
    @Nullable
    private EquipmentUser user;
    @Nullable
    private ItemPresenter itemPresenter;

    @Nullable
    public Activator getActivator() {
        return activator;
    }

    public void setActivator(@Nullable Activator activator) {
        this.activator = activator;
    }

    public Deployment getDeployment() {
        return deployment;
    }

    public void setDeployment(Deployment deployment) {
        this.deployment = deployment;
    }

    @Nullable
    public ItemPresenter getItemPresenter() {
        return itemPresenter;
    }

    public void setItemPresenter(@Nullable ItemPresenter itemPresenter) {
        this.itemPresenter = itemPresenter;
    }

    @Nullable
    public EquipmentUser getUser() {
        return user;
    }

    public void setUser(@Nullable EquipmentUser user) {
        this.user = user;
    }

    @Override
    public void activateDeployment(EquipmentUser user) {
        deployment.activate(user);
    }

    public boolean isActivatorReady() {
        return activator != null && activator.isReady();
    }

    public boolean isAwaitingDeployment() {
        return deployment.isPending();
    }

    public boolean isDeployed() {
        return deployment.isDeployed();
    }

    public boolean isMatching(ItemStack itemStack) {
        return itemPresenter != null && itemPresenter.matches(itemStack)
                || activator != null && activator.isMatching(itemStack);
    }

    @Override
    public void performDeploymentAction(DeploymentAction deploymentAction, EquipmentUser user) {
        DestructionListener destructionListener = deployment::destroy;
        DeploymentContext context = new DeploymentContext(name, user, destructionListener);

        DeploymentResult result = deploymentAction.perform(context).orElse(null);

        if (result == null) {
            return;
        }

        deployment.processDeploymentResult(result);
    }

    @Override
    public void reset() {
        deployment.reset();
    }

    public boolean update() {
        if (itemPresenter == null) {
            return false;
        }

        itemStack = itemPresenter.update();
        return true;
    }
}
