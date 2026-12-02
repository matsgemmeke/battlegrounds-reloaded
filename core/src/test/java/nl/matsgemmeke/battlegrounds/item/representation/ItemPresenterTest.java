package nl.matsgemmeke.battlegrounds.item.representation;

import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ItemPresenterTest {

    private static final UUID TEMPLATE_ID = UUID.randomUUID();

    @Mock
    private ItemRenderer itemRenderer;

    @Test
    @DisplayName("matches returns false when given item stack's data has no template id")
    void matches_nullTemplateId() {
        ItemStack itemStack = mock(ItemStack.class);

        when(itemRenderer.readTemplateId(itemStack)).thenReturn(Optional.empty());

        ItemPresenter itemPresenter = new ItemPresenter(itemRenderer, null);
        boolean matches = itemPresenter.matches(itemStack);

        assertThat(matches).isFalse();
    }

    @Test
    @DisplayName("matches returns false when given item stack's template id does not equal the item template's")
    void matches_differentTemplateId() {
        ItemStack itemStack = mock(ItemStack.class);
        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, null, null, null, null, null, false);

        when(itemRenderer.readTemplateId(itemStack)).thenReturn(Optional.of(UUID.randomUUID()));

        ItemPresenter itemPresenter = new ItemPresenter(itemRenderer, itemTemplate);
        boolean matches = itemPresenter.matches(itemStack);

        assertThat(matches).isFalse();
    }

    @Test
    @DisplayName("matches returns true when given item stack's template id equals the item template's")
    void matches_successful() {
        ItemStack itemStack = mock(ItemStack.class);
        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, null, null, null, null, null, false);

        when(itemRenderer.readTemplateId(itemStack)).thenReturn(Optional.of(TEMPLATE_ID));

        ItemPresenter itemPresenter = new ItemPresenter(itemRenderer, itemTemplate);
        boolean matches = itemPresenter.matches(itemStack);

        assertThat(matches).isTrue();
    }

    @Test
    @DisplayName("update returns updated item stack from the item renderer")
    void update() {
        ItemStack itemStack = mock(ItemStack.class);
        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, null, null, null, null, null, false);
        Map<String, String> values = Map.of("placeholder", "value");

        when(itemRenderer.render(itemTemplate, values)).thenReturn(itemStack);

        ItemPresenter itemPresenter = new ItemPresenter(itemRenderer, itemTemplate);
        itemPresenter.setPlaceholderValue("placeholder", "value");
        ItemStack result = itemPresenter.update();

        assertThat(result).isEqualTo(itemStack);
    }
}
