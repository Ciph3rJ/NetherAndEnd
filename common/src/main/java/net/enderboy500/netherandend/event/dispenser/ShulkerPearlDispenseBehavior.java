package net.enderboy500.netherandend.event.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class ShulkerPearlDispenseBehavior implements DispenseBehavior {
    public static final ShulkerPearlDispenseBehavior INSTANCE = new ShulkerPearlDispenseBehavior();
    public static final MapCodec<ShulkerPearlDispenseBehavior> CODEC = MapCodec.unit(ShulkerPearlDispenseBehavior::new);

    public ShulkerPearlDispenseBehavior() {}

    public DispenseResult execute(BlockSource blockSource, ItemStack itemStack) {
        ServerLevel serverLevel = blockSource.level();
        Direction direction = blockSource.state().getValue(DispenserBlock.FACING);
        AABB box = new AABB(blockSource.pos()).inflate(8);
        List<LivingEntity> livingEntitys = serverLevel.getNearbyEntities(LivingEntity.class, TargetingConditions.DEFAULT, null, box);
        if (!livingEntitys.isEmpty()) {
            ShulkerBullet shulkerBullet = new ShulkerBullet(serverLevel, serverLevel.getRandomPlayer(), livingEntitys.getFirst(), direction.getAxis());
            BlockPos vec3 = blockSource.pos().relative(direction);
            shulkerBullet.snapTo(vec3.getX(), vec3.getY(), vec3.getZ(), direction.toYRot(), direction.toYRot());
            serverLevel.addFreshEntity(shulkerBullet);
            itemStack.shrink(1);
        }
        return DispenseResult.success(itemStack);
    }

    @Override
    public MapCodec<? extends DispenseBehavior> codec() {
        return CODEC;
    }
}
