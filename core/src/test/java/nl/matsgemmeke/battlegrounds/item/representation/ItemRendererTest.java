package nl.matsgemmeke.battlegrounds.item.representation;

import net.kyori.adventure.text.minimessage.MiniMessage;
import nl.matsgemmeke.battlegrounds.TestUtils;
import nl.matsgemmeke.battlegrounds.item.PersistentDataEntry;
import nl.matsgemmeke.battlegrounds.util.ItemStackFactory;
import nl.matsgemmeke.battlegrounds.util.NamespacedKeyCreator;
import nl.matsgemmeke.battlegrounds.util.UUIDDataType;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemRendererTest {

    private static final UUID TEMPLATE_ID = UUID.randomUUID();
    private static final Material MATERIAL = Material.IRON_HOE;
    private static final String DISPLAY_NAME = "<gold>My item <damage>";
    private static final int DAMAGE = 3;
    private static final int PRICE = 5000;

    @Mock
    private ItemStackFactory itemStackFactory;
    @Spy
    private MiniMessage miniMessage = MiniMessage.miniMessage();
    @Mock
    private NamespacedKeyCreator namespacedKeyCreator;
    @InjectMocks
    private ItemRenderer itemRenderer;

    @Test
    @DisplayName("readTemplateId returns empty optional when given item stack has no item meta")
    void readTemplateId_nullItemMeta() {
        NamespacedKey templateIdKey = TestUtils.createNamespacedKey("template-id");

        ItemStack itemStack = mock(ItemStack.class);
        when(itemStack.getItemMeta()).thenReturn(null);

        when(namespacedKeyCreator.create("template-id")).thenReturn(templateIdKey);

        Optional<UUID> templateIdOptional = itemRenderer.readTemplateId(itemStack);

        assertThat(templateIdOptional).isEmpty();
    }

    @Test
    @DisplayName("readTemplateId returns optional with template id value from the given item stack's data container")
    void readTemplateId_successful() {
        NamespacedKey templateIdKey = TestUtils.createNamespacedKey("template-id");

        ItemStack itemStack = mock(ItemStack.class, RETURNS_DEEP_STUBS);
        when(itemStack.getItemMeta().getPersistentDataContainer().get(templateIdKey, UUIDDataType.getInstance())).thenReturn(TEMPLATE_ID);

        when(namespacedKeyCreator.create("template-id")).thenReturn(templateIdKey);

        Optional<UUID> templateIdOptional = itemRenderer.readTemplateId(itemStack);

        assertThat(templateIdOptional).hasValue(TEMPLATE_ID);
    }

    @Test
    @DisplayName("render returns item stack as is when given template has a material without item meta")
    void render_nullItemMeta() {
        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, MATERIAL, DISPLAY_NAME, DAMAGE, List.of(), List.of(), true);

        ItemStack itemStack = mock(ItemStack.class);
        when(itemStack.getItemMeta()).thenReturn(null);

        when(itemStackFactory.create(MATERIAL)).thenReturn(itemStack);

        ItemStack result = itemRenderer.render(itemTemplate, null);

        assertThat(result).isEqualTo(itemStack);

        verify(itemStack, never()).setItemMeta(any(ItemMeta.class));
    }

    @Test
    @DisplayName("render returns item stack with display name when item template specifies one")
    void render_displayName() {
        NamespacedKey templateIdKey = TestUtils.createNamespacedKey("template-id");
        PersistentDataContainer pdc = mock(PersistentDataContainer.class);

        NamespacedKey priceKey = TestUtils.createNamespacedKey("price");
        PersistentDataEntry<Integer, Integer> pde = new PersistentDataEntry<>(priceKey, PersistentDataType.INTEGER, PRICE);
        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, MATERIAL, DISPLAY_NAME, null, List.of(ItemFlag.HIDE_UNBREAKABLE), List.of(pde), true);

        ItemMeta itemMeta = mock(ItemMeta.class);
        when(itemMeta.getPersistentDataContainer()).thenReturn(pdc);

        ItemStack itemStack = mock(ItemStack.class);
        when(itemStack.getItemMeta()).thenReturn(itemMeta);

        when(itemStackFactory.create(MATERIAL)).thenReturn(itemStack);
        when(namespacedKeyCreator.create("template-id")).thenReturn(templateIdKey);

        ItemStack result = itemRenderer.render(itemTemplate, Map.of("damage", "5"));

        assertThat(result).isEqualTo(itemStack);

        verify(itemMeta).addItemFlags(ItemFlag.HIDE_UNBREAKABLE);
        verify(itemMeta).setUnbreakable(true);
        verify(itemMeta).displayName(miniMessage.deserialize("<gold>My item 5"));
        verify(pdc).set(templateIdKey, UUIDDataType.getInstance(), TEMPLATE_ID);
        verify(pdc).set(priceKey, PersistentDataType.INTEGER, PRICE);
        verify(itemStack).setItemMeta(itemMeta);
    }

    @Test
    @DisplayName("render returns item stack with damage when damage is included")
    void render_damageNotDamageable() {
        NamespacedKey templateIdKey = TestUtils.createNamespacedKey("template-id");
        PersistentDataContainer pdc = mock(PersistentDataContainer.class);

        ItemTemplate itemTemplate = new ItemTemplate(TEMPLATE_ID, MATERIAL, null, DAMAGE, List.of(), List.of(), true);

        Damageable itemMeta = mock(Damageable.class);
        when(itemMeta.getPersistentDataContainer()).thenReturn(pdc);

        ItemStack itemStack = mock(ItemStack.class);
        when(itemStack.getItemMeta()).thenReturn(itemMeta);

        when(itemStackFactory.create(MATERIAL)).thenReturn(itemStack);
        when(namespacedKeyCreator.create("template-id")).thenReturn(templateIdKey);

        ItemStack result = itemRenderer.render(itemTemplate, Map.of("damage", "5"));

        assertThat(result).isEqualTo(itemStack);

        verify(itemMeta).setUnbreakable(true);
        verify(itemMeta).setDamage(DAMAGE);
        verify(pdc).set(templateIdKey, UUIDDataType.getInstance(), TEMPLATE_ID);
        verify(itemStack).setItemMeta(itemMeta);
    }
}
