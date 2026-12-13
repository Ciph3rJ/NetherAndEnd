package net.enderboy500.netherandend.effect;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class InstantWarpingEffect extends InstantaneousMobEffect {
    public InstantWarpingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
    @Override
    public void applyInstantaneousEffect(ServerLevel level, @Nullable Entity source, @Nullable Entity owner, LivingEntity mob, int amplification, double scale) {
        Level world = owner.level();
        if (!world.isClientSide() && owner instanceof LivingEntity livingEntity) {
            for (int i = 0; i < 16; i++) {
                double d = livingEntity.getX() + (livingEntity.getRandom().nextDouble() - 0.5) * 16.0;
                double e = Mth.clamp(
                        livingEntity.getY() + (double)(livingEntity.getRandom().nextInt(16) - 8),
                        world.getMinY(),
                        world.getMinY() + ((ServerLevel)world).getLogicalHeight() - 1
                );
                double f = livingEntity.getZ() + (livingEntity.getRandom().nextDouble() - 0.5) * 16.0;
                if (livingEntity.isPassenger()) {
                    livingEntity.stopRiding();
                }

                Vec3 vec3d = livingEntity.position();
                if (livingEntity.randomTeleport(d, e, f, true)) {
                    world.gameEvent(GameEvent.TELEPORT, vec3d, GameEvent.Context.of(livingEntity));
                    SoundSource soundCategory;
                    SoundEvent soundEvent;
                    soundEvent = SoundEvents.ENDERMAN_TELEPORT;
                    soundCategory = SoundSource.PLAYERS;

                    world.playSound(null, livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), soundEvent, soundCategory);
                    livingEntity.resetFallDistance();
                    break;
                }
            }

            if (livingEntity instanceof Player playerEntity) {
                playerEntity.resetCurrentImpulseContext();
            }
        }
        super.applyInstantaneousEffect(level, source, owner, mob, amplification, scale);
    }

    @Override
    public void onEffectStarted(LivingEntity entity, int amplifier) {
        super.onEffectAdded(entity, amplifier);
    }

    @Override
    public boolean applyEffectTick(ServerLevel world, LivingEntity entity, int amplifier) {
        return super.applyEffectTick(world, entity, amplifier);
    }
}
