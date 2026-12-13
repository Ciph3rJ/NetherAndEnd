package net.enderboy500.netherandend.content;

import net.enderboy500.netherandend.block.WarpedCakeBlock;
import net.enderboy500.netherandend.block.WarpedCandleCakeBlock;
import net.enderboy500.netherandend.services.Services;
import net.enderboy500.netherandend.services.util.BlockWithItemRegistryHandle;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.ToIntFunction;

public class NeoForgeBlocks {
    public static final BlockWithItemRegistryHandle<Block> WARPED_CAKE = Services.REGISTRY.registerBlockWithItem("warped_cake", properties -> new WarpedCakeBlock(properties.forceSolidOn().strength(0.5F).sound(BlockSoundSets.WOOL).pushReaction(PushReaction.POPPED)));

    public static final BlockWithItemRegistryHandle<Block> WARPED_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.CANDLE, properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_WHITE_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("white_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.white(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_LIGHT_GRAY_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("light_gray_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.lightGray(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_GRAY_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("gray_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.gray(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_BLACK_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("black_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.black(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_BROWN_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("brown_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.brown(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_RED_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("red_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.red(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_ORANGE_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("orange_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.orange(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_YELLOW_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("yellow_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.yellow(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_LIME_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("lime_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.lime(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_GREEN_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("green_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.green(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_CYAN_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("cyan_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.cyan(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_LIGHT_BLUE_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("light_blue_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.lightBlue(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_BLUE_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("blue_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.blue(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_PURPLE_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("purple_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.purple(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_MAGENTA_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("magenta_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.magenta(), properties.lightLevel(litBlockEmission(3))));
    public static final BlockWithItemRegistryHandle<Block> WARPED_PINK_CANDLE_CAKE = Services.REGISTRY.registerBlockWithItem("pink_warped_candle_cake", properties -> new WarpedCandleCakeBlock(Blocks.DYED_CANDLE.pink(), properties.lightLevel(litBlockEmission(3))));

    private static ToIntFunction<BlockState> litBlockEmission(int lightEmission) {
        return (state) -> (Boolean)state.getValue(BlockStateProperties.LIT) ? lightEmission : 0;
    }

    public static void loadBlocks() {}
}
