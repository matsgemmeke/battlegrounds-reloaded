package nl.matsgemmeke.battlegrounds.item.shoot.launcher;

import nl.matsgemmeke.battlegrounds.item.configuration.spec.ItemSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.effect.ItemEffectSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.particle.ParticleEffectSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.ArrowProjectileSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.FireballProjectileSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.HitscanProjectileSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.projectile.ItemProjectileSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger.BlockImpactTriggerSpec;
import nl.matsgemmeke.battlegrounds.item.configuration.spec.trigger.TriggerSpec;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenter;
import nl.matsgemmeke.battlegrounds.item.display.ItemPresenterFactory;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplate;
import nl.matsgemmeke.battlegrounds.item.display.ItemTemplateFactory;
import nl.matsgemmeke.battlegrounds.item.effect.ItemEffect;
import nl.matsgemmeke.battlegrounds.item.effect.ItemEffectFactory;
import nl.matsgemmeke.battlegrounds.item.mapper.particle.ParticleEffectMapper;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.arrow.ArrowLauncher;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.arrow.ArrowLauncherFactory;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.arrow.ArrowProperties;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.fireball.FireballLauncher;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.fireball.FireballLauncherFactory;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.fireball.FireballProperties;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.hitscan.HitscanLauncher;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.hitscan.HitscanLauncherFactory;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.hitscan.HitscanProperties;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.item.ItemLaunchProperties;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.item.ItemLauncher;
import nl.matsgemmeke.battlegrounds.item.shoot.launcher.item.ItemLauncherFactory;
import nl.matsgemmeke.battlegrounds.item.trigger.TriggerExecutor;
import nl.matsgemmeke.battlegrounds.item.trigger.TriggerExecutorFactory;
import nl.matsgemmeke.battlegrounds.sound.SoundSequence;
import nl.matsgemmeke.battlegrounds.sound.SoundService;
import org.bukkit.Particle;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectileLauncherFactoryTest {

    private static final double VELOCITY = 2.0;
    private static final int PICKUP_DELAY = 100;
    private static final String SOUND_SEQUENCE_ID = "assault-rifle-shoot-1";

    @Mock
    private ArrowLauncherFactory arrowLauncherFactory;
    @Mock
    private FireballLauncherFactory fireballLauncherFactory;
    @Mock
    private HitscanLauncherFactory hitscanLauncherFactory;
    @Mock
    private ItemEffectFactory itemEffectFactory;
    @Mock
    private ItemLauncherFactory itemLauncherFactory;
    @Mock
    private ItemPresenterFactory itemPresenterFactory;
    @Mock
    private ItemTemplateFactory itemTemplateFactory;
    @Spy
    private ParticleEffectMapper particleEffectMapper;
    @Mock
    private SoundService soundService;
    @Mock
    private TriggerExecutorFactory triggerExecutorFactory;
    @InjectMocks
    private ProjectileLauncherFactory projectileLauncherFactory;

    @Test
    @DisplayName("create returns instance of ArrowLauncher")
    void create_arrowLauncher() {
        ArrowLauncher arrowLauncher = mock(ArrowLauncher.class);
        ItemEffect itemEffect = mock(ItemEffect.class);
        ItemEffectSpec itemEffectSpec = mock(ItemEffectSpec.class);
        SoundSequence soundSequence = mock(SoundSequence.class);

        ArrowProjectileSpec projectileSpec = new ArrowProjectileSpec();
        projectileSpec.type = "ARROW";
        projectileSpec.soundSequence = SOUND_SEQUENCE_ID;
        projectileSpec.effect = itemEffectSpec;
        projectileSpec.velocity = VELOCITY;

        when(soundService.getSoundSequence(SOUND_SEQUENCE_ID)).thenReturn(Optional.of(soundSequence));
        when(arrowLauncherFactory.create(any(ArrowProperties.class), eq(itemEffect))).thenReturn(arrowLauncher);
        when(itemEffectFactory.create(itemEffectSpec)).thenReturn(itemEffect);

        ProjectileLauncher createdProjectileLauncher = projectileLauncherFactory.create(projectileSpec);

        assertThat(createdProjectileLauncher).isEqualTo(arrowLauncher);

        ArgumentCaptor<ArrowProperties> arrowPropertiesCaptor = ArgumentCaptor.forClass(ArrowProperties.class);
        verify(arrowLauncherFactory).create(arrowPropertiesCaptor.capture(), eq(itemEffect));

        assertThat(arrowPropertiesCaptor.getValue()).satisfies(properties -> {
            assertThat(properties.soundSequence()).isEqualTo(soundSequence);
            assertThat(properties.velocity()).isEqualTo(VELOCITY);
        });
    }

    @Test
    @DisplayName("create returns instance of FireballLauncher")
    void create_fireballLauncher() {
        FireballLauncher fireballLauncher = mock(FireballLauncher.class);
        ItemEffect itemEffect = mock(ItemEffect.class);
        ItemEffectSpec itemEffectSpec = mock(ItemEffectSpec.class);
        SoundSequence soundSequence = mock(SoundSequence.class);
        ParticleEffectSpec trajectoryParticleEffectSpec = this.createTrajectoryParticleEffectSpec();

        FireballProjectileSpec projectileSpec = new FireballProjectileSpec();
        projectileSpec.type = "FIREBALL";
        projectileSpec.soundSequence = SOUND_SEQUENCE_ID;
        projectileSpec.velocity = VELOCITY;
        projectileSpec.effect = itemEffectSpec;
        projectileSpec.trajectoryParticleEffect = trajectoryParticleEffectSpec;

        when(soundService.getSoundSequence(SOUND_SEQUENCE_ID)).thenReturn(Optional.of(soundSequence));
        when(fireballLauncherFactory.create(any(FireballProperties.class), eq(itemEffect))).thenReturn(fireballLauncher);
        when(itemEffectFactory.create(itemEffectSpec)).thenReturn(itemEffect);

        ProjectileLauncher createdProjectileLauncher = projectileLauncherFactory.create(projectileSpec);

        ArgumentCaptor<FireballProperties> fireballPropertiesCaptor = ArgumentCaptor.forClass(FireballProperties.class);
        verify(fireballLauncherFactory).create(fireballPropertiesCaptor.capture(), eq(itemEffect));

        assertThat(fireballPropertiesCaptor.getValue()).satisfies(properties -> {
            assertThat(properties.soundSequence()).isEqualTo(soundSequence);
            assertThat(properties.trajectoryParticleEffect()).satisfies(particleEffect -> {
                assertThat(particleEffect.particle()).isEqualTo(Particle.FLAME);
                assertThat(particleEffect.count()).isEqualTo(1);
                assertThat(particleEffect.offsetX()).isEqualTo(0.1);
                assertThat(particleEffect.offsetY()).isEqualTo(0.2);
                assertThat(particleEffect.offsetZ()).isEqualTo(0.3);
                assertThat(particleEffect.extra()).isEqualTo(0.0);
            });
            assertThat(properties.velocity()).isEqualTo(VELOCITY);
        });

        assertThat(createdProjectileLauncher).isEqualTo(fireballLauncher);
    }
    
    @Test
    @DisplayName("create returns instance of HitscanLauncher")
    void create_hitscanLauncher() {
        HitscanLauncher hitscanLauncher = mock(HitscanLauncher.class);
        ItemEffect itemEffect = mock(ItemEffect.class);
        ItemEffectSpec itemEffectSpec = mock(ItemEffectSpec.class);
        SoundSequence soundSequence = mock(SoundSequence.class);
        ParticleEffectSpec trajectoryParticleEffectSpec = this.createTrajectoryParticleEffectSpec();

        HitscanProjectileSpec projectileSpec = new HitscanProjectileSpec();
        projectileSpec.type = "HITSCAN";
        projectileSpec.soundSequence = SOUND_SEQUENCE_ID;
        projectileSpec.effect = itemEffectSpec;
        projectileSpec.trajectoryParticleEffect = trajectoryParticleEffectSpec;

        when(soundService.getSoundSequence(SOUND_SEQUENCE_ID)).thenReturn(Optional.of(soundSequence));
        when(hitscanLauncherFactory.create(any(HitscanProperties.class), eq(itemEffect))).thenReturn(hitscanLauncher);
        when(itemEffectFactory.create(itemEffectSpec)).thenReturn(itemEffect);

        ProjectileLauncher createdProjectileLauncher = projectileLauncherFactory.create(projectileSpec);

        ArgumentCaptor<HitscanProperties> hitscanPropertiesCaptor = ArgumentCaptor.forClass(HitscanProperties.class);
        verify(hitscanLauncherFactory).create(hitscanPropertiesCaptor.capture(), eq(itemEffect));

        assertThat(hitscanPropertiesCaptor.getValue()).satisfies(properties -> {
            assertThat(properties.soundSequence()).isEqualTo(soundSequence);
            assertThat(properties.trajectoryParticleEffect()).satisfies(particleEffect -> {
                assertThat(particleEffect.particle()).isEqualTo(Particle.FLAME);
                assertThat(particleEffect.count()).isEqualTo(1);
                assertThat(particleEffect.offsetX()).isEqualTo(0.1);
                assertThat(particleEffect.offsetY()).isEqualTo(0.2);
                assertThat(particleEffect.offsetZ()).isEqualTo(0.3);
                assertThat(particleEffect.extra()).isEqualTo(0.0);
            });
        });

        assertThat(createdProjectileLauncher).isEqualTo(hitscanLauncher);
    }

    @Test
    @DisplayName("create returns instance of ItemLauncher")
    void create_itemLauncher() {
        ItemEffect itemEffect = mock(ItemEffect.class);
        ItemEffectSpec itemEffectSpec = mock(ItemEffectSpec.class);
        ItemLauncher itemLauncher = mock(ItemLauncher.class);
        ItemTemplate itemTemplate = mock(ItemTemplate.class);
        ItemPresenter itemPresenter = mock(ItemPresenter.class);
        SoundSequence soundSequence = mock(SoundSequence.class);
        TriggerExecutor triggerExecutor = mock(TriggerExecutor.class);
        TriggerSpec triggerSpec = this.createTriggerSpec();
        ItemSpec itemSpec = this.createItemSpec();

        ItemProjectileSpec projectileSpec = new ItemProjectileSpec();
        projectileSpec.type = "ITEM";
        projectileSpec.soundSequence = SOUND_SEQUENCE_ID;
        projectileSpec.effect = itemEffectSpec;
        projectileSpec.triggers = Map.of("impact", triggerSpec);
        projectileSpec.item = itemSpec;
        projectileSpec.velocity = VELOCITY;
        projectileSpec.pickupDelay = PICKUP_DELAY;

        when(itemEffectFactory.create(itemEffectSpec)).thenReturn(itemEffect);
        when(itemLauncherFactory.create(any(ItemLaunchProperties.class), eq(itemEffect))).thenReturn(itemLauncher);
        when(itemTemplateFactory.create(itemSpec)).thenReturn(itemTemplate);
        when(itemPresenterFactory.create(itemTemplate)).thenReturn(itemPresenter);
        when(soundService.getSoundSequence(SOUND_SEQUENCE_ID)).thenReturn(Optional.of(soundSequence));
        when(triggerExecutorFactory.create(projectileSpec.triggers.get("impact"))).thenReturn(triggerExecutor);

        ProjectileLauncher createdProjectileLauncher = projectileLauncherFactory.create(projectileSpec);

        ArgumentCaptor<ItemLaunchProperties> propertiesCaptor = ArgumentCaptor.forClass(ItemLaunchProperties.class);
        verify(itemLauncherFactory).create(propertiesCaptor.capture(), eq(itemEffect));

        assertThat(propertiesCaptor.getValue()).satisfies(properties -> {
            assertThat(properties.itemPresenter()).isEqualTo(itemPresenter);
            assertThat(properties.soundSequence()).isEqualTo(soundSequence);
            assertThat(properties.velocity()).isEqualTo(VELOCITY);
        });

        assertThat(createdProjectileLauncher).isEqualTo(itemLauncher);

        verify(itemLauncher).addTriggerExecutor(triggerExecutor);
    }

    private ItemSpec createItemSpec() {
        ItemSpec itemSpec = new ItemSpec();
        itemSpec.material = "STICK";
        itemSpec.damage = 1;
        return itemSpec;
    }

    private ParticleEffectSpec createTrajectoryParticleEffectSpec() {
        ParticleEffectSpec trajectoryParticleEffectSpec = new ParticleEffectSpec();
        trajectoryParticleEffectSpec.particle = "FLAME";
        trajectoryParticleEffectSpec.count = 1;
        trajectoryParticleEffectSpec.offsetX = 0.1;
        trajectoryParticleEffectSpec.offsetY = 0.2;
        trajectoryParticleEffectSpec.offsetZ = 0.3;
        trajectoryParticleEffectSpec.extra = 0.0;
        return trajectoryParticleEffectSpec;
    }

    private TriggerSpec createTriggerSpec() {
        BlockImpactTriggerSpec triggerSpec = new BlockImpactTriggerSpec();
        triggerSpec.type = "BLOCK_IMPACT";
        triggerSpec.delay = 5L;
        triggerSpec.interval = 1L;
        return triggerSpec;
    }
}
