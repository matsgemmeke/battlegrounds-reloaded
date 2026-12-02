package nl.matsgemmeke.battlegrounds.item.representation;

import nl.matsgemmeke.battlegrounds.item.PersistentDataEntry;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public record ItemTemplate(
        UUID id,
        Material material,
        @Nullable
        String displayName,
        @Nullable
        Integer damage,
        List<ItemFlag> itemFlags,
        List<PersistentDataEntry<?, ?>> dataEntries,
        boolean unbreakable
) {
}
