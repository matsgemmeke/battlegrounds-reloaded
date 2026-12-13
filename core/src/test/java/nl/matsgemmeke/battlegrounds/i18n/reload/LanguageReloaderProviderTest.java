package nl.matsgemmeke.battlegrounds.i18n.reload;

import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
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
class LanguageReloaderProviderTest {

    @Mock
    private ReloadService reloadService;
    @InjectMocks
    private LanguageReloaderProvider provider;

    @Test
    @DisplayName("get returns new LanguageReloader instance while also registering it as a reload entry")
    void get() {
        LanguageReloader languageReloader = provider.get();

        ArgumentCaptor<ReloadEntry> reloadEntryCaptor = ArgumentCaptor.forClass(ReloadEntry.class);
        verify(reloadService).register(reloadEntryCaptor.capture());

        assertThat(reloadEntryCaptor.getValue()).satisfies(entry -> {
            assertThat(entry.name()).isEqualTo("languages");
            assertThat(entry.priority()).isEqualTo(2);
            assertThat(entry.reloader()).isEqualTo(languageReloader);
        });
    }
}
