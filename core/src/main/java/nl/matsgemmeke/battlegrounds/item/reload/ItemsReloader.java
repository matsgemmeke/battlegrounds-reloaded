package nl.matsgemmeke.battlegrounds.item.reload;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.item.registry.ItemSpecRegistry;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class ItemsReloader implements Reloader {

    private final ItemSpecRegistry itemSpecRegistry;

    @Inject
    public ItemsReloader(ItemSpecRegistry itemSpecRegistry) {
        this.itemSpecRegistry = itemSpecRegistry;
    }

    @Override
    public void reload() {
        itemSpecRegistry.clear();
    }
}
