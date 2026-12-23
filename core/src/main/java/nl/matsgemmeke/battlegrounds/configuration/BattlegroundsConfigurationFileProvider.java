package nl.matsgemmeke.battlegrounds.configuration;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.yaml.YamlConfigurationFile;

import java.io.File;

public class BattlegroundsConfigurationFileProvider implements Provider<ConfigurationFile> {

    private static final String FILE_NAME = "config.yml";

    private final File dataFolder;

    @Inject
    public BattlegroundsConfigurationFileProvider(@Named("dataFolder") File dataFolder) {
        this.dataFolder = dataFolder;
    }

    @Override
    public ConfigurationFile get() {
        File locationsFile = new File(dataFolder.getAbsoluteFile(), FILE_NAME);

        return new YamlConfigurationFile(locationsFile);
    }
}
