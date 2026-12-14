package nl.matsgemmeke.battlegrounds.item.deploy.action;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.entity.EntityKey;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.StaticBoundingBox;
import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import nl.matsgemmeke.battlegrounds.item.actor.ItemActor;
import nl.matsgemmeke.battlegrounds.item.deploy.Deployer;
import nl.matsgemmeke.battlegrounds.item.deploy.DeploymentContext;
import nl.matsgemmeke.battlegrounds.item.deploy.DeploymentResult;
import nl.matsgemmeke.battlegrounds.item.deploy.DestructionListener;
import nl.matsgemmeke.battlegrounds.item.deploy.object.ItemDeploymentObject;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class DropDeploymentAction implements DeploymentAction {

    // Take a high number to make sure the item cannot be picked up before the deployment is complete
    private static final int DEFAULT_PICKUP_DELAY = 100000;
    private static final long COOLDOWN = 0L;

    private final HitboxResolverRegistry hitboxResolverRegistry;
    @Nullable
    private DropDeploymentProperties properties;

    @Inject
    public DropDeploymentAction(HitboxResolverRegistry hitboxResolverRegistry) {
        this.hitboxResolverRegistry = hitboxResolverRegistry;
    }

    public void configureProperties(DropDeploymentProperties properties) {
        this.properties = properties;
    }

    @Override
    public Optional<DeploymentResult> perform(DeploymentContext context) {
        if (properties == null) {
            throw new IllegalStateException("Cannot perform deployment drop action without properties configured");
        }

        Deployer deployer = context.deployer();
        Location deployLocation = deployer.getDeployLocation();
        Vector velocity = deployLocation.getDirection().multiply(properties.velocity());
        ItemStack itemStack = properties.itemPresenter().update();
        World world = deployer.getWorld();

        Item item = world.dropItem(deployLocation, itemStack);
        item.setPickupDelay(DEFAULT_PICKUP_DELAY);
        item.setVelocity(velocity);

        EntityKey entityKey = EntityKey.custom(context.itemName());
        HitboxProvider<StaticBoundingBox> hitboxProvider = hitboxResolverRegistry.resolveDeploymentObjectHitboxProvider();
        DestructionListener destructionListener = context.destructionListener();

        ItemDeploymentObject deploymentObject = new ItemDeploymentObject(item, entityKey, hitboxProvider, destructionListener);
        deploymentObject.setHealth(properties.health());
        properties.resistances().forEach(deploymentObject::addResistance);

        ItemActor actor = new ItemActor(item);

        deployer.setHeldItem(null);

        return Optional.of(new DeploymentResult(deployer, deploymentObject, actor, COOLDOWN));
    }
}
