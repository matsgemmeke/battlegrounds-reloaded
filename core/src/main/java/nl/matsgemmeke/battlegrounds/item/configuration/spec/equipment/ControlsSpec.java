package nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment;

import jakarta.validation.Valid;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.controls.ControlSpec;

public class ControlsSpec {

    @Valid
    public ControlSpec throwing;

    @Valid
    public ControlSpec cook;

    @Valid
    public ControlSpec drop;

    @Valid
    public ControlSpec place;

    @Valid
    public ControlSpec activate;
}
