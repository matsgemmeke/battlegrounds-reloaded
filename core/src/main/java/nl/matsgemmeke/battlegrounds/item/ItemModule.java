package nl.matsgemmeke.battlegrounds.item;

import com.google.inject.Binder;
import com.google.inject.Module;
import com.google.inject.Singleton;
import com.google.inject.assistedinject.FactoryModuleBuilder;
import com.google.inject.name.Names;
import nl.matsgemmeke.battlegrounds.item.collision.CollisionDetector;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenterFactory;
import nl.matsgemmeke.battlegrounds.item.display.ItemRenderer;
import nl.matsgemmeke.battlegrounds.item.reload.ItemsReloader;
import nl.matsgemmeke.battlegrounds.item.reload.ItemsReloaderProvider;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.magazine.MagazineReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.magazine.MagazineReloadSystemFactory;
import nl.matsgemmeke.battlegrounds.item.reloading.manual.ManualInsertionReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.manual.ManualInsertionReloadSystemFactory;
import nl.matsgemmeke.battlegrounds.item.scope.DefaultScopeAttachment;
import nl.matsgemmeke.battlegrounds.item.scope.DefaultScopeAttachmentFactory;
import nl.matsgemmeke.battlegrounds.item.scope.ScopeAttachment;

public class ItemModule implements Module {

    private static final String ITEMS_RESOURCE_PATH = "/items";

    @Override
    public void configure(Binder binder) {
        binder.bind(CollisionDetector.class).in(Singleton.class);
        binder.bind(ItemRenderer.class).in(Singleton.class);
        binder.bind(ItemsReloader.class).toProvider(ItemsReloaderProvider.class).asEagerSingleton();

        binder.bind(String.class).annotatedWith(Names.named("itemsResourcePath")).toInstance(ITEMS_RESOURCE_PATH);

        binder.install(new FactoryModuleBuilder().build(ItemPresenterFactory.class));

        binder.install(new FactoryModuleBuilder()
                .implement(ReloadSystem.class, MagazineReloadSystem.class)
                .build(MagazineReloadSystemFactory.class));
        binder.install(new FactoryModuleBuilder()
                .implement(ReloadSystem.class, ManualInsertionReloadSystem.class)
                .build(ManualInsertionReloadSystemFactory.class));

        binder.install(new FactoryModuleBuilder()
                .implement(ScopeAttachment.class, DefaultScopeAttachment.class)
                .build(DefaultScopeAttachmentFactory.class));
    }
}
