package nl.matsgemmeke.battlegrounds.sound.reload;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class SoundReloader implements Reloader {

    private final ConfigurationFile soundsConfigurationFile;

    @Inject
    public SoundReloader(@Named("sounds") ConfigurationFile soundsConfigurationFile) {
        this.soundsConfigurationFile = soundsConfigurationFile;
    }

    @Override
    public void reload() {
        soundsConfigurationFile.load();
    }
}
