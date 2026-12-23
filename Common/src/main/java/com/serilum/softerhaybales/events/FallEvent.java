package com.serilum.softerhaybales.events;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class FallEvent {
	public static int onFall(Level level, Entity entity, float f, float g) {
		if (level.isClientSide) {
			return 1;
		}
		
		if (!(entity instanceof Player)) {
			return 1;
		}
		
		BlockPos blockBelowPos = entity.getOnPos().atY(Mth.floor(entity.getY() - 0.5));
		Block block = level.getBlockState(blockBelowPos).getBlock();
		if (block.equals(Blocks.HAY_BLOCK)) {
			return 0;
		}
		
		return 1;
	}
}
