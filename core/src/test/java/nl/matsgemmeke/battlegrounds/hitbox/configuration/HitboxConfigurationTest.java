package nl.matsgemmeke.battlegrounds.hitbox.configuration;

import nl.matsgemmeke.battlegrounds.validation.ObjectValidator;
import nl.matsgemmeke.battlegrounds.validation.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.*;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;

@ExtendWith(MockitoExtension.class)
class HitboxConfigurationTest {

    private File hitboxesFile;

    @TempDir
    private File tempDir;
    @Mock
    private ObjectValidator objectValidator;

    @BeforeEach
    void setUp() {
        hitboxesFile = new File(tempDir, "hitboxes.yml");
        hitboxesFile.delete();
    }

    @Test
    @DisplayName("getHitboxDefinition returns HitboxDefinitionResult not found when given section is missing")
    void getHitboxDefinition_sectionNotExists() throws FileNotFoundException {
        File resourceFile = new File("src/test/resources/hitbox-configuration/empty-hitboxes-file/hitboxes.yml");
        InputStream resource = new FileInputStream(resourceFile);

        HitboxConfiguration hitboxConfiguration = new HitboxConfiguration(objectValidator, hitboxesFile, resource);
        hitboxConfiguration.load();
        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("player", "standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).isEmpty();
        assertThat(hitboxDefinitionResult.getErrorMessage()).isEmpty();
    }

    @Test
    @DisplayName("getHitboxDefinition returns HitboxDefinitionResult invalid when hitbox definition is invalid")
    void getHitboxDefinition_invalidHitboxDefinition() throws FileNotFoundException {
        File resourceFile = new File("src/main/resources/hitboxes.yml");
        InputStream resource = new FileInputStream(resourceFile);

        doThrow(new ValidationException("error", List.of())).when(objectValidator).validate(any(HitboxDefinition.class));

        HitboxConfiguration hitboxConfiguration = new HitboxConfiguration(objectValidator, hitboxesFile, resource);
        hitboxConfiguration.load();
        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("player", "standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).isEmpty();
        assertThat(hitboxDefinitionResult.getErrorMessage()).hasValue("error");
    }

    @Test
    @DisplayName("getHitboxDefinition returns optional with HitboxDefinition containing values from file")
    void getHitboxDefinition_hitboxDefinitionFromFile() throws FileNotFoundException {
        File resourceFile = new File("src/main/resources/hitboxes.yml");
        InputStream resource = new FileInputStream(resourceFile);

        HitboxConfiguration hitboxConfiguration = new HitboxConfiguration(objectValidator, hitboxesFile, resource);
        hitboxConfiguration.load();
        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("player", "standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).hasValueSatisfying(hitboxDefinition -> {
            assertThat(hitboxDefinition.components()).satisfiesExactly(component -> {
                assertThat(component.type()).isEqualTo("HEAD");
                assertThat(component.size()).containsExactly(0.5, 0.5, 0.5);
                assertThat(component.offset()).containsExactly(0.0, 1.4, 0.0);
            }, component -> {
                assertThat(component.type()).isEqualTo("TORSO");
                assertThat(component.size()).containsExactly(0.5, 0.7, 0.3);
                assertThat(component.offset()).containsExactly(0.0, 0.7, 0.0);
            }, component -> {
                assertThat(component.type()).isEqualTo("LIMBS");
                assertThat(component.size()).containsExactly(0.2, 0.7, 0.3);
                assertThat(component.offset()).containsExactly(0.35, 0.7, 0.0);
            }, component -> {
                assertThat(component.type()).isEqualTo("LIMBS");
                assertThat(component.size()).containsExactly(0.2, 0.7, 0.3);
                assertThat(component.offset()).containsExactly(-0.35, 0.7, 0.0);
            }, component -> {
                assertThat(component.type()).isEqualTo("LIMBS");
                assertThat(component.size()).containsExactly(0.5, 0.7, 0.3);
                assertThat(component.offset()).containsExactly(0.0, 0.0, 0.0);
            });
        });
        assertThat(hitboxDefinitionResult.getErrorMessage()).isEmpty();
    }
}
