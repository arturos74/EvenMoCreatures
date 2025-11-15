package net.redcookies.evenmocreatures.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties YATA_MEAT = new FoodProperties.Builder()
            .nutrition(4)
            .saturationMod(0.2f)
            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 50), 0.1f)
            .build();

    public static final FoodProperties COOKED_YATA_MEAT = new FoodProperties.Builder()
            .nutrition(8)
            .saturationMod(0.5f)
            .build();
}
