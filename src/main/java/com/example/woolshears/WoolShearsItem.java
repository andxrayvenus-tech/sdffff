package com.example.woolshears;

import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.registry.tag.BlockTags;

public class WoolShearsItem extends ShearsItem {
    public WoolShearsItem(Settings settings) {
        super(settings);
    }

    @Override
    public float getMiningSpeedMultiplier(ItemStack stack, BlockState state) {
        if (state.isIn(BlockTags.WOOL)) {
            return 64.0f;
        }
        return super.getMiningSpeedMultiplier(stack, state);
    }
}
