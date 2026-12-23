package nl.matsgemmeke.battlegrounds.i18n.configuration;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LanguageConfigurationProviderTest {

    @Mock
    private LanguageFileLoader languageFileLoader;
    @InjectMocks
    private LanguageConfigurationProvider provider;

    @Test
    @DisplayName("get creates new configuration instance with corresponding configuration file")
    void get() {
        LanguageConfiguration configuration = provider.get();

        assertThat(configuration).isNotNull();

        verify(languageFileLoader).load();
    }
}
