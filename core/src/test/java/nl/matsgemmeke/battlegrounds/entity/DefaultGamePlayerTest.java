package nl.matsgemmeke.battlegrounds.entity;

import nl.matsgemmeke.battlegrounds.compatibility.VersionAdapter;
import nl.matsgemmeke.battlegrounds.entity.damage.Damage;
import nl.matsgemmeke.battlegrounds.entity.damage.DamageType;
import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponentType;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import nl.matsgemmeke.battlegrounds.item.Matchable;
import nl.matsgemmeke.battlegrounds.sound.SoundCue;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DefaultGamePlayerTest {

    private static final int ITEM_SLOT = 5;

    private static final float SOUND_VOLUME = 1.0f;
    private static final float SOUND_PITCH = 2.0f;

    @Mock
    private HitboxResolver<Player> hitboxResolver;
    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private Player player;
    @Mock
    private VersionAdapter versionAdapter;
    @InjectMocks
    private DefaultGamePlayer gamePlayer;

    @BeforeEach
    void setUp() {
        MockBukkit.mock();
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    void getUniqueIdReturnsPlayerUUID() {
        UUID playerUniqueId = UUID.randomUUID();
        when(player.getUniqueId()).thenReturn(playerUniqueId);

        UUID uniqueId = gamePlayer.getUniqueId();

        assertThat(uniqueId).isEqualTo(playerUniqueId);
    }

    @Test
    @DisplayName("getVelocity returns player's velocity")
    void getVelocity_returnsPlayerVelocity() {
        Vector playerVelocity = new Vector();

        when(player.getVelocity()).thenReturn(playerVelocity);

        Vector gamePlayerVelocity = gamePlayer.getVelocity();

        assertThat(gamePlayerVelocity).isEqualTo(playerVelocity);
    }

    @ParameterizedTest
    @CsvSource({ "true,true", "false,false" })
    @DisplayName("isValid returns whether player is valid")
    void isValid_returnsWhetherPlayerIsValid(boolean playerValid, boolean expected) {
        when(player.isValid()).thenReturn(playerValid);

        boolean valid = gamePlayer.isValid();

        assertThat(valid).isEqualTo(expected);
    }

    @Test
    void addPotionEffectAddsPotionEffectToPlayer() {
        PotionEffect potionEffect = mock(PotionEffect.class);

        gamePlayer.addPotionEffect(potionEffect);

        verify(player).addPotionEffect(potionEffect);
    }

    @Test
    void getPotionEffectReturnsEmptyOptionalWhenPlayerDoesNotHaveGivenPotionEffectType() {
        when(player.getPotionEffect(PotionEffectType.SPEED)).thenReturn(null);

        Optional<PotionEffect> potionEffectOptional = gamePlayer.getPotionEffect(PotionEffectType.SPEED);

        assertThat(potionEffectOptional).isEmpty();
    }

    @Test
    void getPotionEffectReturnsOptionalWithActivePotionEffectOnPlayer() {
        PotionEffect potionEffect = mock(PotionEffect.class);

        when(player.getPotionEffect(PotionEffectType.SPEED)).thenReturn(potionEffect);

        Optional<PotionEffect> potionEffectOptional = gamePlayer.getPotionEffect(PotionEffectType.SPEED);

        assertThat(potionEffectOptional).hasValue(potionEffect);
    }

    @Test
    void removePotionEffectRemovesPotionEffectFromPlayer() {
        gamePlayer.removePotionEffect(PotionEffectType.SPEED);

        verify(player).removePotionEffect(PotionEffectType.SPEED);
    }

    @Test
    void canReceiveRecoilReturnsFalseWhenPlayerIsNotOnline() {
        when(player.isOnline()).thenReturn(false);

        boolean receiveRecoil = gamePlayer.canReceiveRecoil();

        assertThat(receiveRecoil).isFalse();
    }

    @Test
    void canReceiveRecoilReturnsFalseWhenPlayerIsDead() {
        when(player.isOnline()).thenReturn(true);
        when(player.isDead()).thenReturn(true);

        boolean receiveRecoil = gamePlayer.canReceiveRecoil();

        assertThat(receiveRecoil).isFalse();
    }

    @Test
    void canReceiveRecoilReturnsTrueWhenPlayerIsActive() {
        when(player.isOnline()).thenReturn(true);
        when(player.isDead()).thenReturn(false);

        boolean receiveRecoil = gamePlayer.canReceiveRecoil();

        assertThat(receiveRecoil).isTrue();
    }

    @Test
    void damageAppliesNoDamageWhenPlayerIsDead() {
        when(player.isDead()).thenReturn(true);

        Damage damage = new Damage(10.0, DamageType.BULLET_DAMAGE, HitboxComponentType.TORSO);

        double damageDealt = gamePlayer.damage(damage);

        assertThat(damageDealt).isEqualTo(0.0);

        verify(player, never()).setHealth(anyDouble());
    }

    @Test
    void damageAppliesNoDamageWhenPlayerHasNoHealth() {
        when(player.getHealth()).thenReturn(0.0);
        when(player.isDead()).thenReturn(false);

        Damage damage = new Damage(10.0, DamageType.BULLET_DAMAGE, HitboxComponentType.TORSO);

        double damageDealt = gamePlayer.damage(damage);

        assertThat(damageDealt).isEqualTo(0.0);

        verify(player, never()).setHealth(anyDouble());
    }

    @NotNull
    static Stream<Arguments> damageScenarios() {
        return Stream.of(
                arguments(10.0, 10.0, 20.0, 18.0),
                arguments(1000.0, 1000.0, 20.0, 0.0)
        );
    }

    @ParameterizedTest
    @MethodSource("damageScenarios")
    void damageReturnsDealtDamageAndLowersHealth(double damageAmount, double expectedDamageDealt, double health, double expectedHealth) {
        when(player.getHealth()).thenReturn(health);
        when(player.isDead()).thenReturn(false);

        Damage damage = new Damage(damageAmount, DamageType.BULLET_DAMAGE, HitboxComponentType.TORSO);

        double damageDealt = gamePlayer.damage(damage);

        assertThat(damageDealt).isEqualTo(expectedDamageDealt);

        verify(player).setHealth(expectedHealth);
    }

    @Test
    void getAttackStrengthReturnsPlayerAttackCooldown() {
        float attackCooldown = 0.5F;

        when(player.getAttackCooldown()).thenReturn(attackCooldown);

        float attackStrength = gamePlayer.getAttackStrength();

        assertThat(attackStrength).isEqualTo(attackCooldown);
    }

    @Test
    @DisplayName("addItem adds given item stack to player's inventory")
    void addItem_addsItemToInventory() {
        ItemStack itemStack = mock(ItemStack.class);
        PlayerInventory inventory = mock(PlayerInventory.class);

        when(player.getInventory()).thenReturn(inventory);

        gamePlayer.addItem(itemStack);

        verify(inventory).addItem(itemStack);
    }

    @Test
    void getHeldItemReturnsItemInMainHand() {
        ItemStack itemStack = mock(ItemStack.class);

        PlayerInventory inventory = mock(PlayerInventory.class);
        when(inventory.getItemInMainHand()).thenReturn(itemStack);

        when(player.getInventory()).thenReturn(inventory);

        ItemStack heldItem = gamePlayer.getHeldItem();

        assertThat(heldItem).isEqualTo(itemStack);
    }

    @Test
    void setHeldItemSetsItemInMainHand() {
        ItemStack itemStack = mock(ItemStack.class);

        PlayerInventory inventory = mock(PlayerInventory.class);
        when(player.getInventory()).thenReturn(inventory);

        gamePlayer.setHeldItem(itemStack);

        verify(inventory).setItemInMainHand(itemStack);
    }

    @Test
    void getDeployLocationReturnsPlayerEyeLocation() {
        Location eyeLocation = new Location(null, 1, 1, 1);
        when(player.getEyeLocation()).thenReturn(eyeLocation);

        Location deployLocation = gamePlayer.getDeployLocation();

        assertThat(deployLocation).isEqualTo(eyeLocation);
    }

    @Test
    @DisplayName("getHitbox returns hitbox instance created from hitbox resolver")
    void getHitbox() {
        Hitbox hitbox = mock(Hitbox.class);

        when(hitboxResolver.resolveHitbox(player)).thenReturn(hitbox);

        Hitbox result = gamePlayer.getHitbox();

        assertThat(result).isEqualTo(hitbox);
    }

    @Test
    void getItemSlotReturnsOptionalWithSlotNumberOfMatchingItemStack() {
        ItemStack itemStack = new ItemStack(Material.IRON_HOE);
        ItemStack[] contents = new ItemStack[] { null, itemStack, null };

        Matchable item = mock(Matchable.class);
        when(item.isMatching(itemStack)).thenReturn(true);

        when(player.getInventory().getContents()).thenReturn(contents);

        Optional<Integer> itemSlot = gamePlayer.getItemSlot(item);

        assertThat(itemSlot).hasValue(1);
    }

    @Test
    void getItemSlotReturnsEmptyOptionalWhenNoneOfTheInventoryContentsMatchWithGivenItemStack() {
        ItemStack itemStack = new ItemStack(Material.IRON_HOE);
        ItemStack[] contents = new ItemStack[] { null, itemStack, null };

        Matchable item = mock(Matchable.class);
        when(item.isMatching(itemStack)).thenReturn(false);

        when(player.getInventory().getContents()).thenReturn(contents);

        Optional<Integer> itemSlot = gamePlayer.getItemSlot(item);

        assertThat(itemSlot).isEmpty();
    }

    @Test
    @DisplayName("hasItem returns whether player has any item stack that matches with given item")
    void hasItem_returnsWhetherItemMatchesWithAnyItemStack() {
        ItemStack itemStack = new ItemStack(Material.IRON_HOE);
        ItemStack[] contents = new ItemStack[] { null, itemStack, null };

        Matchable item = mock(Matchable.class);
        when(item.isMatching(itemStack)).thenReturn(true);

        when(player.getInventory().getContents()).thenReturn(contents);

        boolean hasItem = gamePlayer.hasItem(item);

        assertThat(hasItem).isTrue();
    }

    @Test
    @DisplayName("setItem sets given item stack in the player's inventory at the given slot")
    void setItem_setsItemInPlayerInventory() {
        ItemStack itemStack = mock(ItemStack.class);
        PlayerInventory playerInventory = mock(PlayerInventory.class);

        when(player.getInventory()).thenReturn(playerInventory);

        gamePlayer.setItem(ITEM_SLOT, itemStack);

        verify(playerInventory).setItem(ITEM_SLOT, itemStack);
    }

    @Test
    void getLastTwoTargetBlocksReturnsPlayerTargetBlocks() {
        int maxDistance = 3;
        List<Block> targetBlocks = List.of(mock(Block.class), mock(Block.class));

        when(player.getLastTwoTargetBlocks(null, maxDistance)).thenReturn(targetBlocks);

        List<Block> result = gamePlayer.getLastTwoTargetBlocks(maxDistance);

        assertThat(result).isEqualTo(targetBlocks);
    }

    @Test
    void getRelativeAccuracyReturnsNormalValueWhenStandingStill() {
        float accuracy = gamePlayer.getRelativeAccuracy();

        assertThat(accuracy).isEqualTo(1.0f);
    }

    @Test
    void getRelativeAccuracyReturnsMoreAccurateleFireWhenSneaking() {
        when(player.isSneaking()).thenReturn(true);

        float accuracy = gamePlayer.getRelativeAccuracy();

        assertThat(accuracy).isEqualTo(2.0f);
    }

    @Test
    void getRelativeAccuracyReturnsLessAccurateleFireWhenSprinting() {
        when(player.isSprinting()).thenReturn(true);

        float accuracy = gamePlayer.getRelativeAccuracy();

        assertThat(accuracy).isEqualTo(0.5f);
    }

    @Test
    void getThrowDirectionReturnsPlayerEyeLocation() {
        Location eyeLocation = new Location(null, 1, 1, 1, 0.0f, 0.0f);

        when(player.getEyeLocation()).thenReturn(eyeLocation);

        Location throwDirection = gamePlayer.getThrowDirection();

        assertThat(throwDirection).isEqualTo(eyeLocation);
    }

    @Test
    void applyReloadingStateSetsFoodLevel() {
        gamePlayer.applyReloadingState();

        verify(player).setFoodLevel(6);
    }

    @Test
    void resetReloadingStateResetsFoodLevel() {
        when(player.getFoodLevel()).thenReturn(10);

        gamePlayer.applyReloadingState();
        gamePlayer.resetReloadingState();

        verify(player).setFoodLevel(10);
    }

    @Test
    @DisplayName("applyViewMagnification calls version adapter walk speed function")
    void applyViewMagnification() {
        float magnification = -0.1f;

        gamePlayer.applyViewMagnification(magnification);

        verify(versionAdapter).setWalkSpeed(player, magnification);
    }

    @Test
    void launchProjectileMakesPlayerLaunchProjectileWithGivenArguments() {
        Class<? extends Projectile> projectileClass = Arrow.class;
        Vector velocity = new Vector(1.0, 1.0, 1.0);

        gamePlayer.launchProjectile(projectileClass, velocity);

        verify(player).launchProjectile(projectileClass, velocity);
    }

    @Test
    @DisplayName("modifyCameraRotation calls version adapter rotation function")
    void modifyCameraRotation() {
        gamePlayer.modifyCameraRotation(1.0f, 1.0f);

        verify(versionAdapter).setPlayerRotation(player, 1.0f, 1.0f);
    }

    @Test
    @DisplayName("playSound plays given sound cue to player at given location")
    void playSound() {
        Location location = new Location(null, 1, 2, 3);
        SoundCue soundCue = new SoundCue(null, SOUND_VOLUME, SOUND_PITCH);

        gamePlayer.playSound(location, soundCue);

        verify(player).playSound(location, (Sound) null, SOUND_VOLUME, SOUND_PITCH);
    }

    @Test
    void removeItemStackFromInventory() {
        ItemStack itemStack = mock(ItemStack.class);

        PlayerInventory inventory = mock(PlayerInventory.class);
        when(player.getInventory()).thenReturn(inventory);

        gamePlayer.removeItem(itemStack);

        verify(inventory).removeItem(itemStack);
    }

    @Test
    void getShootingDirectionReturnSlightlyAlteredEyeLocation() {
        Location eyeLocation = new Location(null, 1.0, 1.0, 1.0);

        when(player.getEyeLocation()).thenReturn(eyeLocation.clone());

        Location result = gamePlayer.getShootingDirection();

        assertThat(result).isNotEqualTo(eyeLocation);
        assertThat(result.getX()).isEqualTo(eyeLocation.getX());
        assertThat(result.getY()).isNotEqualTo(eyeLocation.getY());
        assertThat(result.getZ()).isEqualTo(eyeLocation.getZ());
    }
}
