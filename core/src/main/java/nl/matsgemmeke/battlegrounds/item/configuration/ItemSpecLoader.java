package nl.matsgemmeke.battlegrounds.item.configuration;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.spec.SpecDeserializer;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.equipment.EquipmentSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.gun.GunSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.melee.MeleeWeaponSpec;
import nl.matsgemmeke.battlegrounds.util.TextUtil;
import nl.matsgemmeke.battlegrounds.validation.ObjectValidator;
import nl.matsgemmeke.battlegrounds.validation.ValidationException;
import nl.matsgemmeke.battlegrounds.validation.Violation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItemSpecLoader {

    private static final String[] GUN_DIRECTORIES = { "assault_rifles", "grenade_launchers", "handguns", "light_machine_guns", "rocket_launchers", "shotguns", "sniper_rifles", "specials", "submachine_guns" };
    private static final String[] EQUIPMENT_DIRECTORIES = { "lethal_equipment", "tactical_equipment" };
    private static final String[] MELEE_WEAPON_DIRECTORIES = { "melee_weapons" };

    private final File itemsDirectory;
    private final Logger logger;
    private final ObjectValidator objectValidator;
    private final SpecDeserializer specDeserializer;

    @Inject
    public ItemSpecLoader(@Named("ItemsFolder") File itemsDirectory, @Named("Battlegrounds") Logger logger, ObjectValidator objectValidator, SpecDeserializer specDeserializer) {
        this.itemsDirectory = itemsDirectory;
        this.logger = logger;
        this.objectValidator = objectValidator;
        this.specDeserializer = specDeserializer;
    }

    public Set<GunSpec> loadGunSpecs() {
        return this.loadSpecs(GUN_DIRECTORIES, GunSpec.class);
    }

    public Set<EquipmentSpec> loadEquipmentSpecs() {
        return this.loadSpecs(EQUIPMENT_DIRECTORIES, EquipmentSpec.class);
    }

    public Set<MeleeWeaponSpec> loadMeleeWeaponSpecs() {
        return this.loadSpecs(MELEE_WEAPON_DIRECTORIES, MeleeWeaponSpec.class);
    }

    private <T> Set<T> loadSpecs(String[] directories, Class<T> specType) {
        return Arrays.stream(directories)
                .map(directory -> this.loadSpecsDirectory(directory, specType))
                .flatMap(Set::stream)
                .collect(Collectors.toSet());
    }

    private <T> Set<T> loadSpecsDirectory(String directoryName, Class<T> specType) {
        Path directory = itemsDirectory.toPath().resolve(directoryName);

        if (!Files.isDirectory(directory)) {
            return Collections.emptySet();
        }

        try (Stream<Path> paths = Files.walk(directory)) {
            return paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".yml"))
                    .map(path -> this.loadSpec(path.toFile(), specType))
                    .flatMap(Optional::stream)
                    .collect(Collectors.toUnmodifiableSet());
        } catch (IOException ex) {
            logger.log(Level.SEVERE, "Could not read directory " + directory, ex);
            return Set.of();
        }
    }

    private <T> Optional<T> loadSpec(File file, Class<T> specType) {
        try {
            T spec = specDeserializer.deserializeSpec(file, specType);
            objectValidator.validate(spec);
            return Optional.of(spec);
        } catch (ValidationException ex) {
            this.logValidationError(file, ex.getMessage(), ex.getViolations());
            return Optional.empty();
        }
    }

    private void logValidationError(File file, String exceptionMessage, List<Violation> violations) {
        String violationsMessage = violations.stream()
                .map(violation -> " - " + TextUtil.toKebabCase(violation.propertyPath()) + ": " + violation.message())
                .collect(Collectors.joining("\n"));

        logger.log(Level.SEVERE, "An error occurred while loading item file '%s': %s\n%s".formatted(file.getName(), exceptionMessage, violationsMessage));
    }
}
