package nl.matsgemmeke.battlegrounds.hitbox;

import com.google.inject.Inject;
import com.google.inject.Provider;
import nl.matsgemmeke.battlegrounds.hitbox.mapper.HitboxMapper;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxConfiguration;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinitionResult;
import nl.matsgemmeke.battlegrounds.hitbox.configuration.HitboxDefinition;
import nl.matsgemmeke.battlegrounds.hitbox.resolver.*;
import org.bukkit.entity.*;

import java.util.logging.Logger;

import static nl.matsgemmeke.battlegrounds.hitbox.HitboxDefaults.*;

public class HitboxResolverRegistryProvider implements Provider<HitboxResolverRegistry> {

    private final HitboxConfiguration hitboxConfiguration;
    private final HitboxMapper hitboxMapper;
    private final Logger logger;

    @Inject
    public HitboxResolverRegistryProvider(HitboxConfiguration hitboxConfiguration, HitboxMapper hitboxMapper, Logger logger) {
        this.hitboxConfiguration = hitboxConfiguration;
        this.hitboxMapper = hitboxMapper;
        this.logger = logger;
    }

    @Override
    public HitboxResolverRegistry get() {
        HitboxResolverRegistry registry = new HitboxResolverRegistry();

        registry.addEntityHitboxResolver(EntityType.CHICKEN, this.createAgeableHitboxResolver("chicken", "adult-standing", "baby-standing", CHICKEN_ADULT_STANDING, CHICKEN_BABY_STANDING));
        registry.addEntityHitboxResolver(EntityType.COW, this.createAgeableHitboxResolver("cow", "adult-standing", "baby-standing", COW_ADULT_STANDING, COW_BABY_STANDING));
        registry.addEntityHitboxResolver(EntityType.CREEPER, this.createSimpleEntityHitboxResolver("creeper", "standing", CREEPER_STANDING));
        registry.addEntityHitboxResolver(EntityType.ENDERMAN, this.createEndermanHitboxResolver());
        registry.addEntityHitboxResolver(EntityType.IRON_GOLEM, this.createSimpleEntityHitboxResolver("iron-golem", "standing", IRON_GOLEM_STANDING));
        registry.addEntityHitboxResolver(EntityType.PIG, this.createAgeableHitboxResolver("pig", "adult-standing", "baby-standing", PIG_ADULT_STANDING, PIG_BABY_STANDING));
        registry.addEntityHitboxResolver(EntityType.PLAYER, this.createPlayerHitboxResolver());
        registry.addEntityHitboxResolver(EntityType.SHEEP, this.createAgeableHitboxResolver("sheep", "adult-standing", "baby-standing", SHEEP_ADULT_STANDING, SHEEP_BABY_STANDING));
        registry.addEntityHitboxResolver(EntityType.SKELETON, this.createSimpleEntityHitboxResolver("skeleton", "standing", SKELETON_STANDING));
        registry.addEntityHitboxResolver(EntityType.SLIME, this.createSlimeHitboxResolver());
        registry.addEntityHitboxResolver(EntityType.SPIDER, this.createSimpleEntityHitboxResolver("spider", "standing", SPIDER_STANDING));
        registry.addEntityHitboxResolver(EntityType.VILLAGER, this.createVillagerHitboxResolver());
        registry.addEntityHitboxResolver(EntityType.WOLF, this.createWolfHitboxResolver());
        registry.addEntityHitboxResolver(EntityType.ZOMBIE, this.createAgeableHitboxResolver("zombie", "adult-standing", "baby-standing", ZOMBIE_ADULT_STANDING, ZOMBIE_BABY_STANDING));

        return registry;
    }

    private HitboxResolver<Ageable> createAgeableHitboxResolver(String entityType, String adultPose, String babyPose, RelativeHitbox adultDefaultHitbox, RelativeHitbox babyDefaultHitbox) {
        RelativeHitbox standingHitboxAdult = this.createRelativeHitbox(entityType, adultPose, adultDefaultHitbox);
        RelativeHitbox standingHitboxBaby = this.createRelativeHitbox(entityType, babyPose, babyDefaultHitbox);

        return new AgeableHitboxResolver<>(standingHitboxAdult, standingHitboxBaby);
    }

