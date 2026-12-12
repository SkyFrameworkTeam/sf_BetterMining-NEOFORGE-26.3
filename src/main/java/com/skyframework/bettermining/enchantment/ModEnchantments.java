package com.skyframework.bettermining.enchantment;

import com.skyframework.bettermining.BetterMiningMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;

/**
 * Data-driven enchantments: data/bettermining_sf/enchantment/*.json (written by datagen up to 1.21.1, maintained by
 * hand since the 26.3 port). They carry no effect components; their behaviour lives in
 * {@link com.skyframework.bettermining.enchantment.veinminer.VeinMiner} and
 * {@link com.skyframework.bettermining.enchantment.smeltingtouch.SmeltingTouchModifier}.
 *
 * <p>Costs and weights follow vanilla Fortune (rare: weight 2, anvil cost 4, min 15 + 9/level, max 65 + 9/level).
 */
public final class ModEnchantments {
    public static final ResourceKey<Enchantment> VEIN_MINER = key("vein_miner");
    public static final ResourceKey<Enchantment> SMELTING_TOUCH = key("smelting_touch");

    /** Level of the enchantment on the stack, honouring NeoForge's enchantment-level hooks. 0 if absent. */
    public static int getLevel(Level level, ResourceKey<Enchantment> key, ItemStack stack) {
        if (stack.isEmpty()) {
            return 0;
        }
        return level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .get(key)
                .map(holder -> stack.getEnchantmentLevel((Holder<Enchantment>) holder))
                .orElse(0);
    }

    private static ResourceKey<Enchantment> key(String path) {
        return ResourceKey.create(Registries.ENCHANTMENT, BetterMiningMod.id(path));
    }

    private ModEnchantments() {
    }
}
