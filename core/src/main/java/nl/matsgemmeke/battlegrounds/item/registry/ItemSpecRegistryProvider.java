package nl.matsgemmeke.battlegrounds.item.registry;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemSpecLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemsDirectoryInitializer;

public class ItemSpecRegistryProvider implements Provider<ItemSpecRegistry> {

    private final ItemSpecLoader itemSpecLoader;
    private final ItemsDirectoryInitializer itemsDirectoryInitializer;

    @Inject
    public ItemSpecRegistryProvider(ItemSpecLoader itemSpecLoader, ItemsDirectoryInitializer itemsDirectoryInitializer) {
        this.itemSpecLoader = itemSpecLoader;
        this.itemsDirectoryInitializer = itemsDirectoryInitializer;
    }

    @Override
    public ItemSpecRegistry get() {
        itemsDirectoryInitializer.initializeItemsDirectory();

        ItemSpecRegistry registry = new ItemSpecRegistry();

        itemSpecLoader.loadGunSpecs().forEach(spec -> registry.addGunSpec(spec.name, spec));
        itemSpecLoader.loadEquipmentSpecs().forEach(spec -> registry.addEquipmentSpec(spec.name, spec));
        itemSpecLoader.loadMeleeWeaponSpecs().forEach(spec -> registry.addMeleeWeaponSpec(spec.name, spec));

        return registry;
    }
}
