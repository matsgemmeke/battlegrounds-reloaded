package nl.matsgemmeke.battlegrounds.hitbox;

import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxConfiguration;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinitionResult;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxComponentDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.mapper.HitboxMapper;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.DefaultEntityHitboxResolver;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.PlayerHitboxResolver;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HitboxResolverRegistryProviderTest {

    private static final String TYPE = "TORSO";
    private static final Double[] SIZE = { 0.7, 0.4, 0.2 };
    private static final Double[] OFFSET = { 0.0, 0.7, 0.0 };

    @Mock
    private HitboxConfiguration hitboxConfiguration;
    @Spy
    private HitboxMapper hitboxMapper;
    @Mock
    private Logger logger;
    @InjectMocks
    private HitboxResolverRegistryProvider provider;

    @Test
    @DisplayName("get returns HitboxResolverRegistry with fallback hitbox providers when hitbox definitions are not found")
    void get_hitboxDefinitionsNotFound() {
        Player player = mock(Player.class);

        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.notFound());

        HitboxResolverRegistry hitboxResolverRegistry = provider.get();

        assertThat(hitboxResolverRegistry.getHitboxResolver(player)).isInstanceOf(DefaultEntityHitboxResolver.class);

        verify(logger).severe("Missing hitbox for player.standing; falling back to default");
    }

    @Test
    @DisplayName("get returns HitboxResolverRegistry with fallback hitbox providers when hitbox definitions are invalid")
    void get_hitboxDefinitionsInvalid() {
        Player player = mock(Player.class);

        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.invalid("error"));

        HitboxResolverRegistry hitboxResolverRegistry = provider.get();

        assertThat(hitboxResolverRegistry.getHitboxResolver(player)).isInstanceOf(DefaultEntityHitboxResolver.class);

        verify(logger).severe("Invalid hitbox for player.standing: error");
    }

    @Test
    @DisplayName("get returns HitboxResolverRegistry with preset hitbox providers")
    void get_returnsPresetHitboxResolverRegistry() {
        HitboxDefinition hitboxDefinition = createHitboxDefinition();

        Player player = mock(Player.class);
        when(player.getType()).thenReturn(EntityType.PLAYER);

        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.notFound());
        when(hitboxConfiguration.getHitboxDefinition("player", "standing")).thenReturn(HitboxDefinitionResult.success(hitboxDefinition));

        HitboxResolverRegistry hitboxResolverRegistry = provider.get();

        assertThat(hitboxResolverRegistry.getHitboxResolver(player)).isInstanceOf(PlayerHitboxResolver.class);
    }

    private static HitboxDefinition createHitboxDefinition() {
        HitboxComponentDefinition hitboxComponentDefinition = new HitboxComponentDefinition(TYPE, SIZE, OFFSET);

        return new HitboxDefinition(List.of(hitboxComponentDefinition));
    }
}
