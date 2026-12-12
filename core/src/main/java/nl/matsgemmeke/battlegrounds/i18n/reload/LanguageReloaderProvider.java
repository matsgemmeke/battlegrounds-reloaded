package nl.matsgemmeke.battlegrounds.i18n.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;
import nl.matsgemmeke.battlegrounds.reload.ReloadableEntry;

public class LanguageReloaderProvider implements Provider<LanguageReloader> {

    private final LanguageConfiguration languageConfiguration;
    private final ReloadService reloadService;

    @Inject
    public LanguageReloaderProvider(LanguageConfiguration languageConfiguration, ReloadService reloadService) {
        this.languageConfiguration = languageConfiguration;
        this.reloadService = reloadService;
    }

    @Override
    public LanguageReloader get() {
        LanguageReloader languageReloader = new LanguageReloader(languageConfiguration);
        ReloadableEntry reloadableEntry = new ReloadableEntry("languages", 2, languageReloader);

        reloadService.register(reloadableEntry);

        return languageReloader;
    }
}
