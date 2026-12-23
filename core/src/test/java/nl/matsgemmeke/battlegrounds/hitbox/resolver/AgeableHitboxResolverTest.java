package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.entity.Zombie;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AgeableHitboxResolverTest {

    private static final RelativeHitbox ADULT_STANDING_HITBOX = new RelativeHitbox(Collections.emptySet());
    private static final RelativeHitbox BABY_STANDING_HITBOX = new RelativeHitbox(Collections.emptySet());

    private final AgeableHitboxResolver<Zombie> hitboxResolver = new AgeableHitboxResolver<>(ADULT_STANDING_HITBOX, BABY_STANDING_HITBOX);

    @Test
    @DisplayName("resolveHitbox returns hitbox for baby standing when entity is not an adult")
    void resolveHitbox_babyStanding() {
        Zombie zombie = mock(Zombie.class);
        when(zombie.isAdult()).thenReturn(false);

        Hitbox hitbox = hitboxResolver.resolveHitbox(zombie);

        assertThat(hitbox.getComponents()).isSameAs(BABY_STANDING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns hitbox for adult standing when entity is an adult")
    void resolveHitbox_adultStanding() {
        Zombie zombie = mock(Zombie.class);
        when(zombie.isAdult()).thenReturn(true);

        Hitbox hitbox = hitboxResolver.resolveHitbox(zombie);

        assertThat(hitbox.getComponents()).isSameAs(ADULT_STANDING_HITBOX.components());
    }
}
