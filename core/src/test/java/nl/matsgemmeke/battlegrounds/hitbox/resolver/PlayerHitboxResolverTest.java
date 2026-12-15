package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponent;
import nl.matsgemmeke.battlegrounds.hitbox.RelativeHitbox;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.type.Bed;
import org.bukkit.block.data.type.Sign;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PlayerHitboxResolverTest {

    private static final RelativeHitbox STANDING_HITBOX = new RelativeHitbox(Set.of(new HitboxComponent(null, 1, 1, 1, 1, 1, 1)));
    private static final RelativeHitbox SNEAKING_HITBOX = new RelativeHitbox(Set.of(new HitboxComponent(null, 2, 2, 2, 2, 2, 2)));
    private static final RelativeHitbox SLEEPING_HITBOX = new RelativeHitbox(Set.of(new HitboxComponent(null, 3, 3, 3, 3, 3, 3)));

    private final PlayerHitboxResolver hitboxResolver = new PlayerHitboxResolver(STANDING_HITBOX, SNEAKING_HITBOX, SLEEPING_HITBOX);

    @Test
    @DisplayName("resolveHitbox returns sneaking hitbox when player is sneaking")
    void resolveHitbox_sneaking() {
        Player player = mock(Player.class);
        when(player.getPose()).thenReturn(Pose.SNEAKING);

        Hitbox hitbox = hitboxResolver.resolveHitbox(player);

        assertThat(hitbox.getComponents()).containsAll(SNEAKING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns sleeping hitbox when player is sleeping")
    void resolveHitbox_sleeping() {
        Location location = new Location(null, 1, 1, 1);

        Bed bed = mock(Bed.class);
        when(bed.getFacing()).thenReturn(BlockFace.EAST);

        World world = mock(World.class, Mockito.RETURNS_DEEP_STUBS);
        when(world.getBlockAt(location).getBlockData()).thenReturn(bed);

        location.setWorld(world);

        Player player = mock(Player.class);
        when(player.getLocation()).thenReturn(location);
        when(player.getPose()).thenReturn(Pose.SLEEPING);

        Hitbox hitbox = hitboxResolver.resolveHitbox(player);

        assertThat(hitbox.getComponents()).containsAll(SLEEPING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns standing hitbox when player is sleeping but their location is not a bad")
    void resolveHitbox_sleepingWithoutBed() {
        Location location = new Location(null, 1, 1, 1);

        World world = mock(World.class, Mockito.RETURNS_DEEP_STUBS);
        when(world.getBlockAt(location).getBlockData()).thenReturn(mock(Sign.class));

        location.setWorld(world);

        Player player = mock(Player.class);
        when(player.getLocation()).thenReturn(location);
        when(player.getPose()).thenReturn(Pose.SLEEPING);

        Hitbox hitbox = hitboxResolver.resolveHitbox(player);

        assertThat(hitbox.getComponents()).containsAll(STANDING_HITBOX.components());
    }

    @Test
    @DisplayName("resolveHitbox returns standing hitbox when player has default pose")
    void resolveHitbox_standing() {
        Player player = mock(Player.class);
        when(player.getPose()).thenReturn(Pose.STANDING);

        Hitbox hitbox = hitboxResolver.resolveHitbox(player);

        assertThat(hitbox.getComponents()).containsAll(STANDING_HITBOX.components());
    }
}
