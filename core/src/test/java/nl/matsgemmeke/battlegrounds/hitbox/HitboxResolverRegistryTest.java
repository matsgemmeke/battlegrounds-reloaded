package nl.matsgemmeke.battlegrounds.hitbox;

import nl.matsgemmeke.battlegrounds.hitbox.resolver.DefaultEntityHitboxResolver;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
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
    @DisplayName("clear clears registered hitbox resolves")
    void clear() {
        Entity entity = mock(Entity.class);
        when(entity.getType()).thenReturn(EntityType.PLAYER);

        HitboxResolver<Player> hitboxResolver = mock();

        hitboxResolverRegistry.addEntityHitboxResolver(EntityType.PLAYER, hitboxResolver);
        hitboxResolverRegistry.clear();
        HitboxResolver<Entity> result = hitboxResolverRegistry.getHitboxResolver(entity);

        assertThat(result).isNotSameAs(hitboxResolver);
        assertThat(result).isInstanceOf(DefaultEntityHitboxResolver.class);
    }

    @Test
    @DisplayName("getHitboxResolver returns DefaultEntityHitboxResolver when given entity type has no linked hitbox provider")
    void getHitboxResolver_unknownEntityType() {
        Entity entity = mock(Entity.class);
        when(entity.getType()).thenReturn(EntityType.UNKNOWN);

        HitboxResolver<Entity> hitboxResolver = hitboxResolverRegistry.getHitboxResolver(entity);

        assertThat(hitboxResolver).isInstanceOf(DefaultEntityHitboxResolver.class);
    }

    @Test
    @DisplayName("getHitboxResolver returns HitboxProvider corresponding with given entity")
    void getHitboxResolver_player() {
        Entity entity = mock(Entity.class);
        when(entity.getType()).thenReturn(EntityType.PLAYER);

        HitboxResolver<Player> hitboxResolver = mock();

        hitboxResolverRegistry.addEntityHitboxResolver(EntityType.PLAYER, hitboxResolver);
        HitboxResolver<Entity> result = hitboxResolverRegistry.getHitboxResolver(entity);

        assertThat(result).isSameAs(hitboxResolver);
    }
}
