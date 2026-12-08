package nl.matsgemmeke.battlegrounds.i18n.configuration;

import com.google.inject.Inject;
import com.google.inject.Provider;

public class LanguageConfigurationProvider implements Provider<LanguageConfiguration> {

    private final LanguageFileLoader languageFileLoader;

    @Inject
    public LanguageConfigurationProvider(LanguageFileLoader languageFileLoader) {
        this.languageFileLoader = languageFileLoader;
    }

    @Override
    public LanguageConfiguration get() {
        LanguageConfiguration languageConfiguration = new LanguageConfiguration(languageFileLoader);
        languageConfiguration.load();
        return languageConfiguration;
    }
}
