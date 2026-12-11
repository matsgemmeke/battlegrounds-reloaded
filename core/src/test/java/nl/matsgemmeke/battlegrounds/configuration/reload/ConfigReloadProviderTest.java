package nl.matsgemmeke.battlegrounds.configuration.reload;

import nl.matsgemmeke.battlegrounds.reload.ReloadManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ConfigReloadProviderTest {

    @Mock
    private ReloadManager reloadManager;
    @InjectMocks
    private ConfigReloadProvider provider;

    @Test
    @DisplayName("get returns new ConfigReload instance while also registering it as a reloadable component")
    void get() {
        ConfigReload configReload = provider.get();

        verify(reloadManager).register(configReload);
    }
}
