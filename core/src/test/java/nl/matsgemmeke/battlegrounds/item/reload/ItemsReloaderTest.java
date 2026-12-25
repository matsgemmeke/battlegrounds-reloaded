package nl.matsgemmeke.battlegrounds.item.reload;

import nl.matsgemmeke.battlegrounds.item.configuration.ItemSpecLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemsDirectoryInitializer;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.EquipmentSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.GunSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.MeleeWeaponSpec;
import nl.matsgemmeke.battlegrounds.item.registry.ItemSpecRegistry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ItemsReloaderTest {

    private static final String GUN_NAME = "MP5";
    private static final String EQUIPMENT_NAME = "Frag Grenade";
    private static final String MELEE_WEAPON_NAME = "Combat Knife";

    @Mock
    private ItemSpecLoader itemSpecLoader;
    @Mock
    private ItemSpecRegistry itemSpecRegistry;
    @Mock
    private ItemsDirectoryInitializer itemsDirectoryInitializer;
    @InjectMocks
    private ItemsReloader itemsReloader;

    @Test
    @DisplayName("reload clears ItemSpecRegistry and adds reloaded item specs")
    void reload() {
        GunSpec gunSpec = new GunSpec();
        gunSpec.name = GUN_NAME;

        EquipmentSpec equipmentSpec = new EquipmentSpec();
        equipmentSpec.name = EQUIPMENT_NAME;

        MeleeWeaponSpec meleeWeaponSpec = new MeleeWeaponSpec();
        meleeWeaponSpec.name = MELEE_WEAPON_NAME;

        when(itemSpecLoader.loadGunSpecs()).thenReturn(Set.of(gunSpec));
        when(itemSpecLoader.loadEquipmentSpecs()).thenReturn(Set.of(equipmentSpec));
        when(itemSpecLoader.loadMeleeWeaponSpecs()).thenReturn(Set.of(meleeWeaponSpec));

        itemsReloader.reload();

        verify(itemsDirectoryInitializer).initializeItemsDirectory();
        verify(itemSpecRegistry).clear();
        verify(itemSpecRegistry).addGunSpec(GUN_NAME, gunSpec);
        verify(itemSpecRegistry).addEquipmentSpec(EQUIPMENT_NAME, equipmentSpec);
        verify(itemSpecRegistry).addMeleeWeaponSpec(MELEE_WEAPON_NAME, meleeWeaponSpec);
    }
}
