package net.greenjab.nekomasfixed.registry.entity;

import net.greenjab.nekomasfixed.registry.block.enums.HollowLogType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public final class TermiteChewEffects {

    private static final int CHIP_INTERVAL_TICKS = 3;
    private static final int FINISH_CHIP_COUNT = 12;
    private static final int DEPOSIT_CHIP_COUNT = 6;

    private TermiteChewEffects() {
    }

    public static void clientTick(Termite termite) {
        Level level = termite.level();
        if (!level.isClientSide()
                || !termite.isChewing()
                || termite.tickCount % CHIP_INTERVAL_TICKS != 0) {
            return;
        }

        BlockPos logPos = termite.getChewTarget().orElse(null);
        if (logPos == null || !level.isLoaded(logPos)) {
            return;
        }

        BlockState logState = level.getBlockState(logPos);
        if (!HollowLogType.hasHollowVariant(logState)) {
            return;
        }

        double centerX = logPos.getX() + 0.5D;
        double centerZ = logPos.getZ() + 0.5D;
        double deltaX = termite.getX() - centerX;
        double deltaZ = termite.getZ() - centerZ;

        double normalX = 0.0D;
        double normalZ = 0.0D;
        if (Math.abs(deltaX) >= Math.abs(deltaZ)) {
            normalX = deltaX < 0.0D ? -1.0D : 1.0D;
        } else {
            normalZ = deltaZ < 0.0D ? -1.0D : 1.0D;
        }

        double tangentX = -normalZ;
        double tangentZ = normalX;

        RandomSource random = level.getRandom();

        double tangentOffset = (random.nextDouble() - 0.5D) * 0.20D;
        double chipY = Mth.clamp(
                termite.getY() + 0.25D,
                logPos.getY() + 0.18D,
                logPos.getY() + 0.82D
        ) + (random.nextDouble() - 0.5D) * 0.12D;
        double chipX = centerX + normalX * 0.505D + tangentX * tangentOffset;
        double chipZ = centerZ + normalZ * 0.505D + tangentZ * tangentOffset;

        double outwardSpeed = 0.020D + random.nextDouble() * 0.015D;
        double tangentSpeed = (random.nextDouble() - 0.5D) * 0.030D;
        double upwardSpeed = 0.015D + random.nextDouble() * 0.025D;

        level.addParticle(
                new BlockParticleOption(ParticleTypes.BLOCK, logState).setPos(logPos),
                chipX,
                chipY,
                chipZ,
                normalX * outwardSpeed + tangentX * tangentSpeed,
                upwardSpeed,
                normalZ * outwardSpeed + tangentZ * tangentSpeed
        );
    }

    public static void onChewFinished(ServerLevel level, BlockPos pos, BlockState oldLogState) {
        level.sendParticles(
                new BlockParticleOption(ParticleTypes.BLOCK, oldLogState).setPos(pos),
                pos.getX() + 0.5D,
                pos.getY() + 0.35D,
                pos.getZ() + 0.5D,
                FINISH_CHIP_COUNT,
                0.35D,
                0.30D,
                0.35D,
                0.08D
        );
    }

    public static void onDeposit(ServerLevel level, BlockPos hivePos, BlockState hiveState) {
        level.sendParticles(
                new BlockParticleOption(ParticleTypes.BLOCK, hiveState).setPos(hivePos),
                hivePos.getX() + 0.5D,
                hivePos.getY() + 1.05D,
                hivePos.getZ() + 0.5D,
                DEPOSIT_CHIP_COUNT,
                0.25D,
                0.10D,
                0.25D,
                0.03D
        );
    }
}
