package nl.matsgemmeke.battlegrounds.i18n.configuration;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.configuration.Section;

import java.util.Optional;

public class LanguageConfiguration {

    private final LanguageFileLoader languageFileLoader;
    private LanguageFiles languageFiles;

    @Inject
    public LanguageConfiguration(LanguageFileLoader languageFileLoader) {
        this.languageFileLoader = languageFileLoader;
    }

    public Optional<String> getTextValue(String path) {
        ConfigurationFile mainConfigurationFile = languageFiles.mainConfigurationFile();
        ConfigurationFile fallbackConfigurationFile = languageFiles.fallbackConfigurationFile();

        String value = this.lookup(path, mainConfigurationFile).orElse(null);

        if (value == null) {
            return this.lookup(path, fallbackConfigurationFile);
        }

        if (value.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(value);
    }

    private Optional<String> lookup(String path, ConfigurationFile configurationFile) {
        Section rootSection = configurationFile.getRootSection();

        if (!rootSection.exists(path)) {
            return Optional.empty();
        }

        if (rootSection.isList(path)) {
            return Optional.of(String.join("\n", rootSection.getStringList(path)));
        }

        return Optional.of(rootSection.getString(path).orElse(""));
    }

    public void load() {
        languageFiles = languageFileLoader.load();
    }
}
