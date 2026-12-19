package nl.matsgemmeke.battlegrounds.hitbox.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.factory.HitboxResolverFactory;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class HitboxesReloaderProvider implements Provider<HitboxesReloader> {

    private final ConfigurationFile hitboxesConfigurationFile;
    private final HitboxResolverFactory hitboxResolverFactory;
    private final HitboxResolverRegistry hitboxResolverRegistry;
    private final ReloadService reloadService;

    @Inject
    public HitboxesReloaderProvider(
            @Named("hitboxes") ConfigurationFile hitboxesConfigurationFile,
            HitboxResolverFactory hitboxResolverFactory,
            HitboxResolverRegistry hitboxResolverRegistry,
            ReloadService reloadService
    ) {
        this.hitboxesConfigurationFile = hitboxesConfigurationFile;
        this.hitboxResolverFactory = hitboxResolverFactory;
        this.hitboxResolverRegistry = hitboxResolverRegistry;
        this.reloadService = reloadService;
    }

    @Override
    public HitboxesReloader get() {
        HitboxesReloader hitboxesReloader = new HitboxesReloader(hitboxesConfigurationFile, hitboxResolverFactory, hitboxResolverRegistry);
        ReloadEntry reloadEntry = new ReloadEntry("hitboxes", 2, hitboxesReloader);

        reloadService.register(reloadEntry);

        return hitboxesReloader;
    }
}
