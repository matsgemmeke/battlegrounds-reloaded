package nl.matsgemmeke.battlegrounds.item.configuration.spec.melee;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.controls.ControlSpec;

public class ControlsSpec {

    @Valid
    public ControlSpec reload;

    @Valid
    public ControlSpec throwing;
}
