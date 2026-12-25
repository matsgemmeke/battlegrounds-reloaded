package nl.matsgemmeke.battlegrounds.item.mapper;

import nl.matsgemmeke.battlegrounds.item.configuration.spec.damage.HitboxDamageProfileSpec;
import nl.matsgemmeke.battlegrounds.item.effect.damage.HitboxDamageProfile;

public class HitboxDamageProfileMapper {

    public HitboxDamageProfile map(HitboxDamageProfileSpec spec) {
        double headDamageModifier = spec.head;
        double torsoDamageModifier = spec.torso;
        double limbsDamageModifier = spec.limbs;

        return new HitboxDamageProfile(headDamageModifier, torsoDamageModifier, limbsDamageModifier);
    }
}
