package nl.matsgemmeke.battlegrounds.item.configuration.spec.melee;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.configuration.item.controls.ControlSpec;

public class ControlsSpec {

    @Valid
    public ControlSpec reload;

    @Valid
    public ControlSpec throwing;
}
