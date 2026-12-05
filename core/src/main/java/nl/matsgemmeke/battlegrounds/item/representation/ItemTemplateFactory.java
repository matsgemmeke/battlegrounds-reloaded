package nl.matsgemmeke.battlegrounds.item.representation;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.configuration.item.DataSpec;
import nl.matsgemmeke.battlegrounds.configuration.item.ItemSpec;
import nl.matsgemmeke.battlegrounds.item.PersistentDataEntry;
import nl.matsgemmeke.battlegrounds.util.NamespacedKeyCreator;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class ItemTemplateFactory {

    private final NamespacedKeyCreator namespacedKeyCreator;

    @Inject
    public ItemTemplateFactory(NamespacedKeyCreator namespacedKeyCreator) {
        this.namespacedKeyCreator = namespacedKeyCreator;
    }

    public ItemTemplate createNew(ItemSpec spec) {
        UUID id = UUID.randomUUID();
        Material material = Material.valueOf(spec.material);
        String displayName = spec.displayName;
        int damage = spec.damage;
        boolean unbreakable = spec.unbreakable;

        List<ItemFlag> itemFlags = spec.itemFlags.stream()
                .map(ItemFlag::valueOf)
                .toList();

        List<PersistentDataEntry<?, ?>> dataEntries = spec.data.values().stream()
                .map(this::createPersistentDataEntry)
                .collect(Collectors.toUnmodifiableList());

        return new ItemTemplate(id, material, displayName, damage, itemFlags, dataEntries, unbreakable);
    }

    private PersistentDataEntry<?, ?> createPersistentDataEntry(DataSpec spec) {
        NamespacedKey namespacedKey = namespacedKeyCreator.create(spec.key);

        return switch (spec.type) {
            case "INTEGER" -> {
                int value = this.parseInt(spec.value);
                yield new PersistentDataEntry<>(namespacedKey, PersistentDataType.INTEGER, value);
            }
            case "STRING" -> new PersistentDataEntry<>(namespacedKey, PersistentDataType.STRING, spec.value);
            default -> throw new ItemTemplateDefinitionException("Unsupported data type: " + spec.type);
        };
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new ItemTemplateDefinitionException("Data entry was defined as an integer, but the value \"%s\" is invalid".formatted(value), e);
        }
    }
}
