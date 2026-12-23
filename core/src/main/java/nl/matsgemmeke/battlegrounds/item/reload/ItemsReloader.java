package nl.matsgemmeke.battlegrounds.item.reload;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemSpecLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemsDirectoryInitializer;
import nl.matsgemmeke.battlegrounds.item.registry.ItemSpecRegistry;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class ItemsReloader implements Reloader {

    private final ItemSpecLoader itemSpecLoader;
    private final ItemSpecRegistry itemSpecRegistry;
    private final ItemsDirectoryInitializer itemsDirectoryInitializer;

    @Inject
    public ItemsReloader(ItemSpecLoader itemSpecLoader, ItemSpecRegistry itemSpecRegistry, ItemsDirectoryInitializer itemsDirectoryInitializer) {
        this.itemSpecLoader = itemSpecLoader;
        this.itemSpecRegistry = itemSpecRegistry;
        this.itemsDirectoryInitializer = itemsDirectoryInitializer;
    }

    @Override
    public void reload() {
        itemsDirectoryInitializer.initializeItemsDirectory();
        itemSpecRegistry.clear();

        itemSpecLoader.loadGunSpecs().forEach(spec -> itemSpecRegistry.addGunSpec(spec.name, spec));
        itemSpecLoader.loadEquipmentSpecs().forEach(spec -> itemSpecRegistry.addEquipmentSpec(spec.name, spec));
        itemSpecLoader.loadMeleeWeaponSpecs().forEach(spec -> itemSpecRegistry.addMeleeWeaponSpec(spec.name, spec));
    }
}
