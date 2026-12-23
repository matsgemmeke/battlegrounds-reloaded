package nl.matsgemmeke.battlegrounds.item.reloading.magazine;

import nl.matsgemmeke.battlegrounds.item.reloading.ReloadProperties;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;

public interface MagazineReloadSystemFactory {

    ReloadSystem create(ReloadProperties properties, ResourceContainer resourceContainer);
}
