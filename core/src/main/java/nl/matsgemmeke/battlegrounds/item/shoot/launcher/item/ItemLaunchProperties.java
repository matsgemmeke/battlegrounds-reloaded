package nl.matsgemmeke.battlegrounds.item.shoot.launcher.item;

import nl.matsgemmeke.battlegrounds.item.representation.ItemPresenter;
import nl.matsgemmeke.battlegrounds.sound.SoundSequence;
import org.jspecify.annotations.Nullable;

public record ItemLaunchProperties(
        ItemPresenter itemPresenter,
        @Nullable
        SoundSequence soundSequence,
        double velocity,
        int pickupDelay
) {
}
