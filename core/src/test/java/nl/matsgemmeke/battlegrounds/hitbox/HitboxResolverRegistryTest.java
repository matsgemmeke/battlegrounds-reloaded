package nl.matsgemmeke.battlegrounds.hitbox;

import nl.matsgemmeke.battlegrounds.hitbox.provider.DefaultEntityHitboxProvider;
import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import org.bukkit.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HitboxResolverRegistryTest {

    private HitboxResolverRegistry hitboxResolverRegistry;

    @BeforeEach
    void setUp() {
        hitboxResolverRegistry = new HitboxResolverRegistry();
    }

    @Test
    @DisplayName("resolveHitboxProvider returns DefaultEntityHitboxProvider when given entity type has no linked hitbox provider")
    void resolveHitboxProvider_unknownEntityType() {
        Entity entity = mock(Entity.class);
        when(entity.getType()).thenReturn(EntityType.UNKNOWN);

        HitboxProvider<Entity> hitboxProvider = hitboxResolverRegistry.resolveHitboxProvider(entity);

        assertThat(hitboxProvider).isInstanceOf(DefaultEntityHitboxProvider.class);
    }

    @Test
    @DisplayName("resolveHitboxProvider returns HitboxProvider corresponding with given entity")
    void resolveHitboxProvider_player() {
        Entity entity = mock(Entity.class);
        when(entity.getType()).thenReturn(EntityType.PLAYER);

        HitboxProvider<Player> hitboxProvider = mock();

        hitboxResolverRegistry.addEntityHitboxProvider(EntityType.PLAYER, hitboxProvider);
        HitboxProvider<Entity> result = hitboxResolverRegistry.resolveHitboxProvider(entity);

        assertThat(result).isSameAs(hitboxProvider);
    }
}
