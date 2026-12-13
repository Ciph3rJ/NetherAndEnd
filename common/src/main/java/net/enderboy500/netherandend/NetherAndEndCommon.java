package net.enderboy500.netherandend;

import net.enderboy500.netherandend.content.NetherAndEndBlocks;
import net.enderboy500.netherandend.content.NetherAndEndEntities;
import net.enderboy500.netherandend.content.NetherAndEndItems;
import net.enderboy500.netherandend.event.NetherAndEndUtils;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;

import java.util.List;

public class NetherAndEndCommon {
    public static final ResourceKey<List<DispenseBehavior>> DRAGON_CHARGE = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Constants.id("dragon_charge"));
    public static final ResourceKey<List<DispenseBehavior>> SHULKER_SHELL = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Constants.id("shulker_shell"));
    public static final ResourceKey<List<DispenseBehavior>> WITHERED_BONE_MEAL = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Constants.id("withered_bone_meal"));

    public static void init() {
        // TODO: Fix Icons not working

        // DONE: Added Crimson Stew
        // DONE: Added Sterben and Perdurans effects
        // DONE: Added 3 new particles
        // DONE: Inverted Vison now has a custom particle
        // DONE: Changed textures of: all strider meats, all chorus blocks except for chorus block, warped stew, and hardened shulker pearl
        // DONE: Fixed Inconsistencies in shulker pearl
        // DONE: Withered Bone Meal now decays bushes and sapling to dead bushes and mangrove propagules now get destroyed

        NetherAndEndBlocks.loadBlocks();
        NetherAndEndItems.loadItems();
        NetherAndEndEntities.loadEntities();

        NetherAndEndUtils.loadUtils();
    }
}