package nl.matsgemmeke.battlegrounds.item.deploy.action;

import nl.matsgemmeke.battlegrounds.entity.damage.DamageType;
import nl.matsgemmeke.battlegrounds.item.projectile.effect.ProjectileEffect;
import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;
import nl.matsgemmeke.battlegrounds.sound.SoundSequence;

import java.util.List;
import java.util.Map;

public record ThrowDeploymentProperties(
        ItemPresenter itemPresenter,
        SoundSequence soundSequence,
        List<ProjectileEffect> projectileEffects,
        Map<DamageType, Double> resistances,
        double health,
        double velocity,
        long cooldown
) { }
