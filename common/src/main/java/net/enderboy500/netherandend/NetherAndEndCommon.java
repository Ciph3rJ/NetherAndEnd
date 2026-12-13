package net.enderboy500.netherandend;

import net.enderboy500.netherandend.content.NetherAndEndBlocks;
import net.enderboy500.netherandend.content.NetherAndEndEntities;
import net.enderboy500.netherandend.content.NetherAndEndItems;
import net.enderboy500.netherandend.services.Services;
import net.enderboy500.netherandend.util.NetherAndEndUtils;

public class NetherAndEndCommon {
    public static void init() {
        // FIXED: Hoglin Loot Table
        // FIXED: Burnt Strider Meat not having a recipe and advancement
        // DONE: Make Crumbling Basalt act like Magma Blocks in Sulfur Cubes
        // DONE: Make Chorus Blocks act like Planks in Sulfur Cubes
        // FIXED: Game failing to launch due to an Access Widener Error

        NetherAndEndItems.loadItems();
        NetherAndEndBlocks.loadBlocks();
        NetherAndEndEntities.loadEntities();

        NetherAndEndUtils.loadUtils();
    }
}