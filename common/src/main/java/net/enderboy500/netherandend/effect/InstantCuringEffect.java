package net.enderboy500.netherandend.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class InstantCuringEffect extends InstantaneousMobEffect {
    public InstantCuringEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void applyInstantaneousEffect(ServerLevel level, @Nullable Entity source, @Nullable Entity owner, LivingEntity mob, int amplification, double scale) {
        if (owner instanceof LivingEntity livingEntity) removeHarmfulEffects(livingEntity);
        super.applyInstantaneousEffect(level, source, owner, mob, amplification, scale);
    }

    public void removeHarmfulEffects(LivingEntity entity) {
        List<MobEffectInstance> effects = entity.getActiveEffects().stream().toList();
        for (MobEffectInstance effectInstance : effects) {
            if (effectInstance.getEffect().value().getCategory() == MobEffectCategory.HARMFUL) {
                entity.removeEffect(effectInstance.getEffect());
            }
        }
    }
}