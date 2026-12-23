package nl.matsgemmeke.battlegrounds.hitbox.configuration;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import nl.matsgemmeke.battlegrounds.validation.constraint.EnumValue;

public record HitboxComponentDefinition(
        @NotNull
        @EnumValue(type = HitboxComponentType.class)
        String type,
        @NotNull
        @Size(min = 3, max = 3, message = "must contain exactly three values")
        Double[] size,
        @NotNull
        @Size(min = 3, max = 3, message = "must contain exactly three values")
        Double[] offset
) {

    private enum HitboxComponentType {
        HEAD, TORSO, LIMBS
    }
}
