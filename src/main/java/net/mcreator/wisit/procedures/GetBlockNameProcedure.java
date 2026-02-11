package net.mcreator.wisit.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.wisit.WisitMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class GetBlockNameProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity().level(), event.getEntity());
	}

	public static void execute(LevelAccessor world, Entity entity) {
		execute(null, world, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		double lookX = 0;
		double lookY = 0;
		double lookZ = 0;
		double blockX = 0;
		double blockY = 0;
		double blockZ = 0;
		double distance = 0;
		BlockState targetBlock = Blocks.AIR.defaultBlockState();
		Vec3 LookPosition = Vec3.ZERO;
		WisitMod.LOGGER.info(entity);
		lookX = (Vec3.atLowerCornerOf(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos())).x();
		lookY = (Vec3.atLowerCornerOf(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos())).y();
		lookZ = (Vec3.atLowerCornerOf(entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.VISUAL, ClipContext.Fluid.NONE, entity)).getBlockPos())).z();
		blockX = Math.floor(lookX);
		blockY = Math.floor(lookY);
		blockZ = Math.floor(lookZ);
		WisitMod.LOGGER.info(blockX);
		WisitMod.LOGGER.info(blockY);
		WisitMod.LOGGER.info(blockZ);
		WisitMod.LOGGER
				.info(BuiltInRegistries.BLOCK.getValue(ResourceLocation.parse(((BuiltInRegistries.BLOCK.getKey((world.getBlockState(BlockPos.containing(blockX, blockY, blockZ))).getBlock()).toString())).toLowerCase(java.util.Locale.ENGLISH))));
	}
}