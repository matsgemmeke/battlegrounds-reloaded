package nl.matsgemmeke.battlegrounds.sound.reload;

import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SoundReloaderTest {

    @Mock
    private ConfigurationFile soundsConfigurationFile;
    @InjectMocks
    private SoundReloader soundReloader;

    @Test
    @DisplayName("reload reloads sounds configuration file")
    void reload() {
        soundReloader.reload();

        verify(soundsConfigurationFile).load();
    }
}
