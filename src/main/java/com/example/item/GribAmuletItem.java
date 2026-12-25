package com.example.item;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class GribAmuletItem extends Item {

    public GribAmuletItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();

        BlockState clickedBlock = level.getBlockState(pos);
        boolean canPlace = clickedBlock.is(Blocks.MYCELIUM)
                || clickedBlock.is(Blocks.GRASS_BLOCK)
                || clickedBlock.is(Blocks.DIRT);

        BlockPos placePos = pos.above();
        boolean hasSpace = level.getBlockState(placePos).isAir();

        if (!canPlace || !hasSpace) {
            return InteractionResult.PASS;
        }

        if (level.isClientSide()) {
            if (player != null) {
                player.swing(InteractionHand.MAIN_HAND);
            }
            return InteractionResult.SUCCESS;
        }

        // 50/50: коричневый или красный гриб
        if (level.getRandom().nextBoolean()) {
            level.setBlockAndUpdate(placePos, Blocks.BROWN_MUSHROOM.defaultBlockState());
        } else {
            level.setBlockAndUpdate(placePos, Blocks.RED_MUSHROOM.defaultBlockState());
        }

        level.playSound(null, placePos, SoundEvents.GRASS_PLACE, SoundSource.PLAYERS, 1.0F, 1.0F);

        return InteractionResult.SUCCESS;
    }
}