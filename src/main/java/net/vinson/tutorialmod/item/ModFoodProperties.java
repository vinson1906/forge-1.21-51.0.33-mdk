package net.vinson.tutorialmod.item;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {

    public static final FoodProperties WHITE_ONION =
            new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.25f)
                    .effect(
                            new MobEffectInstance(
                                    MobEffects.INVISIBILITY,
                                    400,
                                    0
                            ),
                            1.0f
                    )
                    .build();

    public static final FoodProperties ICHIRAKU_RAMEN =
            new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationModifier(0.50f)
                    .effect(
                            new MobEffectInstance(
                                    MobEffects.DAMAGE_BOOST,
                                    400,
                                    0
                            ),
                            1.0f
                    ).build();
}