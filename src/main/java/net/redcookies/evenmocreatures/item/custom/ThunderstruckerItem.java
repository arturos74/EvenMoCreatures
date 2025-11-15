package net.redcookies.evenmocreatures.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.redcookies.evenmocreatures.block.ModBlocks;


public class ThunderstruckerItem extends Item {
    public ThunderstruckerItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        BlockPos pos = pContext.getClickedPos();
        BlockState oldState = level.getBlockState(pos);

        if(!oldState.is(Blocks.OAK_LOG)) {
            return InteractionResult.PASS; //Does nothing if block is not a log
        }

        if(!level.isClientSide) {
            var axis = oldState.getValue(RotatedPillarBlock.AXIS);

            BlockState newState = ModBlocks.THUNDERSTRUCK_LOG.get()
                    .defaultBlockState()
                    .setValue(RotatedPillarBlock.AXIS, axis);

            level.setBlock(pos, newState, 3); //3 = Update + Notify Neighbors

            Player p = pContext.getPlayer();
            if(p != null) {
                level.playSound(null, pos, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS);
                p.getCooldowns().addCooldown(this, 10); //Half second @20tps
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
