package nl.matsgemmeke.battlegrounds.item.deploy.activator;

import nl.matsgemmeke.battlegrounds.item.deploy.Deployer;
import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DefaultActivatorTest {

    @Mock
    private ItemPresenter itemPresenter;
    @InjectMocks
    private DefaultActivator activator;

    @Test
    @DisplayName("isReady returns false when activator is not prepared")
    void isReady_notPrepared() {
        boolean ready = activator.isReady();

        assertThat(ready).isFalse();
    }

    @Test
    @DisplayName("isReady returns true when activator is prepared")
    void isReady_prepared() {
        Deployer deployer = mock(Deployer.class);

        activator.prepare(deployer);
        boolean ready = activator.isReady();

        assertThat(ready).isTrue();
    }

    @Test
    @DisplayName("isMatching returns true when item presenter matches with given item stack")
    void isMatching_matches() {
        ItemStack itemStack = new ItemStack(Material.SHEARS);

        when(itemPresenter.matches(itemStack)).thenReturn(true);

        boolean matches = activator.isMatching(itemStack);

        assertThat(matches).isTrue();
    }

    @Test
    @DisplayName("isMatching returns false when item presenter does not match with given item stack")
    void isMatching_noMatch() {
        ItemStack itemStack = new ItemStack(Material.SHEARS);

        when(itemPresenter.matches(itemStack)).thenReturn(false);

        boolean matches = activator.isMatching(itemStack);

        assertThat(matches).isFalse();
    }

    @Test
    @DisplayName("prepare readies the activator once and sets deployer held item")
    void prepare() {
        Deployer deployer = mock(Deployer.class);
        ItemStack itemStack = new ItemStack(Material.SHEARS);

        when(itemPresenter.update()).thenReturn(itemStack);

        activator.prepare(deployer);
        activator.prepare(deployer);

        assertThat(activator.isReady()).isTrue();

        verify(deployer).setHeldItem(itemStack);
    }

    @Test
    @DisplayName("remove returns false when activator is not prepared")
    void remove_unprepared() {
        boolean removed = activator.remove();

        assertThat(removed).isFalse();
    }

    @Test
    @DisplayName("remove returns true and removes item from deployer when activator is prepared")
    void remove_prepared() {
        Deployer deployer = mock(Deployer.class);
        ItemStack itemStack = new ItemStack(Material.SHEARS);

        when(itemPresenter.update()).thenReturn(itemStack);

        activator.prepare(deployer);
        boolean removed = activator.remove();

        assertThat(removed).isTrue();

        verify(deployer).removeItem(itemStack);
    }
}
