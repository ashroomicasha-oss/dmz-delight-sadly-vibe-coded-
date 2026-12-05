package com.dmzdelight;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.RegistryObject;

@Mod(DmzDelight.MODID)
public class DmzDelight {
    public static final String MODID = "dmzdelight";

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Durations are in ticks (20 = 1 second).
    private static final FoodProperties DINOSAUR_MEAT_STEW_FOOD = new FoodProperties.Builder()
            .nutrition(14).saturationMod(0.9f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3600, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 200, 0), 1.0f)
            .build();

    private static final FoodProperties RAMEN_FOOD = new FoodProperties.Builder()
            .nutrition(12).saturationMod(0.8f)
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 3600, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0), 1.0f)
            .build();

    private static final FoodProperties DUMPLING_FOOD = new FoodProperties.Builder()
            .nutrition(6).saturationMod(0.7f).fast()
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1200, 0), 1.0f)
            .build();

    private static final FoodProperties TEA_FOOD = new FoodProperties.Builder()
            .nutrition(2).saturationMod(0.4f).alwaysEat()
            .effect(() -> new MobEffectInstance(MobEffects.REGENERATION, 400, 1), 1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 3600, 0), 1.0f)
            .build();

    private static final FoodProperties CANDY_FOOD = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.3f).fast().alwaysEat()
            .effect(() -> new MobEffectInstance(MobEffects.JUMP, 600, 1), 1.0f)
            .build();

    public static final RegistryObject<Item> DINOSAUR_MEAT_STEW = ITEMS.register("dinosaur_meat_stew",
            () -> new ContainerFoodItem(new Item.Properties().food(DINOSAUR_MEAT_STEW_FOOD).stacksTo(16), Items.BOWL));
    public static final RegistryObject<Item> CAPSULE_RAMEN = ITEMS.register("capsule_ramen",
            () -> new ContainerFoodItem(new Item.Properties().food(RAMEN_FOOD).stacksTo(16), Items.BOWL));
    public static final RegistryObject<Item> CHICHI_DUMPLINGS = ITEMS.register("chichi_dumplings",
            () -> new Item(new Item.Properties().food(DUMPLING_FOOD)));
    public static final RegistryObject<Item> NAMEK_TEA = ITEMS.register("namek_tea",
            () -> new ContainerFoodItem(new Item.Properties().food(TEA_FOOD).stacksTo(16), Items.GLASS_BOTTLE) {
                @Override public UseAnim getUseAnimation(ItemStack s) { return UseAnim.DRINK; }
            });
    public static final RegistryObject<Item> MAJIN_CANDY = ITEMS.register("majin_candy",
            () -> new Item(new Item.Properties().food(CANDY_FOOD)));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.dmzdelight"))
                    .icon(() -> new ItemStack(DINOSAUR_MEAT_STEW.get()))
                    .displayItems((params, out) -> ITEMS.getEntries().forEach(i -> out.accept(i.get())))
                    .build());

    public DmzDelight() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(bus);
        TABS.register(bus);
    }
}
