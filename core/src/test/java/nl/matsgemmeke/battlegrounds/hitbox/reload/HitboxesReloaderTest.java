package nl.matsgemmeke.battlegrounds.hitbox.reload;

import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.factory.HitboxResolverFactory;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HitboxesReloaderTest {

    @Mock
    private ConfigurationFile hitboxesConfigurationFile;
    @Mock
    private HitboxResolverFactory hitboxResolverFactory;
    @Mock
    private HitboxResolverRegistry hitboxResolverRegistry;
    @InjectMocks
    private HitboxesReloader hitboxesReloader;

    @Test
    @DisplayName("reload loads hitboxes configuration file and resets hitbox resolver registry")
    void reload() {
        HitboxResolver<Player> hitboxResolver = mock();

        when(hitboxResolverFactory.createEntityHitboxResolvers()).thenReturn(Map.of(EntityType.PLAYER, hitboxResolver));

        hitboxesReloader.reload();

        verify(hitboxesConfigurationFile).load();
        verify(hitboxResolverRegistry).clear();
        verify(hitboxResolverRegistry).addEntityHitboxResolver(EntityType.PLAYER, hitboxResolver);
    }
}
