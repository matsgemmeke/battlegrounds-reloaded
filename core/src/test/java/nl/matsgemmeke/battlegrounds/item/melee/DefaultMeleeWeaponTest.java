package nl.matsgemmeke.battlegrounds.item.melee;

import nl.matsgemmeke.battlegrounds.MockUtils;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadPerformer;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.throwing.ThrowHandler;
import nl.matsgemmeke.battlegrounds.util.Procedure;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DefaultMeleeWeaponTest {

    private static final String NAME = "Combat Knife";

    @Mock
    private MeleeWeaponUser user;
    @Mock
    private ReloadSystem reloadSystem;

    private DefaultMeleeWeapon meleeWeapon;

    @BeforeEach
    void setUp() {
        meleeWeapon = new DefaultMeleeWeapon();
    }

    @Test
    @DisplayName("assign sets the user")
    void assign_setUser() {
        meleeWeapon.assign(user);

        assertThat(meleeWeapon.getUser()).hasValue(user);
    }

    @Test
    @DisplayName("unassign sets the user to null")
    void unassign_removesUser() {
        meleeWeapon.assign(user);
        meleeWeapon.unassign();

        assertThat(meleeWeapon.getUser()).isEmpty();
    }

    @Test
    void isMatchingReturnsFalseWhenDisplayItemTemplateIsNull() {
        ItemStack itemStack = new ItemStack(Material.IRON_SWORD);

        boolean matching = meleeWeapon.isMatching(itemStack);

        assertThat(matching).isFalse();
    }

    @ParameterizedTest
    @CsvSource({ "true,true", "false,false" })
    @DisplayName("isMatching returns whether item presenter matches given item stack")
    void isMatching_matchesGivenItemStack(boolean matchesItemStack, boolean expectedResult) {
        ItemStack itemStack = new ItemStack(Material.IRON_SWORD);

        ItemPresenter itemPresenter = mock(ItemPresenter.class);
        when(itemPresenter.matches(itemStack)).thenReturn(matchesItemStack);

        meleeWeapon.setItemPresenter(itemPresenter);
        boolean matching = meleeWeapon.isMatching(itemStack);

        assertThat(matching).isEqualTo(expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "0,true", "1,false" })
    @DisplayName("isSelfContained returns whether the melee weapon carries only one resource")
    void isSelfContained(int maxReserveAmount, boolean expectedResult) {
        ResourceContainer resourceContainer = new ResourceContainer(1, 1, 0, maxReserveAmount);

        meleeWeapon.setResourceContainer(resourceContainer);
        boolean selfContained = meleeWeapon.isSelfContained();

        assertThat(selfContained).isEqualTo(expectedResult);
    }

    @Test
    @DisplayName("cancelReload cancels reload system")
    void cancelReload_cancelsReload() {
        meleeWeapon.setReloadSystem(reloadSystem);
        meleeWeapon.cancelReload();

        verify(reloadSystem).cancelReload();
    }

    @Test
    @DisplayName("isReloadAvailable returns false when reload system is already performing")
    void isReloadAvailable_whenReloading() {
        when(reloadSystem.isPerforming()).thenReturn(true);

        meleeWeapon.setReloadSystem(reloadSystem);
        boolean reloadAvailable = meleeWeapon.isReloadAvailable();

        assertThat(reloadAvailable).isFalse();
    }

    @ParameterizedTest
    @CsvSource({ "1,0", "0,0" })
    @DisplayName("isReloadAvailable returns false when ResourceContainer does not contain sufficient resources")
    void isReloadAvailable_whenCapacityIsFull(int loadedAmount, int reserveAmount) {
        ResourceContainer resourceContainer = new ResourceContainer(1, loadedAmount, reserveAmount, 0);

        when(reloadSystem.isPerforming()).thenReturn(false);

        meleeWeapon.setReloadSystem(reloadSystem);
        meleeWeapon.setResourceContainer(resourceContainer);
        boolean reloadAvailable = meleeWeapon.isReloadAvailable();

        assertThat(reloadAvailable).isFalse();
    }

    @Test
    @DisplayName("isReloadAvailable returns true when not reloading and ResourceContainer has sufficient resources")
    void isReloadAvailable_notReloadingAndSufficientResources() {
        ResourceContainer resourceContainer = new ResourceContainer(1, 0, 1, 1);

        when(reloadSystem.isPerforming()).thenReturn(false);

        meleeWeapon.setReloadSystem(reloadSystem);
        meleeWeapon.setResourceContainer(resourceContainer);
        boolean reloadAvailable = meleeWeapon.isReloadAvailable();

        assertThat(reloadAvailable).isTrue();
    }

    @ParameterizedTest
    @CsvSource({ "true,true", "false,false" })
    @DisplayName("isReloading returns whether reload system is reloading")
    void isReloading_returnsReloadSystemReloadingState(boolean reloadSystemReload, boolean expectedResult) {
        when(reloadSystem.isPerforming()).thenReturn(reloadSystemReload);

        meleeWeapon.setReloadSystem(reloadSystem);
        boolean reloading = meleeWeapon.isReloading();

        assertThat(reloading).isEqualTo(expectedResult);
    }

    @Test
    @DisplayName("reload start reload system performance that updates the item stack")
    void reload_performsReload() {
        ItemStack itemStack = new ItemStack(Material.IRON_SWORD);
        ReloadPerformer performer = mock(ReloadPerformer.class);
        ResourceContainer resourceContainer = new ResourceContainer(1, 0, 0, 1);

        ItemPresenter itemPresenter = mock(ItemPresenter.class);
        when(itemPresenter.update()).thenReturn(itemStack);

        doAnswer(MockUtils.answerApplyReloadProcedure()).when(reloadSystem).performReload(eq(performer), any(Procedure.class));

        meleeWeapon.setItemPresenter(itemPresenter);
        meleeWeapon.setReloadSystem(reloadSystem);
        meleeWeapon.setResourceContainer(resourceContainer);
        meleeWeapon.reload(performer);

        verify(performer).setHeldItem(itemStack);
    }

    @Test
    void performThrowDoesNothingWhenThrowHandlerIsNull() {
        assertThatCode(() -> meleeWeapon.performThrow(user)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("performThrow deletes to ThrowHandler and unassigns user when no more resources are left")
    void performThrow_delegatesToThrowHandler() {
        ResourceContainer resourceContainer = new ResourceContainer(1, 0, 0, 1);
        ThrowHandler throwHandler = mock(ThrowHandler.class);

        meleeWeapon.setResourceContainer(resourceContainer);
        meleeWeapon.configureThrowHandler(throwHandler);
        meleeWeapon.assign(user);
        meleeWeapon.performThrow(user);

        assertThat(meleeWeapon.getUser()).isEmpty();

        verify(throwHandler).performThrow(user);
    }

    @Test
    void updateReturnsFalseWhenDisplayItemTemplateIsNull() {
        boolean updated = meleeWeapon.update();

        assertThat(updated).isFalse();
    }

    @Test
    void updateReturnsTrueAndCreatesNewItemStack() {
        ItemStack itemStack = new ItemStack(Material.IRON_SWORD);
        ResourceContainer resourceContainer = new ResourceContainer(1, 1, 2, 2);

        ItemPresenter itemPresenter = mock(ItemPresenter.class);
        when(itemPresenter.update()).thenReturn(itemStack);

        meleeWeapon.setName(NAME);
        meleeWeapon.setItemPresenter(itemPresenter);
        meleeWeapon.setResourceContainer(resourceContainer);
        boolean updated = meleeWeapon.update();

        assertThat(updated).isTrue();

        verify(itemPresenter).setPlaceholderValue("loaded-amount", "1");
        verify(itemPresenter).setPlaceholderValue("reserve-amount", "2");
    }
}
