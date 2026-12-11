package nl.matsgemmeke.battlegrounds.configuration;

import com.google.inject.Inject;
import com.google.inject.name.Named;

public class BattlegroundsConfiguration {

    private final ConfigurationFile configurationFile;

    @Inject
    public BattlegroundsConfiguration(@Named("config") ConfigurationFile configurationFile) {
        this.configurationFile = configurationFile;
    }

    public long getCameraMovementRecoilDurationMillis() {
        return configurationFile.getRootSection().getLong("item-camera-movement-recoil-duration-millis").orElse(20L);
    }

    public String getLanguage() {
        return configurationFile.getRootSection().getString("language").orElse("en");
    }

    public long getSaveDamageEventsJobPeriodMillis() {
        return configurationFile.getRootSection().getLong("job-save-damage-events-period-millis").orElse(60000L);
    }

    public boolean isEnabledRegisterPlayersAsPassive() {
        return configurationFile.getRootSection().getBoolean("freeplay-mode-register-players-as-passive").orElse(false);
    }
}
