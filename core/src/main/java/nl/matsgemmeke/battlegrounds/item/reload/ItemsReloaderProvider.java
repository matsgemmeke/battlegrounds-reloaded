package nl.matsgemmeke.battlegrounds.item.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemSpecLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemsDirectoryInitializer;
import nl.matsgemmeke.battlegrounds.item.registry.ItemSpecRegistry;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class ItemsReloaderProvider implements Provider<ItemsReloader> {

    private final ItemSpecLoader itemSpecLoader;
    private final ItemSpecRegistry itemSpecRegistry;
    private final ItemsDirectoryInitializer itemsDirectoryInitializer;
    private final ReloadService reloadService;

    @Inject
    public ItemsReloaderProvider(ItemSpecLoader itemSpecLoader, ItemSpecRegistry itemSpecRegistry, ItemsDirectoryInitializer itemsDirectoryInitializer, ReloadService reloadService) {
        this.itemSpecLoader = itemSpecLoader;
        this.itemSpecRegistry = itemSpecRegistry;
        this.itemsDirectoryInitializer = itemsDirectoryInitializer;
        this.reloadService = reloadService;
    }

    @Override
    public ItemsReloader get() {
        ItemsReloader itemsReloader = new ItemsReloader(itemSpecLoader, itemSpecRegistry, itemsDirectoryInitializer);
        ReloadEntry reloadEntry = new ReloadEntry("items", 2, itemsReloader);

        reloadService.register(reloadEntry);

        return itemsReloader;
    }
}
