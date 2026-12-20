package nl.matsgemmeke.battlegrounds.item.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.item.registry.ItemSpecRegistry;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class ItemsReloaderProvider implements Provider<ItemsReloader> {

    private final ItemSpecRegistry itemSpecRegistry;
    private final ReloadService reloadService;

    @Inject
    public ItemsReloaderProvider(ItemSpecRegistry itemSpecRegistry, ReloadService reloadService) {
        this.itemSpecRegistry = itemSpecRegistry;
        this.reloadService = reloadService;
    }

    @Override
    public ItemsReloader get() {
        ItemsReloader itemsReloader = new ItemsReloader(itemSpecRegistry);
        ReloadEntry reloadEntry = new ReloadEntry("items", 2, itemsReloader);

        reloadService.register(reloadEntry);

        return itemsReloader;
    }
}
