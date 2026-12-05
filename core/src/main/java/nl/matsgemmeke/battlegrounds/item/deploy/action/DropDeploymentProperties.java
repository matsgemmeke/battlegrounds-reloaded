package nl.matsgemmeke.battlegrounds.item.deploy.action;

import nl.matsgemmeke.battlegrounds.entity.damage.DamageType;
import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;

import java.util.Map;

public record DropDeploymentProperties(
        ItemPresenter itemPresenter,
        Map<DamageType, Double> resistances,
        double health,
        double velocity,
        long cooldown
) { }
