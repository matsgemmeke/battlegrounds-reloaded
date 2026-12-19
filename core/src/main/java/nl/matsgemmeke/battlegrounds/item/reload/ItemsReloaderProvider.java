package nl.matsgemmeke.battlegrounds.item.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class ItemsReloaderProvider implements Provider<ItemsReloader> {

    private final ReloadService reloadService;

    @Inject
    public ItemsReloaderProvider(ReloadService reloadService) {
        this.reloadService = reloadService;
    }

    @Override
    public ItemsReloader get() {
        ItemsReloader itemsReloader = new ItemsReloader();
        ReloadEntry reloadEntry = new ReloadEntry("items", 2, itemsReloader);

        reloadService.register(reloadEntry);

        return itemsReloader;
    }
}
