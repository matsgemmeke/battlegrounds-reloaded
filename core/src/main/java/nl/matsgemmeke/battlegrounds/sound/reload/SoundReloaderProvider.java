package nl.matsgemmeke.battlegrounds.sound.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class SoundReloaderProvider implements Provider<SoundReloader> {

    private final ConfigurationFile soundsConfigurationFile;
    private final ReloadService reloadService;

    @Inject
    public SoundReloaderProvider(@Named("sounds") ConfigurationFile soundsConfigurationFile, ReloadService reloadService) {
        this.soundsConfigurationFile = soundsConfigurationFile;
        this.reloadService = reloadService;
    }

    @Override
    public SoundReloader get() {
        SoundReloader soundReloader = new SoundReloader(soundsConfigurationFile);
        ReloadEntry reloadEntry = new ReloadEntry("sounds", 2, soundReloader);

        reloadService.register(reloadEntry);

        return soundReloader;
    }
}
