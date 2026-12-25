package nl.matsgemmeke.battlegrounds.item.equipment.controls;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.entity.damage.DamageType;
import nl.matsgemmeke.battlegrounds.game.component.controls.ItemControllerRegistry;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.controls.ControlSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.EquipmentSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy.CookingPropertiesSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy.PlacePropertiesSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy.ThrowPropertiesSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.deploy.DropPropertiesSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.effect.ProjectileEffectSpec;
import nl.matsgemmeke.battlegrounds.item.controls.Action;
import nl.matsgemmeke.battlegrounds.item.controls.ActionBinding;
import nl.matsgemmeke.battlegrounds.item.controls.ActionBindingMapper;
import nl.matsgemmeke.battlegrounds.item.controls.ItemController;
import nl.matsgemmeke.battlegrounds.item.deploy.action.*;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenterFactory;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplate;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplateFactory;
import nl.matsgemmeke.battlegrounds.item.equipment.Equipment;
import nl.matsgemmeke.battlegrounds.item.equipment.EquipmentUser;
import nl.matsgemmeke.battlegrounds.item.equipment.controls.activate.ActivateFunction;
import nl.matsgemmeke.battlegrounds.item.equipment.controls.cook.CookFunction;
import nl.matsgemmeke.battlegrounds.item.equipment.controls.place.PlaceFunction;
import nl.matsgemmeke.battlegrounds.item.equipment.controls.throwing.ThrowFunction;
import nl.matsgemmeke.battlegrounds.item.projectile.effect.ProjectileEffect;
import nl.matsgemmeke.battlegrounds.item.projectile.effect.ProjectileEffectFactory;
import nl.matsgemmeke.battlegrounds.sound.SoundSequence;
import nl.matsgemmeke.battlegrounds.sound.SoundService;
import org.bukkit.Material;

