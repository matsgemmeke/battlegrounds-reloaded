package nl.matsgemmeke.battlegrounds.configuration.reload;

import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ConfigReloaderProviderTest {

    @Mock
    private ReloadService reloadService;
    @InjectMocks
    private ConfigReloaderProvider provider;

    @Test
    @DisplayName("get returns new ConfigReload instance while also registering it as a reloadable component")
    void get() {
        ConfigReloader configReloader = provider.get();

        ArgumentCaptor<ReloadableEntry> reloadableEntryCaptor = ArgumentCaptor.forClass(ReloadableEntry.class);
        verify(reloadService).register(reloadableEntryCaptor.capture());

        assertThat(reloadableEntryCaptor.getValue()).satisfies(entry -> {
            assertThat(entry.name()).isEqualTo("config");
            assertThat(entry.priority()).isEqualTo(1);
            assertThat(entry.reloader()).isEqualTo(configReloader);
        });
    }
}
