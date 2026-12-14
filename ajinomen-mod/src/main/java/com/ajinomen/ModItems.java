package com.ajinomen;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AjinomenMod.MOD_ID);

    // ---------- Ingredientes ----------
    public static final RegistryObject<Item> HARINA = simple("harina");
    public static final RegistryObject<Item> FIDEOS_CRUDOS = simple("fideos_crudos");
    public static final RegistryObject<Item> FIDEOS_FRITOS = simple("fideos_fritos");
    public static final RegistryObject<Item> SAZONADOR = simple("sazonador");

    // ---------- Sobres de sabor ----------
    public static final RegistryObject<Item> SOBRE_POLLO = simple("sobre_pollo");
    public static final RegistryObject<Item> SOBRE_CARNE = simple("sobre_carne");
    public static final RegistryObject<Item> SOBRE_ORIENTAL = simple("sobre_oriental");
    public static final RegistryObject<Item> SOBRE_PICANTE = simple("sobre_picante");
    public static final RegistryObject<Item> SOBRE_CAMARON = simple("sobre_camaron");

    // ---------- Sopas (con efectos) ----------
    public static final RegistryObject<Item> AJINOMEN_POLLO = soup("ajinomen_pollo", 9, 0.8f, false,
            () -> List.of(
                    fx(MobEffects.REGENERATION, 10, 1),
                    fx(MobEffects.ABSORPTION, 60, 0)));

    public static final RegistryObject<Item> AJINOMEN_CARNE = soup("ajinomen_carne", 10, 0.9f, false,
            () -> List.of(
                    fx(MobEffects.DAMAGE_BOOST, 90, 0),
                    fx(MobEffects.DAMAGE_RESISTANCE, 60, 0)));

    public static final RegistryObject<Item> AJINOMEN_ORIENTAL = soup("ajinomen_oriental", 9, 0.8f, false,
            () -> List.of(
                    fx(MobEffects.MOVEMENT_SPEED, 90, 1),
                    fx(MobEffects.DIG_SPEED, 90, 0)));

    public static final RegistryObject<Item> AJINOMEN_PICANTE = soup("ajinomen_picante", 9, 0.8f, false,
            () -> List.of(
                    fx(MobEffects.DAMAGE_BOOST, 45, 1),
                    fx(MobEffects.FIRE_RESISTANCE, 120, 0)));

    public static final RegistryObject<Item> AJINOMEN_CAMARON = soup("ajinomen_camaron", 8, 0.8f, false,
            () -> List.of(
                    fx(MobEffects.WATER_BREATHING, 180, 0),
                    fx(MobEffects.DOLPHINS_GRACE, 120, 0),
                    fx(MobEffects.NIGHT_VISION, 120, 0)));

    public static final RegistryObject<Item> SUPER_AJINOMEN = soup("super_ajinomen", 20, 1.2f, true,
            () -> List.of(
                    fx(MobEffects.DAMAGE_BOOST, 180, 1),
                    fx(MobEffects.MOVEMENT_SPEED, 180, 1),
                    fx(MobEffects.DIG_SPEED, 180, 0),
                    fx(MobEffects.DAMAGE_RESISTANCE, 180, 0),
                    fx(MobEffects.JUMP, 180, 1),
                    fx(MobEffects.REGENERATION, 20, 1),
                    fx(MobEffects.ABSORPTION, 120, 1),
                    fx(MobEffects.NIGHT_VISION, 180, 0)));

    // ---------- Helpers ----------
    private static MobEffectInstance fx(MobEffect effect, int seconds, int amplifier) {
        return new MobEffectInstance(effect, seconds * 20, amplifier);
    }

    private static RegistryObject<Item> simple(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static RegistryObject<Item> soup(String name, int nutrition, float saturation, boolean special,
                                             Supplier<List<MobEffectInstance>> effects) {
        return ITEMS.register(name, () -> {
            FoodProperties.Builder food = new FoodProperties.Builder()
                    .nutrition(nutrition)
                    .saturationMod(saturation)
                    .alwaysEat();
            for (MobEffectInstance e : effects.get()) {
                food.effect(() -> e, 1.0f);
            }
            Item.Properties props = new Item.Properties().stacksTo(1).food(food.build());
            if (special) {
                props.rarity(Rarity.EPIC);
                return new BowlFoodItem(props) {
                    @Override
                    public boolean isFoil(ItemStack stack) {
                        return true;
                    }
                };
            }
            return new BowlFoodItem(props);
        });
    }
}
