package nl.matsgemmeke.battlegrounds.item.throwing;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.ThrowingSpec;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.ProjectileLauncher;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.ProjectileLauncherFactory;

public class ThrowHandlerFactory {

    private final ProjectileLauncherFactory projectileLauncherFactory;

    @Inject
    public ThrowHandlerFactory(ProjectileLauncherFactory projectileLauncherFactory) {
        this.projectileLauncherFactory = projectileLauncherFactory;
    }

    public ThrowHandler create(ThrowingSpec spec, ItemPresenter itemPresenter, ResourceContainer resourceContainer, String itemName) {
        ProjectileLauncher projectileLauncher = projectileLauncherFactory.create(spec.projectile);

        return new ThrowHandler(itemPresenter, projectileLauncher, resourceContainer, itemName);
    }
}
