package nl.matsgemmeke.battlegrounds.hitbox.factory;

import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxComponentDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxConfiguration;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinitionResult;
import nl.matsgemmeke.battlegrounds.hitbox.mapper.HitboxMapper;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.HitboxResolver;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HitboxResolverFactoryTest {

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
    private HitboxResolverFactory hitboxResolverFactory;

    @Test
    @DisplayName("createEntityHitboxResolvers returns map with fallback hitbox providers when hitbox definitions are not found")
    void createEntityHitboxResolvers_hitboxDefinitionsNotFound() {
        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.notFound());

        Map<EntityType, HitboxResolver<? extends Entity>> entityHitboxResolvers = hitboxResolverFactory.createEntityHitboxResolvers();

        assertThat(entityHitboxResolvers).hasSize(14);

        verify(logger).severe("Missing hitbox for player.standing; falling back to default");
    }

    @Test
    @DisplayName("createEntityHitboxResolvers returns map with fallback hitbox providers when hitbox definitions are invalid")
    void createEntityHitboxResolvers_hitboxDefinitionsInvalid() {
        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.invalid("error"));

        Map<EntityType, HitboxResolver<? extends Entity>> entityHitboxResolvers = hitboxResolverFactory.createEntityHitboxResolvers();

        assertThat(entityHitboxResolvers).hasSize(14);

        verify(logger).severe("Invalid hitbox for player.standing: error");
    }

    @Test
    @DisplayName("createEntityHitboxResolvers returns map with preset hitbox providers")
    void createEntityHitboxResolvers_presetHitboxResolvers() {
        HitboxDefinition hitboxDefinition = createHitboxDefinition();

        when(hitboxConfiguration.getHitboxDefinition(anyString(), anyString())).thenReturn(HitboxDefinitionResult.notFound());
        when(hitboxConfiguration.getHitboxDefinition("player", "standing")).thenReturn(HitboxDefinitionResult.success(hitboxDefinition));

        Map<EntityType, HitboxResolver<? extends Entity>> entityHitboxResolvers = hitboxResolverFactory.createEntityHitboxResolvers();

        assertThat(entityHitboxResolvers).hasSize(14);
    }

    private static HitboxDefinition createHitboxDefinition() {
        HitboxComponentDefinition hitboxComponentDefinition = new HitboxComponentDefinition(TYPE, SIZE, OFFSET);

        return new HitboxDefinition(List.of(hitboxComponentDefinition));
    }
}
