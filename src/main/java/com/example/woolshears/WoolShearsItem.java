package com.example.woolshears;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class WoolShearsItem extends ShearsItem {
    private static final TagKey<Block> MOD_WOOL =
            TagKey.of(RegistryKeys.BLOCK, new Identifier("c", "wool"));

    public WoolShearsItem(Settings settings) {
        super(settings);
    }

    @Override
    public float getMiningSpeedMultiplier(ItemStack stack, BlockState state) {
        if (state.isIn(BlockTags.WOOL) || state.isIn(MOD_WOOL)) {
            return 64.0f;
        }
        return super.getMiningSpeedMultiplier(stack, state);
    }
}
