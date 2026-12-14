package nl.matsgemmeke.battlegrounds.hitbox.provider;

import nl.matsgemmeke.battlegrounds.hitbox.Hitbox;

public interface HitboxProvider<T> {

    /**
     * Returns the hitbox corresponding with the given object.
     *
     * @param object the object
     * @return       the corresponding hitbox
     */
    Hitbox provideHitbox(T object);
}
