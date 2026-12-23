package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Enderman;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class EndermanHitboxResolverTest {

    private static final RelativeHitbox STANDING_HITBOX = new RelativeHitbox(new HashSet<>());
    private static final RelativeHitbox CARRYING_HITBOX = new RelativeHitbox(new HashSet<>());

    private final EndermanHitboxResolver hitboxResolver = new EndermanHitboxResolver(STANDING_HITBOX, CARRYING_HITBOX);

    @Test
    @DisplayName("resolveHitbox returns carrying hitbox when given enderman is carrying something")
    void resolveHitbox_carrying() {
        BlockData blockData = mock(BlockData.class);

        Enderman enderman = mock(Enderman.class);
        when(enderman.getCarriedBlock()).thenReturn(blockData);

        Hitbox hitbox = hitboxResolver.resolveHitbox(enderman);

        assertThat(hitbox.getComponents()).isSameAs(CARRYING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns standing hitbox when enderman is not carrying something")
    void resolveHitbox_standing() {
        Enderman enderman = mock(Enderman.class);
        when(enderman.getCarriedBlock()).thenReturn(null);

        Hitbox hitbox = hitboxResolver.resolveHitbox(enderman);

        assertThat(hitbox.getComponents()).isSameAs(STANDING_HITBOX.components());
    }
}
