package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.entity.Entity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class SimpleEntityHitboxResolverTest {

    private static final RelativeHitbox STANDING_HITBOX = new RelativeHitbox(Collections.emptySet());

    private final SimpleEntityHitboxResolver hitboxResolver = new SimpleEntityHitboxResolver(STANDING_HITBOX);

    @Test
    @DisplayName("resolveHitbox returns hitbox for standing")
    void resolveHitbox() {
        Entity entity = mock(Entity.class);

        Hitbox hitbox = hitboxResolver.resolveHitbox(entity);

        assertThat(hitbox.getComponents()).isSameAs(STANDING_HITBOX.components());
    }
}