import java.util.*;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class EquipmentControllerFactory {

    private final ActionBindingMapper actionBindingMapper;
    private final ItemControllerRegistry itemControllerRegistry;
    private final ItemPresenterFactory itemPresenterFactory;
    private final ItemTemplateFactory itemTemplateFactory;
    private final ProjectileEffectFactory projectileEffectFactory;
    private final Provider<DropDeploymentAction> dropDeploymentActionProvider;
    private final Provider<PlaceDeploymentAction> placeDeploymentActionProvider;
    private final Provider<PrimeDeploymentAction> primeDeploymentActionProvider;
    private final Provider<ThrowDeploymentAction> throwDeploymentActionProvider;
    private final SoundService soundService;
    private final Supplier<ItemController<EquipmentUser>> controllerSupplier;

    @Inject
    public EquipmentControllerFactory(
            ActionBindingMapper actionBindingMapper,
            ItemControllerRegistry itemControllerRegistry,
            ItemPresenterFactory itemPresenterFactory,
            ItemTemplateFactory itemTemplateFactory,
            ProjectileEffectFactory projectileEffectFactory,
            Provider<DropDeploymentAction> dropDeploymentActionProvider,
            Provider<PlaceDeploymentAction> placeDeploymentActionProvider,
            Provider<PrimeDeploymentAction> primeDeploymentActionProvider,
            Provider<ThrowDeploymentAction> throwDeploymentActionProvider,
            SoundService soundService,
            Supplier<ItemController<EquipmentUser>> controllerSupplier
    ) {
        this.actionBindingMapper = actionBindingMapper;
        this.itemControllerRegistry = itemControllerRegistry;
        this.itemPresenterFactory = itemPresenterFactory;
        this.itemTemplateFactory = itemTemplateFactory;
        this.projectileEffectFactory = projectileEffectFactory;
        this.dropDeploymentActionProvider = dropDeploymentActionProvider;
        this.placeDeploymentActionProvider = placeDeploymentActionProvider;
        this.primeDeploymentActionProvider = primeDeploymentActionProvider;
        this.throwDeploymentActionProvider = throwDeploymentActionProvider;
        this.soundService = soundService;
        this.controllerSupplier = controllerSupplier;
    }

    public ItemController<EquipmentUser> create(EquipmentSpec spec, Equipment equipment) {
        ItemController<EquipmentUser> controller = controllerSupplier.get();

        ControlSpec throwSpec = spec.controls.throwing;
        ControlSpec placeSpec = spec.controls.place;
        ControlSpec cookSpec = spec.controls.cook;
        ControlSpec dropSpec = spec.controls.drop;
        ControlSpec activateSpec = spec.controls.activate;

        if (throwSpec != null) {
            ThrowPropertiesSpec throwProperties = spec.deploy.throwing;

            if (throwProperties == null) {
                throw new EquipmentControllerCreationException("Cannot create controller for 'throw', the equipment specification does not contain the required throw properties");
            }

            Action throwAction = Action.valueOf(throwSpec.action);
            ItemTemplate itemTemplate = itemTemplateFactory.create(spec.items.throwItem);
            ItemPresenter itemPresenter = itemPresenterFactory.create(itemTemplate);

            String soundSequenceId = spec.deploy.throwing.soundSequence;
            SoundSequence soundSequence = soundService.getSoundSequence(soundSequenceId)
                    .orElseThrow(() -> new EquipmentControllerCreationException("Throw sound sequence '%s' does not exist".formatted(soundSequenceId)));

            Map<DamageType, Double> resistances = this.getResistances(spec.deploy.resistances);
            double health = spec.deploy.health;
            double velocity = throwProperties.velocity;
            long cooldown = throwProperties.cooldown;

            List<ProjectileEffect> projectileEffects = new ArrayList<>();

            for (ProjectileEffectSpec projectileEffectSpec : spec.projectileEffects.values()) {
                projectileEffects.add(projectileEffectFactory.create(projectileEffectSpec));
            }

            ThrowDeploymentProperties properties = new ThrowDeploymentProperties(itemPresenter, soundSequence, projectileEffects, resistances, health, velocity, cooldown);

            ThrowDeploymentAction deploymentAction = throwDeploymentActionProvider.get();
            deploymentAction.configureProperties(properties);

            ThrowFunction throwFunction = new ThrowFunction(equipment, deploymentAction);
            ActionBinding<EquipmentUser> throwBinding = actionBindingMapper.toBinding(throwSpec, throwFunction);

            controller.bind(throwAction, throwBinding);
        }

        if (placeSpec != null) {
            Action placeAction = Action.valueOf(placeSpec.action);
            PlacePropertiesSpec placeProperties = spec.deploy.placing;

            if (placeProperties == null) {
                throw new EquipmentControllerCreationException("Cannot create controller for 'place', the equipment specification does not contain the required place properties");
            }

            Map<DamageType, Double> resistances = this.getResistances(spec.deploy.resistances);
            Material material = Material.valueOf(placeProperties.material);
            double health = spec.deploy.health;
            long cooldown = placeProperties.cooldown;

            String soundSequenceId = placeProperties.soundSequence;
            SoundSequence soundSequence = soundService.getSoundSequence(soundSequenceId)
                    .orElseThrow(() -> new EquipmentControllerCreationException("Place sound sequence '%s' does not exist".formatted(soundSequenceId)));

            PlaceDeploymentProperties properties = new PlaceDeploymentProperties(resistances, material, soundSequence, health, cooldown);

            PlaceDeploymentAction deploymentAction = placeDeploymentActionProvider.get();
            deploymentAction.configureProperties(properties);

            PlaceFunction placeFunction = new PlaceFunction(equipment, deploymentAction);
            ActionBinding<EquipmentUser> placeBinding = actionBindingMapper.toBinding(placeSpec, placeFunction);

            controller.bind(placeAction, placeBinding);
        }

        if (cookSpec != null) {
            CookingPropertiesSpec cookProperties = spec.deploy.cooking;

            if (cookProperties == null) {
                throw new EquipmentControllerCreationException("Cannot create controller for 'cook', the equipment specification does not contain the required cook properties");
            }

            Action cookAction = Action.valueOf(cookSpec.action);

            String soundSequenceId = cookProperties.soundSequence;
            SoundSequence soundSequence = soundService.getSoundSequence(soundSequenceId)
                    .orElseThrow(() -> new EquipmentControllerCreationException("Cook sound sequence '%s' does not exist".formatted(soundSequenceId)));

            PrimeDeploymentAction deployment = primeDeploymentActionProvider.get();
            deployment.configureSoundSequence(soundSequence);

            CookFunction cookFunction = new CookFunction(equipment, deployment);
            ActionBinding<EquipmentUser> cookBinding = actionBindingMapper.toBinding(cookSpec, cookFunction);

            controller.bind(cookAction, cookBinding);
        }

        if (dropSpec != null) {
            DropPropertiesSpec dropProperties = spec.deploy.dropping;

            if (dropProperties == null) {
                throw new EquipmentControllerCreationException("Cannot create controller for 'drop', the equipment specification does not contain the required drop properties");
            }

            Action dropAction = Action.valueOf(dropSpec.action);

            ItemTemplate itemTemplate = itemTemplateFactory.create(spec.items.dropItem);
            ItemPresenter itemPresenter = itemPresenterFactory.create(itemTemplate);
            Map<DamageType, Double> resistances = this.getResistances(spec.deploy.resistances);
            double health = spec.deploy.health;
            double velocity = spec.deploy.dropping.velocity;
            long cooldown = spec.deploy.dropping.cooldown;

            DropDeploymentProperties properties = new DropDeploymentProperties(itemPresenter, resistances, health, velocity, cooldown);

            DropDeploymentAction deploymentAction = dropDeploymentActionProvider.get();
            deploymentAction.configureProperties(properties);

            DropFunction dropFunction = new DropFunction(equipment, deploymentAction);
            ActionBinding<EquipmentUser> dropBinding = actionBindingMapper.toBinding(dropSpec, dropFunction);

            controller.bind(dropAction, dropBinding);
        }

        if (activateSpec != null) {
            Action activateAction = Action.valueOf(activateSpec.action);
            ActivateFunction activateFunction = new ActivateFunction(equipment);
            ActionBinding<EquipmentUser> activateBinding = actionBindingMapper.toBinding(activateSpec, activateFunction);

            controller.bind(activateAction, activateBinding);
        }

        itemControllerRegistry.registerEquipmentController(equipment.getId(), controller);

        return controller;
    }

    private Map<DamageType, Double> getResistances(Map<String, Double> resistancesValue) {
        return resistancesValue.entrySet().stream()
                .map(this::convertResistanceValueToEntry)
                .collect(Collectors.toMap(Entry::getKey, Entry::getValue, (x, y) -> y, HashMap::new));
    }

    private Entry<DamageType, Double> convertResistanceValueToEntry(Entry<String, Double> entry) {
        String damageTypeValue = entry.getKey().replaceAll("-", "_").toUpperCase();
        DamageType damageType = DamageType.valueOf(damageTypeValue);

        return new SimpleEntry<>(damageType, entry.getValue());
    }
}
