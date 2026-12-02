package nl.matsgemmeke.battlegrounds.item.representation;

import nl.matsgemmeke.battlegrounds.configuration.item.DataSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.ItemSpec;
import nl.matsgemmeke.battlegrounds.util.NamespacedKeyCreator;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemTemplateFactoryTest {

    private static final String DISPLAY_NAME = "<gold>My test item";
    private static final int DAMAGE = 3;

    private Plugin plugin;

    @Mock
    private NamespacedKeyCreator namespacedKeyCreator;
    @InjectMocks
    private ItemTemplateFactory itemTemplateFactory;

    @BeforeEach
    void setUp() {
        MockBukkit.mock();
        plugin = MockBukkit.createMockPlugin("Battlegrounds");
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    @DisplayName("createNew throws ItemTemplateDefinitionException when given spec has integer data with invalid value")
    void createNew_invalidIntegerData() {
        NamespacedKey integerDataKey = new NamespacedKey(plugin, "integer-data");

        DataSpec integerDataSpec = new DataSpec();
        integerDataSpec.key = "integer-data";
        integerDataSpec.type = "INTEGER";
        integerDataSpec.value = "invalid";

        ItemSpec spec = new ItemSpec();
        spec.material = "IRON_HOE";
        spec.data = Map.of("integer-data", integerDataSpec);
        spec.unbreakable = true;

        when(namespacedKeyCreator.create("integer-data")).thenReturn(integerDataKey);

        assertThatThrownBy(() -> itemTemplateFactory.createNew(spec))
                .isInstanceOf(ItemTemplateDefinitionException.class)
                .hasMessage("Data entry was defined as an integer, but the value \"invalid\" is invalid");
    }

    @Test
    @DisplayName("createNew throws ItemTemplateDefinitionException when given spec has data with invalid type")
    void createNew_invalidDataType() {
        DataSpec invalidDataSpec = new DataSpec();
        invalidDataSpec.key = "invalid-data";
        invalidDataSpec.type = "INVALID";
        invalidDataSpec.value = "invalid";

        ItemSpec spec = new ItemSpec();
        spec.material = "IRON_HOE";
        spec.data = Map.of("invalid-data", invalidDataSpec);
        spec.unbreakable = true;

        assertThatThrownBy(() -> itemTemplateFactory.createNew(spec))
                .isInstanceOf(ItemTemplateDefinitionException.class)
                .hasMessage("Unsupported data type: INVALID");
    }

    @Test
    @DisplayName("createNew returns ItemTemplate instance with ItemSpec properties")
    void createNew_returnsItemTemplate() {
        NamespacedKey stringDataKey = new NamespacedKey(plugin, "string-data");
        NamespacedKey integerDataKey = new NamespacedKey(plugin, "integer-data");

        DataSpec stringDataSpec = new DataSpec();
        stringDataSpec.key = "string-data";
        stringDataSpec.type = "STRING";
        stringDataSpec.value = "test";

        DataSpec integerDataSpec = new DataSpec();
        integerDataSpec.key = "integer-data";
        integerDataSpec.type = "INTEGER";
        integerDataSpec.value = "5";

        ItemSpec spec = new ItemSpec();
        spec.material = "IRON_HOE";
        spec.displayName = DISPLAY_NAME;
        spec.damage = DAMAGE;
        spec.itemFlags = List.of("HIDE_ATTRIBUTES");
        spec.data = Map.of("string-data", stringDataSpec, "integer-data", integerDataSpec);
        spec.unbreakable = true;

        when(namespacedKeyCreator.create("string-data")).thenReturn(stringDataKey);
        when(namespacedKeyCreator.create("integer-data")).thenReturn(integerDataKey);

        ItemTemplate itemTemplate = itemTemplateFactory.createNew(spec);

        assertThat(itemTemplate.id()).isNotNull();
        assertThat(itemTemplate.material()).isEqualTo(Material.IRON_HOE);
        assertThat(itemTemplate.displayName()).isEqualTo(DISPLAY_NAME);
        assertThat(itemTemplate.damage()).isEqualTo(DAMAGE);
        assertThat(itemTemplate.itemFlags()).containsExactly(ItemFlag.HIDE_ATTRIBUTES);
        assertThat(itemTemplate.dataEntries()).satisfiesExactlyInAnyOrder(dataEntry -> {
            assertThat(dataEntry.type()).isEqualTo(PersistentDataType.STRING);
            assertThat(dataEntry.value()).isEqualTo("test");
        }, dataEntry -> {
            assertThat(dataEntry.type()).isEqualTo(PersistentDataType.INTEGER);
            assertThat(dataEntry.value()).isEqualTo(5);
        });
        assertThat(itemTemplate.unbreakable()).isTrue();
    }
}
