package nl.matsgemmeke.battlegrounds.hitbox.resolver;

import org.bukkit.entity.Player;
import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;

/**
 * Resolves the absolute {@link Hitbox} of an object, such as an entity, at the moment of the call.

 * <p>Implementations should follow these rules:
 * <ul>
 *     <li>The returned hitbox reflects the state of the object at the time of the call. Results are not cached, so
 *     callers should not hold on to a hitbox across ticks.</li>
 *     <li>Resolving must be cheap and free of side effects: it must not modify the object or the world.</li>
 *     <li>If no specific hitbox can be determined, for example when the object is in an unsupported state, the
 *     implementation should fall back to a sensible default instead of failing.</li>
 * </ul>
 *
 * @param <T> the type of object this resolver can create a hitbox for, e.g. {@link Player}
 */
public interface HitboxResolver<T> {

    /**
     * Creates the absolute hitbox for the given object, based on its current state.
     *
     * @param object the object to resolve the hitbox for
     * @return       a new absolute hitbox
     */
    Hitbox resolveHitbox(T object);
}
