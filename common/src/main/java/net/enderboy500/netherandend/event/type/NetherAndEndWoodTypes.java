package net.enderboy500.netherandend.event.type;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.Map;

public class NetherAndEndWoodTypes {
    private static final Map<String, WoodType> VALUES = new Object2ObjectArrayMap();
    public static final WoodType CHORUS = register(new WoodType("chorus", BlockSetType.DEFAULT_WOOD));

    private static WoodType register(WoodType type) {
        VALUES.put(type.name(), type);
        return type;
    }

    public static void loadWoodTypes() {}
}
