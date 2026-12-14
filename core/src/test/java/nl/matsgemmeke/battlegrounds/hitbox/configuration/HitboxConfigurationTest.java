package nl.matsgemmeke.battlegrounds.hitbox.configuration;

import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.configuration.Section;
import nl.matsgemmeke.battlegrounds.validation.ObjectValidator;
import nl.matsgemmeke.battlegrounds.validation.ValidationException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.*;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HitboxConfigurationTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private ConfigurationFile hitboxesConfigurationFile;
    @Mock
    private ObjectValidator objectValidator;
    @InjectMocks
    private HitboxConfiguration hitboxConfiguration;

    @Test
    @DisplayName("getHitboxDefinition returns HitboxDefinitionResult not found when given section is missing")
    void getHitboxDefinition_sectionNotExists() {
        when(hitboxesConfigurationFile.getRootSection().getSection("player.standing")).thenReturn(Optional.empty());

        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("player", "standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).isEmpty();
        assertThat(hitboxDefinitionResult.getErrorMessage()).isEmpty();
    }

    @Test
    @DisplayName("getHitboxDefinition returns HitboxDefinitionResult invalid when hitbox definition is invalid")
    void getHitboxDefinition_invalidHitboxDefinition() {
        Section section = mock(Section.class);

        when(hitboxesConfigurationFile.getRootSection().getSection("player.standing")).thenReturn(Optional.of(section));
        doThrow(new ValidationException("error", List.of())).when(objectValidator).validate(any(HitboxDefinition.class));

        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("player", "standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).isEmpty();
        assertThat(hitboxDefinitionResult.getErrorMessage()).hasValue("error");
    }

    @Test
    @DisplayName("getHitboxDefinition returns optional with HitboxDefinition containing values from file")
    void getHitboxDefinition_hitboxDefinitionFromFile() {
        Section headSection = this.createSection("HEAD", List.of(0.3, 0.4, 0.3), List.of(0.0, 0.55, 0.3));
        Section torsoSection = this.createSection("TORSO", List.of(0.5, 0.4, 0.55), List.of(0.0, 0.3, 0.0));
        Section limbsSection = this.createSection("LIMBS", List.of(0.5, 0.3, 0.2), List.of(0.0, 0.0, 0.0));

        Section section = mock(Section.class);
        when(section.getSections()).thenReturn(List.of(headSection, torsoSection, limbsSection));

        when(hitboxesConfigurationFile.getRootSection().getSection("chicken.adult-standing")).thenReturn(Optional.of(section));

        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition("chicken", "adult-standing");

        assertThat(hitboxDefinitionResult.getHitboxDefinition()).hasValueSatisfying(hitboxDefinition -> {
            assertThat(hitboxDefinition.components()).satisfiesExactly(component -> {
                assertThat(component.type()).isEqualTo("HEAD");
                assertThat(component.size()).containsExactly(0.3, 0.4, 0.3);
                assertThat(component.offset()).containsExactly(0.0, 0.55, 0.3);
            }, component -> {
                assertThat(component.type()).isEqualTo("TORSO");
                assertThat(component.size()).containsExactly(0.5, 0.4, 0.55);
                assertThat(component.offset()).containsExactly(0.0, 0.3, 0.0);
            }, component -> {
                assertThat(component.type()).isEqualTo("LIMBS");
                assertThat(component.size()).containsExactly(0.5, 0.3, 0.2);
                assertThat(component.offset()).containsExactly(0.0, 0.0, 0.0);
            });
        });
        assertThat(hitboxDefinitionResult.getErrorMessage()).isEmpty();
    }

    private Section createSection(String type, List<Double> size, List<Double> offset) {
        Section section = mock(Section.class);
        when(section.getString("type")).thenReturn(Optional.of(type));
        when(section.getDoubleList("size")).thenReturn(size);
        when(section.getDoubleList("offset")).thenReturn(offset);
        return section;
    }
}
