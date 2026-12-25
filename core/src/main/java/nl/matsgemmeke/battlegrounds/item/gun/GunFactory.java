package nl.matsgemmeke.battlegrounds.item.gun;

import com.google.inject.Inject;
import nl.matsgemmeke.battlegrounds.entity.GamePlayer;
import nl.matsgemmeke.battlegrounds.game.component.info.gun.GunFireSimulationInfo;
import nl.matsgemmeke.battlegrounds.game.component.info.gun.GunInfoProvider;
import nl.matsgemmeke.battlegrounds.game.component.item.GunRegistry;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.GunSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.ScopeSpec;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenterFactory;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplate;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplateFactory;
import nl.matsgemmeke.battlegrounds.item.gun.controls.*;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystem;
import nl.matsgemmeke.battlegrounds.item.reloading.ReloadSystemFactory;
import nl.matsgemmeke.battlegrounds.item.reloading.ResourceContainer;
import nl.matsgemmeke.battlegrounds.item.scope.DefaultScopeAttachmentFactory;
import nl.matsgemmeke.battlegrounds.item.scope.ScopeAttachment;
import nl.matsgemmeke.battlegrounds.item.scope.ScopeProperties;
import nl.matsgemmeke.battlegrounds.item.shoot.ShootHandler;
import nl.matsgemmeke.battlegrounds.item.shoot.ShootHandlerFactory;
import nl.matsgemmeke.battlegrounds.sound.SoundSequence;
import nl.matsgemmeke.battlegrounds.sound.SoundService;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class GunFactory {

    private final DefaultScopeAttachmentFactory scopeAttachmentFactory;
    private final GunControllerFactory controllerFactory;
    private final GunInfoProvider gunInfoProvider;
    private final GunRegistry gunRegistry;
    private final ItemPresenterFactory itemPresenterFactory;
    private final ItemTemplateFactory itemTemplateFactory;
    private final ReloadSystemFactory reloadSystemFactory;
    private final ShootHandlerFactory shootHandlerFactory;
    private final SoundService soundService;

    @Inject
    public GunFactory(
            DefaultScopeAttachmentFactory scopeAttachmentFactory,
            GunControllerFactory controllerFactory,
            GunInfoProvider gunInfoProvider,
            GunRegistry gunRegistry,
            ItemPresenterFactory itemPresenterFactory,
            ItemTemplateFactory itemTemplateFactory,
            ReloadSystemFactory reloadSystemFactory,
            ShootHandlerFactory shootHandlerFactory,
            SoundService soundService
    ) {
        this.scopeAttachmentFactory = scopeAttachmentFactory;
        this.controllerFactory = controllerFactory;
        this.gunInfoProvider = gunInfoProvider;
        this.gunRegistry = gunRegistry;
        this.itemPresenterFactory = itemPresenterFactory;
        this.itemTemplateFactory = itemTemplateFactory;
        this.reloadSystemFactory = reloadSystemFactory;
        this.shootHandlerFactory = shootHandlerFactory;
        this.soundService = soundService;
    }

    public Gun create(GunSpec spec) {
        Gun gun = this.createInstance(spec);

        this.registerGunFireSimulationInfo(gun, spec);

        gunRegistry.register(gun);

        return gun;
    }

    public Gun create(GunSpec spec, GamePlayer gamePlayer) {
        Gun gun = this.createInstance(spec);
        gun.setUser(gamePlayer);

        this.registerGunFireSimulationInfo(gun, spec);

        gunRegistry.register(gun, gamePlayer);

        return gun;
    }

    private Gun createInstance(GunSpec spec) {
        String name = spec.name;
        String description = spec.description;

        DefaultGun gun = new DefaultGun();
        gun.setName(name);
        gun.setDescription(description);

        ItemTemplate itemTemplate = itemTemplateFactory.create(spec.item);
        ItemPresenter itemPresenter = itemPresenterFactory.create(itemTemplate);

        gun.setItemPresenter(itemPresenter);

        int magazineSize = spec.ammo.magazineSize;
        int reserveAmmo = spec.ammo.defaultMagazineAmount * magazineSize;
        int maxAmmo = spec.ammo.maxMagazineAmount * magazineSize;

        ResourceContainer resourceContainer = new ResourceContainer(magazineSize, magazineSize, reserveAmmo, maxAmmo);
        gun.setResourceContainer(resourceContainer);

        ReloadSystem reloadSystem = reloadSystemFactory.create(spec.reloading, resourceContainer);
        gun.setReloadSystem(reloadSystem);

        ShootHandler shootHandler = shootHandlerFactory.create(spec.shooting, resourceContainer, itemPresenter, name);
        gun.setShootHandler(shootHandler);

        ScopeSpec scopeSpec = spec.scope;

        if (scopeSpec != null) {
            List<Float> magnifications = Arrays.asList(scopeSpec.magnifications);

            SoundSequence useSoundSequence = Optional.ofNullable(scopeSpec.useSoundSequence)
                    .map(sequenceId -> soundService.getSoundSequence(sequenceId)
                            .orElseThrow(() -> new GunCreationException("Scope use sound sequence '%s' does not exist".formatted(sequenceId))))
                    .orElse(null);
            SoundSequence stopSoundSequence = Optional.ofNullable(scopeSpec.stopSoundSequence)
                    .map(sequenceId -> soundService.getSoundSequence(sequenceId)
                            .orElseThrow(() -> new GunCreationException("Scope stop sound sequence '%s' does not exist".formatted(sequenceId))))
                    .orElse(null);
            SoundSequence changeMagnificationSoundSequence = Optional.ofNullable(scopeSpec.changeMagnificationSoundSequence)
                    .map(sequenceId -> soundService.getSoundSequence(sequenceId)
                            .orElseThrow(() -> new GunCreationException("Scope change magnification sound sequence '%s' does not exist".formatted(sequenceId))))
                    .orElse(null);

            ScopeProperties scopeProperties = new ScopeProperties(magnifications, useSoundSequence, stopSoundSequence, changeMagnificationSoundSequence);
            ScopeAttachment scopeAttachment = scopeAttachmentFactory.create(scopeProperties);

            gun.setScopeAttachment(scopeAttachment);
        }

        gun.update();

        controllerFactory.create(spec.controls, gun);

        return gun;
    }

    private void registerGunFireSimulationInfo(Gun gun, GunSpec spec) {
        UUID gunId = gun.getId();
        String soundSequenceId = spec.shooting.projectile.soundSequence;

        SoundSequence soundSequence = Optional.ofNullable(soundSequenceId)
                .map(sequenceId -> soundService.getSoundSequence(sequenceId)
                        .orElseThrow(() -> new GunCreationException("Launch sound sequence '%s' does not exist".formatted(soundSequenceId))))
                .orElse(null);

        int rateOfFire = gun.getRateOfFire();
        GunFireSimulationInfo gunFireSimulationInfo = new GunFireSimulationInfo(soundSequence, rateOfFire);

        gunInfoProvider.registerGunFireSimulationInfo(gunId, gunFireSimulationInfo);
    }
}
