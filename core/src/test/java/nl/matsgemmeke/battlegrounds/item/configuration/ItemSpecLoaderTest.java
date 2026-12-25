package nl.matsgemmeke.battlegrounds.item.configuration;

import nl.matsgemmeke.battlegrounds.configuration.spec.SpecDeserializer;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.EquipmentSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.GunSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.MeleeWeaponSpec;
import nl.matsgemmeke.battlegrounds.validation.ObjectValidator;
import nl.matsgemmeke.battlegrounds.validation.TestValidatorFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ItemSpecLoaderTest {

    @Mock
    private Logger logger;
    @Spy
    private ObjectValidator objectValidator = TestValidatorFactory.createObjectValidator();
    @Spy
    private SpecDeserializer specDeserializer = new SpecDeserializer();

    @Test
    @DisplayName("loadGunSpecs returns empty set when items directory is empty")
    void loadGunSpecs_emptyItemsDirectory() {
        File itemsDirectory = new File("src/test/resources/item-directories/items-empty");
        itemsDirectory.mkdirs();

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<GunSpec> gunSpecs = itemSpecLoader.loadGunSpecs();

        assertThat(gunSpecs).isEmpty();
    }

    @Test
    @DisplayName("loadGunSpecs returns empty set when items directory has invalid files")
    void loadGunSpecs_invalidFiles() {
        File itemsDirectory = new File("src/test/resources/item-directories/items-invalid-files");

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<GunSpec> gunSpecs = itemSpecLoader.loadGunSpecs();

        assertThat(gunSpecs).isEmpty();
    }

    @Test
    @DisplayName("loadGunSpecs returns set with GunSpec instances loaded from items directory")
    void loadGunSpecs_validationError() {
        File itemsDirectory = new File("src/test/resources/item-directories/items-validation-errors");

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<GunSpec> gunSpecs = itemSpecLoader.loadGunSpecs();

        assertThat(gunSpecs).isEmpty();

        verify(logger).log(Level.SEVERE, """
                An error occurred while loading item file 'olympia.yml': Validation failed for object GunSpec (1 constraint violation)
                 - name: value is required""");
        verify(logger).log(Level.SEVERE, """
                An error occurred while loading item file 'mp5.yml': Validation failed for object GunSpec (1 constraint violation)
                 - name: value is required""");
    }

    @Test
    @DisplayName("loadGunSpecs returns set with GunSpec instances loaded from items directory")
    void loadGunSpecs_successful() {
        File itemsDirectory = new File("src/main/resources/items");

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<GunSpec> gunSpecs = itemSpecLoader.loadGunSpecs();

        assertThat(gunSpecs).hasSize(10);
    }

    @Test
    @DisplayName("loadEquipmentSpecs returns set with EquipmentSpec instances loaded from items directory")
    void loadEquipmentSpecs_successful() {
        File itemsDirectory = new File("src/main/resources/items");

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<EquipmentSpec> equipmentSpecs = itemSpecLoader.loadEquipmentSpecs();

        assertThat(equipmentSpecs).hasSize(10);
    }

    @Test
    @DisplayName("loadMeleeWeaponSpecs returns set with MeleeWeaponSpec instances loaded from items directory")
    void loadMeleeWeaponSpecs_successful() {
        File itemsDirectory = new File("src/main/resources/items");

        ItemSpecLoader itemSpecLoader = new ItemSpecLoader(itemsDirectory, logger, objectValidator, specDeserializer);
        Set<MeleeWeaponSpec> meleeWeaponSpecs = itemSpecLoader.loadMeleeWeaponSpecs();

        assertThat(meleeWeaponSpecs).hasSize(3);
    }
}
