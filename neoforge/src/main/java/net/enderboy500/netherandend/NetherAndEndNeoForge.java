package net.enderboy500.netherandend;

import com.mojang.serialization.MapCodec;
import net.enderboy500.netherandend.config.NetherAndEndConfig;
import net.enderboy500.netherandend.content.*;
import net.enderboy500.netherandend.projectile.DragonChargeProjectileEntity;
import net.enderboy500.netherandend.services.NeoForgeRegistryHelperService;
import net.enderboy500.netherandend.event.NeoForgeEvents;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class NetherAndEndNeoForge {
    public static ModContainer container;

    public static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister.createParticleProviders(Constants.MOD_ID);
    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Constants.MOD_ID);
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, Constants.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, ParticleType<SimpleParticleType>> PERDURANS = PARTICLE_TYPES.register("perdurans", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, ParticleType<SimpleParticleType>> STERBEN = PARTICLE_TYPES.register("sterben", () -> new SimpleParticleType(false));
    public static final DeferredHolder<ParticleType<?>, ParticleType<SimpleParticleType>> INVERTED_EYE = PARTICLE_TYPES.register("inverted_eye", () -> new SimpleParticleType(false));

    public static final DeferredHolder<EntityType<?>, EntityType<DragonChargeProjectileEntity>> DRAGON_CHARGE_HOLDER = DeferredRegister.createEntities(Constants.MOD_ID).register("dragon_charge", () ->
            EntityType.Builder.of(DragonChargeProjectileEntity::new, MobCategory.MISC)
            .sized(0.3125F, 0.3125F)
            .eyeHeight(0.0F)
            .clientTrackingRange(10).build(ResourceKey.create(Registries.ENTITY_TYPE, Constants.id("dragon_charge"))));

    public NetherAndEndNeoForge(IEventBus eventBus, ModContainer container) {
        Constants.LOG.info("Initializing Nether & End");

        NetherAndEndNeoForge.container = container;

        PARTICLE_TYPES.register(eventBus);
        PARTICLE_PROVIDERS.register(eventBus);
        ENTITY_RENDERERS.register(eventBus);

        PARTICLE_PROVIDERS.registerSpriteRegistration(NetherAndEndNeoForge.PERDURANS, SpellParticle.Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(NetherAndEndNeoForge.STERBEN, SpellParticle.Provider::new);
        PARTICLE_PROVIDERS.registerSpriteRegistration(NetherAndEndNeoForge.INVERTED_EYE, SpellParticle.Provider::new);

        ENTITY_RENDERERS.registerRenderer(DRAGON_CHARGE_HOLDER, ThrownItemRenderer::new);

        NetherAndEndCommon.init();

        NeoForgeRegistryHelperService.register(eventBus);

        NeoForgeBlocks.loadBlocks();
        NeoForgePotions.loadPotions(eventBus);
        NeoForgeMobEffects.loadEffects(eventBus);
        NeoForgeCreativeModeTab.loadCreativeModeTab(eventBus);

        eventBus.addListener(NeoForgeCreativeModeTabModifier::modifyBuildingBlocksCreativeModeTab);
        eventBus.addListener(NeoForgeCreativeModeTabModifier::modifyNaturalBlockCreativeModeTab);
        eventBus.addListener(NeoForgeCreativeModeTabModifier::modifyIngredientsCreativeModeTab);
        eventBus.addListener(NeoForgeEvents::addBuiltInPacks);
        eventBus.addListener(NeoForgeEvents::onBlockEntityTypeAddBlocks);
        eventBus.addListener(NeoForgeEvents::registerDispenserBehaviors);

//        container.registerConfig(ModConfig.Type.CLIENT, NetherAndEndConfig.SPEC);
//        FMLConfig.updateConfig(FMLConfig.ConfigValue.DISABLE_CONFIG_WATCHER, true);
//        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        Constants.LOG.info("Finished Initializing Nether & End");
    }

    public static <T extends DispenseBehavior> void registerDispenseBehavior(RegisterEvent event, Identifier id, MapCodec<T> codec) {
        event.register(Registries.DISPENSE_BEHAVIOR_TYPE, id, () -> codec);
    }
}