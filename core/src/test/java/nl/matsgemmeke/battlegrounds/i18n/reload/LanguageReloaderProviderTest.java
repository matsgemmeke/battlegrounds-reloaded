package nl.matsgemmeke.battlegrounds.i18n.reload;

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
class LanguageReloaderProviderTest {

    @Mock
    private ReloadService reloadService;
    @InjectMocks
    private LanguageReloaderProvider provider;

    @Test
    @DisplayName("get returns new LanguageReload instance while also registering it as a reload task")
    void get() {
        LanguageReloader languageReloader = provider.get();

        ArgumentCaptor<ReloadableEntry> reloadableEntryCaptor = ArgumentCaptor.forClass(ReloadableEntry.class);
        verify(reloadService).register(reloadableEntryCaptor.capture());

        assertThat(reloadableEntryCaptor.getValue()).satisfies(entry -> {
            assertThat(entry.name()).isEqualTo("languages");
            assertThat(entry.priority()).isEqualTo(2);
            assertThat(entry.reloader()).isEqualTo(languageReloader);
        });
    }
}
