package com.dmzdelight;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Food that hands back a container (bowl, bottle) when eaten. */
public class ContainerFoodItem extends Item {
    private final Item container;

    public ContainerFoodItem(Properties props, Item container) {
        super(props);
        this.container = container;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (entity instanceof Player player && player.getAbilities().instabuild) return result;
        ItemStack back = new ItemStack(container);
        if (result.isEmpty()) return back;
        if (entity instanceof Player player && !player.getInventory().add(back)) {
            player.drop(back, false);
        }
        return result;
    }
}
