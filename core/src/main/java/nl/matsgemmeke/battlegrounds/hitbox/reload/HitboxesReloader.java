package nl.matsgemmeke.battlegrounds.hitbox.reload;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.reload.Reloader;

public class HitboxesReloader implements Reloader {

    private final HitboxResolverRegistry hitboxResolverRegistry;

    @Inject
    public HitboxesReloader(HitboxResolverRegistry hitboxResolverRegistry) {
        this.hitboxResolverRegistry = hitboxResolverRegistry;
    }

    @Override
    public void reload() {
        hitboxResolverRegistry.clear();
    }
}
