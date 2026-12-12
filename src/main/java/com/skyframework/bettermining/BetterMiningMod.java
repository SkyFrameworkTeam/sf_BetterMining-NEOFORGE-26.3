package com.skyframework.bettermining;

import com.mojang.logging.LogUtils;
import com.skyframework.bettermining.enchantment.smeltingtouch.SmeltingTouchModifier;
import com.skyframework.bettermining.enchantment.veinminer.VeinMiner;
import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.slf4j.Logger;

@Mod(BetterMiningMod.MOD_ID)
public final class BetterMiningMod {
    public static final String MOD_ID = "bettermining_sf";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, MOD_ID);
    public static final Supplier<MapCodec<SmeltingTouchModifier>> SMELTING_TOUCH_MODIFIER =
            LOOT_MODIFIERS.register("smelting_touch", () -> SmeltingTouchModifier.CODEC);

    public BetterMiningMod(IEventBus modBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.LOCAL, BetterMiningConfig.SPEC);

        LOOT_MODIFIERS.register(modBus);
        NeoForge.EVENT_BUS.register(VeinMiner.class);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
