package nl.matsgemmeke.battlegrounds.i18n.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;

public class LanguageReloadProvider implements Provider<LanguageReload> {

    private final LanguageConfiguration languageConfiguration;
    private final ReloadService reloadService;

    @Inject
    public LanguageReloadProvider(LanguageConfiguration languageConfiguration, ReloadService reloadService) {
        this.languageConfiguration = languageConfiguration;
        this.reloadService = reloadService;
    }

    @Override
    public LanguageReload get() {
        LanguageReload languageReload = new LanguageReload(languageConfiguration);
        ReloadableEntry reloadableEntry = new ReloadableEntry("languages", 2, languageReload);

        reloadService.register(reloadableEntry);

        return languageReload;
    }
}
