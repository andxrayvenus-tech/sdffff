package com.example.woolshears;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.block.BlockState;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Hand;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WoolShearsItem extends ShearsItem {

    /** Защита от переполнения: максимум блоков шерсти за один клик. */
    private static final int MAX_CHAIN = 2048;

    public WoolShearsItem(Settings settings) {
        super(settings);
    }

    /**
     * postMine вызывается после того, как игрок сломал блок.
     * Если сломан блок шерсти — обрушаем всю связанную шерсть вокруг.
     */
    @Override
    public boolean postMine(ItemStack stack, World world, BlockState state, BlockPos pos, LivingEntity miner) {
        if (!world.isClient && state.isIn(BlockTags.WOOL)) {
            breakConnectedWool(world, pos, stack, miner);
        }
        return super.postMine(stack, world, state, pos, miner);
    }

    private void breakConnectedWool(World world, BlockPos start, ItemStack stack, LivingEntity miner) {
        Deque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        visited.add(start.toImmutable());
        queue.add(start.toImmutable());
        int broken = 0;

        while (!queue.isEmpty() && broken < MAX_CHAIN) {
            BlockPos current = queue.poll();

            // Обходим 26 соседних блоков (куб 3x3x3)
            for (BlockPos neighbor : BlockPos.iterate(current.add(-1, -1, -1), current.add(1, 1, 1))) {
                BlockPos target = neighbor.toImmutable();
                if (visited.add(target)) {
                    BlockState ns = world.getBlockState(target);
                    if (ns.isIn(BlockTags.WOOL)) {
                        queue.add(target);
                    }
                }
            }

            BlockState cs = world.getBlockState(current);
            if (cs.isIn(BlockTags.WOOL)) {
                world.breakBlock(current, true, miner);
                stack.damage(1, miner, e -> e.sendToolBreakStatus(Hand.MAIN_HAND));
                broken++;
            }
        }
    }
}
