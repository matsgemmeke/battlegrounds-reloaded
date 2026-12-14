package nl.matsgemmeke.battlegrounds.hitbox.configuration;

import com.google.inject.Inject;
import com.google.inject.name.Named;
import nl.matsgemmeke.battlegrounds.configuration.ConfigurationFile;
import nl.matsgemmeke.battlegrounds.configuration.Section;
import nl.matsgemmeke.battlegrounds.validation.ObjectValidator;
import nl.matsgemmeke.battlegrounds.validation.ValidationException;

import java.util.*;

public class HitboxConfiguration {

    private static final String HITBOX_COMPONENT_TYPE_FALLBACK = "TORSO";

    private final ConfigurationFile hitboxesConfigurationFile;
    private final ObjectValidator objectValidator;

    @Inject
    public HitboxConfiguration(@Named("hitboxes") ConfigurationFile hitboxesConfigurationFile, ObjectValidator objectValidator) {
        this.hitboxesConfigurationFile = hitboxesConfigurationFile;
        this.objectValidator = objectValidator;
    }

    public HitboxDefinitionResult getHitboxDefinition(String entityType, String position) {
        Section section = hitboxesConfigurationFile.getRootSection().getSection(entityType + "." + position).orElse(null);

        if (section == null) {
            return HitboxDefinitionResult.notFound();
        }

        List<HitboxComponentDefinition> componentDefinitions = new ArrayList<>();

        for (Section hitboxDefinitionSection : section.getSections()) {
            String type = hitboxDefinitionSection.getString("type").orElse(HITBOX_COMPONENT_TYPE_FALLBACK);
            Double[] size = hitboxDefinitionSection.getDoubleList("size").toArray(Double[]::new);
            Double[] offset = hitboxDefinitionSection.getDoubleList("offset").toArray(Double[]::new);

            componentDefinitions.add(new HitboxComponentDefinition(type, size, offset));
        }

        HitboxDefinition hitboxDefinition = new HitboxDefinition(componentDefinitions);

        try {
            objectValidator.validate(hitboxDefinition);
        } catch (ValidationException ex) {
            return HitboxDefinitionResult.invalid(ex.getMessage());
        }

        return HitboxDefinitionResult.success(hitboxDefinition);
    }
}
