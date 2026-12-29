package net.langball.coffee.compat.jade;

import net.langball.coffee.CoffeeWork;
import net.langball.coffee.block.FourStageCropBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.theme.IThemeHelper;

enum BushGrowthProvider implements IBlockComponentProvider {
    INSTANCE;

    private static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(CoffeeWork.MODID, "bush_growth");

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        if (!(accessor.getBlock() instanceof FourStageCropBlock bush)) {
            return;
        }
        float progress = bush.getAge(accessor.getBlockState()) / (float) bush.getMaxAge();
        Component value = progress < 1.0F
                ? IThemeHelper.get().info(String.format("%.0f%%", progress * 100.0F))
                : IThemeHelper.get().success(Component.translatable("tooltip.jade.crop_mature"));
        tooltip.add(Component.translatable("tooltip.jade.crop_growth", value), UID);
    }

    @Override
    public ResourceLocation getUid() {
        return UID;
    }
}
