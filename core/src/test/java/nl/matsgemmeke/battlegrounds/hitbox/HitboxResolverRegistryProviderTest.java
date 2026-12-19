package nl.matsgemmeke.battlegrounds.hitbox;

import nl.matsgemmeke.battlegrounds.hitbox.factory.HitboxResolverFactory;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HitboxResolverRegistryProviderTest {

    @Mock
    private HitboxResolverFactory hitboxResolverFactory;
    @InjectMocks
    private HitboxResolverRegistryProvider provider;

    @Test
    @DisplayName("get returns HitboxResolverRegistry with preset hitbox providers from HitboxResolverFactory")
    void get() {
        HitboxResolver<Entity> hitboxResolver = mock();

        Player player = mock(Player.class);
        when(player.getType()).thenReturn(EntityType.PLAYER);

        when(hitboxResolverFactory.createEntityHitboxResolvers()).thenReturn(Map.of(EntityType.PLAYER, hitboxResolver));

        HitboxResolverRegistry hitboxResolverRegistry = provider.get();

        assertThat(hitboxResolverRegistry.getHitboxResolver(player)).isSameAs(hitboxResolver);
    }
}
