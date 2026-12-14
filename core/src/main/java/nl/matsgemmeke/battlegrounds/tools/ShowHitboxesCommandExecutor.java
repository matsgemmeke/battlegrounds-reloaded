package nl.matsgemmeke.battlegrounds.tools;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponent;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxComponentType;
import nl.matsgemmeke.battlegrounds.hitbox.HitboxResolverRegistry;
import nl.matsgemmeke.battlegrounds.hitbox.provider.HitboxProvider;
import nl.matsgemmeke.battlegrounds.i18n.Replacement;
import nl.matsgemmeke.battlegrounds.i18n.TranslationKey;
import nl.matsgemmeke.battlegrounds.i18n.Translator;
import nl.matsgemmeke.battlegrounds.scheduling.Schedule;
import nl.matsgemmeke.battlegrounds.scheduling.Scheduler;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Particle.DustOptions;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

import java.util.Map;

public class ShowHitboxesCommandExecutor {

    private static final long SCHEDULE_DELAY = 0L;
    private static final long SCHEDULE_INTERVAL = 1L;
    private static final Map<HitboxComponentType, Color> COMPONENT_TYPE_COLORS = Map.of(
            HitboxComponentType.HEAD, Color.RED,
            HitboxComponentType.TORSO, Color.YELLOW,
            HitboxComponentType.LIMBS, Color.AQUA
    );
    private static final int[][] EDGES = {
            { 0, 1 }, { 1, 2 }, { 2, 3 }, { 3, 0 },
            { 4, 5 }, { 5, 6 }, { 6, 7 }, { 7, 4 },
            { 0, 4 }, { 1, 5 }, { 2, 6 }, { 3, 7 }
    };
    private static final double DISTANCE_BETWEEN_PARTICLES = 0.2;
    private static final float PARTICLE_SIZE = 0.5f;

    private final HitboxResolverRegistry hitboxResolverRegistry;
    private final Scheduler scheduler;
    private final Translator translator;

    @Inject
    public ShowHitboxesCommandExecutor(HitboxResolverRegistry hitboxResolverRegistry, Scheduler scheduler, Translator translator) {
        this.hitboxResolverRegistry = hitboxResolverRegistry;
        this.scheduler = scheduler;
        this.translator = translator;
    }

    public void execute(Player player, int seconds, double range) {
        long duration = (long) seconds * 20;

        Schedule schedule = scheduler.createRepeatingSchedule(SCHEDULE_DELAY, SCHEDULE_INTERVAL, duration);
        schedule.addTask(() -> this.drawNearbyEntityHitboxes(player, range));
        schedule.start();

        Replacement[] replacements = {
                Replacement.parsed("range", String.valueOf(range)),
                Replacement.parsed("seconds", String.valueOf(seconds))
        };

        translator.translateMessage(TranslationKey.TOOL_HITBOX_SUCCESS.getPath(), replacements).ifPresent(message -> message.send(player));
    }

    private void drawNearbyEntityHitboxes(Player player, double range) {
        Location playerLocation = player.getLocation();
        World world = player.getWorld();

        for (Entity entity : world.getNearbyEntities(playerLocation, range, range, range)) {
            HitboxProvider<Entity> hitboxProvider = hitboxResolverRegistry.resolveHitboxProvider(entity);
            Hitbox hitbox = hitboxProvider.provideHitbox(entity);

            for (HitboxComponent component : hitbox.getComponents()) {
                Location componentBaseLocation = hitbox.getBaseLocation().clone();
                // Add half the height to get the center location of the box
                componentBaseLocation.add(0, component.height() / 2, 0);
                // Add only the offset Y to the base location, as it is not affected by rotation
                componentBaseLocation.add(0, component.offsetY(), 0);

                this.drawHitboxComponent(world, componentBaseLocation, component, componentBaseLocation.getYaw());
            }
        }
    }

    private void drawHitboxComponent(World world, Location location, HitboxComponent component, float yaw) {
        Vector[] corners = this.getCornerVectors(component);

        double radians = Math.toRadians(yaw);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);

        double offsetX = component.offsetX() * cos - component.offsetZ() * sin;
        double offsetZ = component.offsetX() * sin + component.offsetZ() * cos;
        Vector offsetVector = new Vector(offsetX, 0, offsetZ);

        for (Vector corner : corners) {
            double x = corner.getX();
            double z = corner.getZ();

            corner.setX(x * cos - z * sin);
            corner.setZ(x * sin + z * cos);
            corner.add(offsetVector);
        }

        for (int[] edge : EDGES) {
            Vector start = corners[edge[0]];
            Vector end = corners[edge[1]];

            Vector edgeVector = end.clone().subtract(start);
            double length = edgeVector.length();
            edgeVector.normalize();

            for (double d = 0; d <= length; d += DISTANCE_BETWEEN_PARTICLES) {
                Vector point = start.clone().add(edgeVector.clone().multiply(d));
                Location particleLocation = location.clone().add(point);
                Color color = COMPONENT_TYPE_COLORS.get(component.type());

                world.spawnParticle(Particle.DUST, particleLocation, 1, 0, 0,0, 0, new DustOptions(color, PARTICLE_SIZE));
            }
        }
    }

    private Vector[] getCornerVectors(HitboxComponent component) {
        double w = component.width() / 2;
        double h = component.height() / 2;
        double d = component.depth() / 2;

        // All 8 corners (x, y, z)
        return new Vector[] {
                new Vector(-w, -h, -d),
                new Vector(w, -h, -d),
                new Vector(w, -h, d),
                new Vector(-w, -h, d),
                new Vector(-w, h, -d),
                new Vector(w, h, -d),
                new Vector(w, h, d),
                new Vector(-w, h, d)
        };
    }
}
