package nl.matsgemmeke.battlegrounds.item.reloading.manual;

import nl.matsgemmeke.battlegrounds.item.reloading.ReloadProperties;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;

public interface ManualInsertionReloadSystemFactory {

    ReloadSystem create(ReloadProperties properties, ResourceContainer resourceContainer);
}
