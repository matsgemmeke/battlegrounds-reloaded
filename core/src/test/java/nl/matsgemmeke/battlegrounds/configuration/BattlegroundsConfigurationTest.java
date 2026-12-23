package nl.matsgemmeke.battlegrounds.configuration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Answers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BattlegroundsConfigurationTest {

    @Mock(answer = Answers.RETURNS_DEEP_STUBS)
    private ConfigurationFile configurationFile;
    @InjectMocks
    private BattlegroundsConfiguration battlegroundsConfiguration;

    @ParameterizedTest
    @CsvSource(value = { "50,50", "null,20" }, nullValues = "null")
    @DisplayName("getCameraMovementRecoilDurationMillis returns corresponding value from configuration file")
    void getCameraMovementRecoilDurationMillis(Long value, Long expectedResult) {
        when(configurationFile.getRootSection().getLong("item-camera-movement-recoil-duration-millis")).thenReturn(Optional.ofNullable(value));

        long cameraMovementRecoilDurationMillis = battlegroundsConfiguration.getCameraMovementRecoilDurationMillis();

        assertThat(cameraMovementRecoilDurationMillis).isEqualTo(expectedResult);
    }

    @ParameterizedTest
    @CsvSource(value = { "fr,fr", "null,en" }, nullValues = "null")
    @DisplayName("getLanguage returns corresponding value from configuration file")
    void getLanguage(String value, String expectedResult) {
        when(configurationFile.getRootSection().getString("language")).thenReturn(Optional.ofNullable(value));

        String language = battlegroundsConfiguration.getLanguage();

        assertThat(language).isEqualTo(expectedResult);
    }

    @ParameterizedTest
    @CsvSource(value = { "10000,10000", "null,60000" }, nullValues = "null")
    @DisplayName("getSaveDamageEventsJobPeriodMillis returns corresponding value from configuration file")
    void getSaveDamageEventsJobPeriodMillis(Long value, Long expectedResult) {
        when(configurationFile.getRootSection().getLong("job-save-damage-events-period-millis")).thenReturn(Optional.ofNullable(value));

        long saveDamageEventsJobPeriodMillis = battlegroundsConfiguration.getSaveDamageEventsJobPeriodMillis();

        assertThat(saveDamageEventsJobPeriodMillis).isEqualTo(expectedResult);
    }

    @ParameterizedTest
    @CsvSource(value = { "true,true", "null,false" }, nullValues = "null")
    @DisplayName("isEnabledRegisterPlayersAsPassive returns corresponding value from configuration file")
    void isEnabledRegisterPlayersAsPassive(Boolean value, Boolean expectedResult) {
        when(configurationFile.getRootSection().getBoolean("freeplay-mode-register-players-as-passive")).thenReturn(Optional.ofNullable(value));

        boolean enabledRegisterPlayersAsPassive = battlegroundsConfiguration.isEnabledRegisterPlayersAsPassive();

        assertThat(enabledRegisterPlayersAsPassive).isEqualTo(expectedResult);
    }
}
