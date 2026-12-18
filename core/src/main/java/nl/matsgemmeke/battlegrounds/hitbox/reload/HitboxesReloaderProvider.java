package nl.matsgemmeke.battlegrounds.hitbox.reload;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.reload.ReloadEntry;
import nl.matsgemmeke.battlegrounds.reload.ReloadService;

public class HitboxesReloaderProvider implements Provider<HitboxesReloader> {

    private final HitboxResolverRegistry hitboxResolverRegistry;
    private final ReloadService reloadService;

    @Inject
    public HitboxesReloaderProvider(HitboxResolverRegistry hitboxResolverRegistry, ReloadService reloadService) {
        this.hitboxResolverRegistry = hitboxResolverRegistry;
        this.reloadService = reloadService;
    }

    @Override
    public HitboxesReloader get() {
        HitboxesReloader hitboxesReloader = new HitboxesReloader(hitboxResolverRegistry);
        ReloadEntry reloadEntry = new ReloadEntry("hitboxes", 2, hitboxesReloader);

        reloadService.register(reloadEntry);

        return hitboxesReloader;
    }
}
