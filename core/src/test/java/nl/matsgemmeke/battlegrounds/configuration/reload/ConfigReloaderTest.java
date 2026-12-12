package nl.matsgemmeke.battlegrounds.configuration.reload;

import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ConfigReloaderTest {

    @Mock
    private ConfigurationFile configurationFile;
    @InjectMocks
    private ConfigReloader configReloader;

    @Test
    @DisplayName("reload reloads battlegrounds configuration file")
    void reload() {
        configReloader.reload();

        verify(configurationFile).load();
    }
}
