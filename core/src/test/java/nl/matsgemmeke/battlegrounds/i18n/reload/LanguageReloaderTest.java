package nl.matsgemmeke.battlegrounds.i18n.reload;

import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LanguageReloaderTest {

    @Mock
    private LanguageConfiguration languageConfiguration;
    @InjectMocks
    private LanguageReloader languageReloader;

    @Test
    @DisplayName("reload reloads the language configuration")
    void reload() {
        languageReloader.reload();

        verify(languageConfiguration).load();
    }
}
