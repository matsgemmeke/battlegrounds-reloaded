package nl.matsgemmeke.battlegrounds.hitbox.configuration;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record HitboxDefinition(
        @NotNull
        @Size(min = 1, message = "hitbox definition must contain at least one component")
        List<@Valid HitboxComponentDefinition> components
) {
}
