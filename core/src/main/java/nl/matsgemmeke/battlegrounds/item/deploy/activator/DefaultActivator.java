package nl.matsgemmeke.battlegrounds.item.deploy.activator;

import nl.matsgemmeke.battlegrounds.item.deploy.Deployer;
import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.Nullable;

public class DefaultActivator implements Activator {

    private boolean ready;
    @Nullable
    private Deployer currentDeployer;
    @Nullable
    private ItemStack heldItemStack;
    private final ItemPresenter itemPresenter;

    public DefaultActivator(ItemPresenter itemPresenter) {
        this.itemPresenter = itemPresenter;
        this.ready = false;
    }

    public boolean isReady() {
        return ready;
    }

    public boolean isMatching(ItemStack itemStack) {
        return itemPresenter.matches(itemStack);
    }

    public void prepare(Deployer deployer) {
        // Do not prepare the activator again if already performed
        if (currentDeployer != null || heldItemStack != null) {
            return;
        }

        ItemStack itemStack = itemPresenter.update();
        deployer.setHeldItem(itemStack);

        currentDeployer = deployer;
        heldItemStack = itemStack;
        ready = true;
    }

    public boolean remove() {
        if (currentDeployer == null || heldItemStack == null) {
            return false;
        }

        currentDeployer.removeItem(heldItemStack);
        currentDeployer = null;
        heldItemStack = null;
        return true;
    }
}
