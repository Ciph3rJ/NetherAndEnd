package net.enderboy500.netherandend.event;

import net.enderboy500.netherandend.event.component.NetherAndEndConsumableComponents;
import net.enderboy500.netherandend.event.component.NetherAndEndFoodComponents;
import net.enderboy500.netherandend.event.type.NetherAndEndWoodTypes;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class NetherAndEndUtils {
    public static void loadUtils() {
        NetherAndEndFoodComponents.loadFoodComponents();
        NetherAndEndConsumableComponents.loadConsumableComponents();

        NetherAndEndWoodTypes.loadWoodTypes();

        NetherAndEndTags.loadTags();
    }

    public static SpriteIconButton makeButton(String translationKey, String narrationTranslationKey, Identifier iconPath, int width, Button.OnPress onPress, boolean iconOnly) {
        SpriteIconButton button = SpriteIconButton.builder(Component.translatable(translationKey), onPress, iconOnly).width(width).sprite(iconPath, 15, 15).createNarration((var0) -> Component.translatable(narrationTranslationKey)).build();
        button.setTooltip(Tooltip.create(Component.translatable(translationKey)));
        return button;
    }
}