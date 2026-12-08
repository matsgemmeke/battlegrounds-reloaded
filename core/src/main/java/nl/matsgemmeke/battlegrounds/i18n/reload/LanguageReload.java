package nl.matsgemmeke.battlegrounds.i18n.reload;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import nl.matsgemmeke.battlegrounds.reload.Reloadable;

public class LanguageReload implements Reloadable {

    private final LanguageConfiguration languageConfiguration;

    @Inject
    public LanguageReload(LanguageConfiguration languageConfiguration) {
        this.languageConfiguration = languageConfiguration;
    }

    @Override
    public String name() {
        return "language";
    }

    @Override
    public void reload() {
        languageConfiguration.load();
    }
}
