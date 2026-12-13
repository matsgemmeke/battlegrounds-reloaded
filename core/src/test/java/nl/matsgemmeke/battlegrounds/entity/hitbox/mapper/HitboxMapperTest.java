package nl.matsgemmeke.battlegrounds.entity.hitbox.mapper;

import nl.matsgemmeke.battlegrounds.entity.hitbox.HitboxComponentType;
import nl.matsgemmeke.battlegrounds.entity.hitbox.RelativeHitbox;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxComponentDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinition;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class HitboxMapperTest {

    private static final String TYPE = "TORSO";
    private static final Double[] SIZE = { 0.7, 0.4, 0.2 };
    private static final Double[] OFFSET = { 0.0, 0.7, 0.0 };

    private final HitboxMapper hitboxMapper = new HitboxMapper();

    @Test
    void mapReturnsPositionHitboxWithValuesFromHitboxDefinition() {
        HitboxComponentDefinition hitboxComponentDefinition = new HitboxComponentDefinition(TYPE, SIZE, OFFSET);
        HitboxDefinition hitboxDefinition = new HitboxDefinition(List.of(hitboxComponentDefinition));

        RelativeHitbox relativeHitbox = hitboxMapper.map(hitboxDefinition);

        assertThat(relativeHitbox.components()).satisfiesExactly(hitboxComponent -> {
            assertThat(hitboxComponent.type()).isEqualTo(HitboxComponentType.TORSO);
            assertThat(hitboxComponent.width()).isEqualTo(0.7);
            assertThat(hitboxComponent.height()).isEqualTo(0.4);
            assertThat(hitboxComponent.depth()).isEqualTo(0.2);
            assertThat(hitboxComponent.offsetX()).isEqualTo(0.0);
            assertThat(hitboxComponent.offsetY()).isEqualTo(0.7);
            assertThat(hitboxComponent.offsetZ()).isEqualTo(0.0);
        });
    }
}
