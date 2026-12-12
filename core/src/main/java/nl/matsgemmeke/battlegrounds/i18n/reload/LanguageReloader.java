package nl.matsgemmeke.battlegrounds.i18n.reload;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class LanguageReloader implements Reloader {

    private final LanguageConfiguration languageConfiguration;

    @Inject
    public LanguageReloader(LanguageConfiguration languageConfiguration) {
        this.languageConfiguration = languageConfiguration;
    }

    @Override
    public void reload() {
        languageConfiguration.load();
    }
}
