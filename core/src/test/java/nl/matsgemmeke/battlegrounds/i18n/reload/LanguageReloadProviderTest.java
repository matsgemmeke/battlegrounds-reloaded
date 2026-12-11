package nl.matsgemmeke.battlegrounds.i18n.reload;

import nl.matsgemmeke.battlegrounds.reload.ReloadManager;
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
class LanguageReloadProviderTest {

    @Mock
    private ReloadManager reloadManager;
    @InjectMocks
    private LanguageReloadProvider provider;

    @Test
    @DisplayName("get returns new LanguageReload instance while also registering it as a reloadable component")
    void get() {
        LanguageReload languageReload = provider.get();

        ArgumentCaptor<ReloadableEntry> reloadableEntryCaptor = ArgumentCaptor.forClass(ReloadableEntry.class);
        verify(reloadManager).register(reloadableEntryCaptor.capture());

        assertThat(reloadableEntryCaptor.getValue()).satisfies(entry -> {
            assertThat(entry.name()).isEqualTo("languages");
            assertThat(entry.priority()).isEqualTo(2);
            assertThat(entry.component()).isEqualTo(languageReload);
        });
    }
}
