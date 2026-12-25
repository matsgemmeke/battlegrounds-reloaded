package nl.matsgemmeke.battlegrounds.item.registry;

import nl.matsgemmeke.battlegrounds.item.configuration.ItemSpecLoader;
import nl.matsgemmeke.battlegrounds.item.configuration.ItemsDirectoryInitializer;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.EquipmentSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.GunSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.MeleeWeaponSpec;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ItemSpecRegistryProviderTest {

    private static final String GUN_NAME = "MP5";
    private static final String EQUIPMENT_NAME = "Frag Grenade";
    private static final String MELEE_WEAPON_NAME = "Combat Knife";

    @Mock
    private ItemSpecLoader itemSpecLoader;
    @Mock
    private ItemsDirectoryInitializer itemsDirectoryInitializer;
    @InjectMocks
    private ItemSpecRegistryProvider provider;

    @Test
    @DisplayName("get returns ItemSpecRegistry instance with added item specs from ItemSpecLoader")
    void get() {
        GunSpec gunSpec = new GunSpec();
        gunSpec.name = GUN_NAME;

        EquipmentSpec equipmentSpec = new EquipmentSpec();
        equipmentSpec.name = EQUIPMENT_NAME;

        MeleeWeaponSpec meleeWeaponSpec = new MeleeWeaponSpec();
        meleeWeaponSpec.name = MELEE_WEAPON_NAME;

        when(itemSpecLoader.loadGunSpecs()).thenReturn(Set.of(gunSpec));
        when(itemSpecLoader.loadEquipmentSpecs()).thenReturn(Set.of(equipmentSpec));
        when(itemSpecLoader.loadMeleeWeaponSpecs()).thenReturn(Set.of(meleeWeaponSpec));

        ItemSpecRegistry itemSpecRegistry = provider.get();

        assertThat(itemSpecRegistry.getGunSpec(GUN_NAME)).isNotNull();
        assertThat(itemSpecRegistry.getEquipmentSpec(EQUIPMENT_NAME)).isNotNull();
        assertThat(itemSpecRegistry.getMeleeWeaponSpec(MELEE_WEAPON_NAME)).isNotNull();

        verify(itemsDirectoryInitializer).initializeItemsDirectory();
    }
}
