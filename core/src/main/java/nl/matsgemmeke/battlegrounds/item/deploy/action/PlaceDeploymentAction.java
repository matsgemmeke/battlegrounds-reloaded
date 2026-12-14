package nl.matsgemmeke.battlegrounds.item.deploy.action;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.entity.EntityKey;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.StaticBoundingBox;
import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import nl.matsgemmeke.battlegrounds.item.actor.BlockActor;
import nl.matsgemmeke.battlegrounds.item.deploy.*;
import nl.matsgemmeke.battlegrounds.item.deploy.object.BlockDeploymentObject;
import nl.matsgemmeke.battlegrounds.sound.SoundEmitter;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.Directional;
import org.bukkit.block.data.FaceAttachable;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class PlaceDeploymentAction implements DeploymentAction {

    private static final int TARGET_BLOCK_SCAN_DISTANCE = 4;

    private final HitboxResolverRegistry hitboxResolverRegistry;
    private final SoundEmitter soundEmitter;
    @Nullable
    private PlaceDeploymentProperties properties;

    @Inject
    public PlaceDeploymentAction(HitboxResolverRegistry hitboxResolverRegistry, SoundEmitter soundEmitter) {
        this.hitboxResolverRegistry = hitboxResolverRegistry;
        this.soundEmitter = soundEmitter;
    }

    public void configureProperties(PlaceDeploymentProperties properties) {
        this.properties = properties;
    }

    @Override
    public Optional<DeploymentResult> perform(DeploymentContext context) {
        if (properties == null) {
            throw new IllegalStateException("Cannot perform deployment without properties configured");
        }

        Deployer deployer = context.deployer();
        List<Block> targetBlocks = deployer.getLastTwoTargetBlocks(TARGET_BLOCK_SCAN_DISTANCE);

        if (targetBlocks.size() != 2 || !targetBlocks.get(1).getType().isOccluding()) {
            return Optional.empty();
        }

        Block targetBlock = targetBlocks.get(1);
        Block adjacentBlock = targetBlocks.get(0);
        BlockFace targetBlockFace = targetBlock.getFace(adjacentBlock);

        if (targetBlockFace == null) {
            return Optional.empty();
        }

        this.placeBlock(adjacentBlock, targetBlockFace, properties.material());

        EntityKey entityKey = EntityKey.custom(context.itemName());
        HitboxProvider<StaticBoundingBox> hitboxProvider = hitboxResolverRegistry.resolveDeploymentObjectHitboxProvider();
        DestructionListener destructionListener = context.destructionListener();

        BlockDeploymentObject deploymentObject = new BlockDeploymentObject(adjacentBlock, entityKey, hitboxProvider, destructionListener);
        deploymentObject.setHealth(properties.health());

        properties.resistances().forEach(deploymentObject::addResistance);

        BlockActor actor = new BlockActor(adjacentBlock, properties.material());
        long cooldown = properties.cooldown();

        soundEmitter.playSoundSequence(properties.soundSequence(), adjacentBlock.getLocation());

        deployer.setHeldItem(null);

        return Optional.of(new DeploymentResult(deployer, deploymentObject, actor, cooldown));
    }

    private void placeBlock(Block block, BlockFace blockFace, Material material) {
        block.setType(material);

        FaceAttachable.AttachedFace attachedFace = this.getCorrespondingAttachedFace(blockFace);
        BlockState placedBlockState = block.getState();

        FaceAttachable faceAttachable = (FaceAttachable) block.getBlockData();
        faceAttachable.setAttachedFace(attachedFace);

        placedBlockState.setBlockData(faceAttachable);

        if (attachedFace == FaceAttachable.AttachedFace.WALL) {
            Directional directional = (Directional) block.getBlockData();
            directional.setFacing(blockFace);

            placedBlockState.setBlockData(directional);
        }

        placedBlockState.update(true, true);
    }

    private FaceAttachable.AttachedFace getCorrespondingAttachedFace(BlockFace blockFace) {
        switch (blockFace) {
            case UP -> {
                return FaceAttachable.AttachedFace.FLOOR;
            }
            case DOWN -> {
                return FaceAttachable.AttachedFace.CEILING;
            }
            default -> {
                return FaceAttachable.AttachedFace.WALL;
            }
        }
    }
}
