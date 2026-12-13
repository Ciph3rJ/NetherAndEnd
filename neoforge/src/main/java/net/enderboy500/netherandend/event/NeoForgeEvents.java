package net.enderboy500.netherandend.event;

import net.enderboy500.netherandend.Constants;
import net.enderboy500.netherandend.NetherAndEndNeoForge;
import net.enderboy500.netherandend.content.NetherAndEndBlocks;
import net.enderboy500.netherandend.event.dispenser.ShulkerPearlDispenseBehavior;
import net.enderboy500.netherandend.event.dispenser.WitheredBoneMealDispenseBehavior;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class NeoForgeEvents {
    public static void registerDispenserBehaviors(RegisterEvent event) {
        NetherAndEndNeoForge.registerDispenseBehavior(event, Constants.id("kill_plants"), WitheredBoneMealDispenseBehavior.CODEC);
        NetherAndEndNeoForge.registerDispenseBehavior(event, Constants.id("shulker_bullet"), ShulkerPearlDispenseBehavior.CODEC);
    }

    public static void addBuiltInPacks(AddPackFindersEvent event) {
        event.addPackFinders(Constants.id("resourcepacks/glowing_ores"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.glowing_ores.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/ore_borders"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.ore_borders.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/glowing_ore_borders"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.glowing_ore_borders.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/alternate_cracked_bedrock"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.alternate_cracked_bedrock.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/bare_bones"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.bare_bones.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/bare_bones_glowing_ores"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.bare_bones_glowing_ores.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
        event.addPackFinders(Constants.id("resourcepacks/legacy_chorus_blocks"), PackType.CLIENT_RESOURCES, Component.translatable("resourcePack.netherandend.legacy_chorus_blocks.name"), PackSource.BUILT_IN, false, Pack.Position.TOP);
    }

    public static void onBlockEntityTypeAddBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityTypes.SHELF, NetherAndEndBlocks.CHORUS_SHELF.block().get());
    }
}