    private HitboxResolver<Enderman> createEndermanHitboxResolver() {
        RelativeHitbox standingHitbox = this.createRelativeHitbox("enderman", "standing", ENDERMAN_STANDING);
        RelativeHitbox carryingHitbox = this.createRelativeHitbox("enderman", "carrying", ENDERMAN_CARRYING);

        return new EndermanHitboxResolver(standingHitbox, carryingHitbox);
    }

    private HitboxResolver<Player> createPlayerHitboxResolver() {
        RelativeHitbox standingHitbox = this.createRelativeHitbox("player", "standing", PLAYER_STANDING);
        RelativeHitbox sneakingHitbox = this.createRelativeHitbox("player", "sneaking", PLAYER_SNEAKING);
        RelativeHitbox sleepingHitbox = this.createRelativeHitbox("player", "sleeping", PLAYER_SLEEPING);

        return new PlayerHitboxResolver(standingHitbox, sneakingHitbox, sleepingHitbox);
    }

    private HitboxResolver<Entity> createSimpleEntityHitboxResolver(String entityType, String pose, RelativeHitbox defaultHitbox) {
        RelativeHitbox standingHitbox = this.createRelativeHitbox(entityType, pose, defaultHitbox);

        return new SimpleEntityHitboxResolver(standingHitbox);
    }

    private HitboxResolver<Slime> createSlimeHitboxResolver() {
        RelativeHitbox standingHitbox = this.createRelativeHitbox("slime", "standing", SLIME_STANDING);

        return new SlimeHitboxResolver(standingHitbox);
    }

    private HitboxResolver<Villager> createVillagerHitboxResolver() {
        RelativeHitbox adultStandingHitbox = this.createRelativeHitbox("villager", "adult-standing", VILLAGER_ADULT_STANDING);
        RelativeHitbox adultSleepingHitbox = this.createRelativeHitbox("villager", "adult-sleeping", VILLAGER_ADULT_SLEEPING);
        RelativeHitbox babyStandingHitbox = this.createRelativeHitbox("villager", "baby-standing", VILLAGER_BABY_STANDING);
        RelativeHitbox babySleepingHitbox = this.createRelativeHitbox("villager", "baby-sleeping", VILLAGER_BABY_SLEEPING);

        return new VillagerHitboxResolver(adultStandingHitbox, adultSleepingHitbox, babyStandingHitbox, babySleepingHitbox);
    }

    private HitboxResolver<Wolf> createWolfHitboxResolver() {
        RelativeHitbox adultStandingHitbox = this.createRelativeHitbox("wolf", "adult-standing", WOLF_ADULT_STANDING);
        RelativeHitbox adultSittingHitbox = this.createRelativeHitbox("wolf", "adult-sitting", WOLF_ADULT_SITTING);
        RelativeHitbox babyStandingHitbox = this.createRelativeHitbox("wolf", "baby-standing", WOLF_BABY_STANDING);
        RelativeHitbox babySittingHitbox = this.createRelativeHitbox("wolf", "baby-sitting", WOLF_BABY_SITTING);

        return new SittableAgeableHitboxResolver<>(adultStandingHitbox, adultSittingHitbox, babyStandingHitbox, babySittingHitbox);
    }

    private RelativeHitbox createRelativeHitbox(String entityType, String pose, RelativeHitbox defaultHitbox) {
        HitboxDefinitionResult hitboxDefinitionResult = hitboxConfiguration.getHitboxDefinition(entityType, pose);
        String errorMessage = hitboxDefinitionResult.getErrorMessage().orElse(null);
        HitboxDefinition hitboxDefinition = hitboxDefinitionResult.getHitboxDefinition().orElse(null);

        if (errorMessage != null) {
            logger.severe("Invalid hitbox for %s.%s: %s".formatted(entityType, pose, errorMessage));
            return defaultHitbox;
        }

        if (hitboxDefinition == null) {
            logger.severe("Missing hitbox for %s.%s; falling back to default".formatted(entityType, pose));
            return defaultHitbox;
        }

        return hitboxMapper.map(hitboxDefinition);
    }
}
