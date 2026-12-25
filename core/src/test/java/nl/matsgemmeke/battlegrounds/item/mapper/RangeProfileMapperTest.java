package nl.matsgemmeke.battlegrounds.item.mapper;

import nl.matsgemmeke.battlegrounds.item.RangeProfile;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.damage.DamageDistanceSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.damage.RangeProfileSpec;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RangeProfileMapperTest {

    private final RangeProfileMapper rangeProfileMapper = new RangeProfileMapper();

    @Test
    @DisplayName("map returns range profile containing values from given specification")
    void map() {
        DamageDistanceSpec shortRangeSpec = new DamageDistanceSpec();
        shortRangeSpec.damage = 10.0;
        shortRangeSpec.distance = 3.0;

        DamageDistanceSpec mediumRangeSpec = new DamageDistanceSpec();
        mediumRangeSpec.damage = 20.0;
        mediumRangeSpec.distance = 2.0;

        DamageDistanceSpec longRangeSpec = new DamageDistanceSpec();
        longRangeSpec.damage = 10.0;
        longRangeSpec.distance = 3.0;

        RangeProfileSpec spec = new RangeProfileSpec();
        spec.shortRange = shortRangeSpec;
        spec.mediumRange = mediumRangeSpec;
        spec.longRange = longRangeSpec;

        RangeProfile rangeProfile = rangeProfileMapper.map(spec);

        assertThat(rangeProfile.shortRangeDamage()).isEqualTo(shortRangeSpec.damage);
        assertThat(rangeProfile.shortRangeDistance()).isEqualTo(shortRangeSpec.distance);
        assertThat(rangeProfile.mediumRangeDamage()).isEqualTo(mediumRangeSpec.damage);
        assertThat(rangeProfile.mediumRangeDistance()).isEqualTo(mediumRangeSpec.distance);
        assertThat(rangeProfile.longRangeDamage()).isEqualTo(longRangeSpec.damage);
        assertThat(rangeProfile.longRangeDistance()).isEqualTo(longRangeSpec.distance);
    }
}
