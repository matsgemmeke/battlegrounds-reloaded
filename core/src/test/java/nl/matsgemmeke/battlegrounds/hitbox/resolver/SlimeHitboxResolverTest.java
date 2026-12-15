package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponent;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponentType;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.entity.Slime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class SlimeHitboxResolverTest {

    private static final RelativeHitbox STANDING_HITBOX = new RelativeHitbox(Set.of(
            new HitboxComponent(HitboxComponentType.TORSO, 0.5, 0.5, 0.5, 0.0, 0.0, 0.0)
    ));

    private final SlimeHitboxResolver hitboxResolver = new SlimeHitboxResolver(STANDING_HITBOX);

    @Test
    @DisplayName("resolveHitbox returns standing hitbox when slime size equals 1")
    void resolveHitbox_sizeEqualsOne() {
        Slime slime = mock(Slime.class);
        when(slime.getSize()).thenReturn(1);

        Hitbox hitbox = hitboxResolver.resolveHitbox(slime);

        assertThat(hitbox.getComponents()).isSameAs(STANDING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns resized standing hitbox when slime size is larger than 1")
    void resolveHitbox_sizeLargerThanOne() {
        Slime slime = mock(Slime.class);
        when(slime.getSize()).thenReturn(3);

        Hitbox hitbox = hitboxResolver.resolveHitbox(slime);

        assertThat(hitbox.getComponents()).satisfiesExactly(component -> {
            assertThat(component.type()).isEqualTo(HitboxComponentType.TORSO);
            assertThat(component.height()).isEqualTo(1.5);
            assertThat(component.width()).isEqualTo(1.5);
            assertThat(component.depth()).isEqualTo(1.5);
            assertThat(component.offsetX()).isZero();
            assertThat(component.offsetY()).isZero();
            assertThat(component.offsetZ()).isZero();
        });
    }
}
