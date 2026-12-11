package nl.matsgemmeke.battlegrounds.i18n.reload;

import nl.matsgemmeke.battlegrounds.reload.ReloadManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

        verify(reloadManager).register(languageReload);
    }
}
