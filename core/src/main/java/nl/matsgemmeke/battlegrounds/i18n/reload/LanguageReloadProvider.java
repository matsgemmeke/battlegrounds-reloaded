package nl.matsgemmeke.battlegrounds.i18n.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.i18n.configuration.LanguageConfiguration;
import nl.matsgemmeke.battlegrounds.reload.ReloadManager;

public class LanguageReloadProvider implements Provider<LanguageReload> {

    private final LanguageConfiguration languageConfiguration;
    private final ReloadManager reloadManager;

    @Inject
    public LanguageReloadProvider(LanguageConfiguration languageConfiguration, ReloadManager reloadManager) {
        this.languageConfiguration = languageConfiguration;
        this.reloadManager = reloadManager;
    }

    @Override
    public LanguageReload get() {
        LanguageReload languageReload = new LanguageReload(languageConfiguration);

        reloadManager.register(languageReload);

        return languageReload;
    }
}
