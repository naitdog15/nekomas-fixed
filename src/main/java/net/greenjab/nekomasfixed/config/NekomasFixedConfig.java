package net.greenjab.nekomasfixed.config;

import net.greenjab.nekomasfixed.screen.config.ModConfigValues;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;

public class NekomasFixedConfig {
	public static final ForgeConfigSpec SPEC;
	private static final ForgeConfigSpec.BooleanValue NETHER_FOOD_ROTTING;
	private static final ForgeConfigSpec.BooleanValue ENABLE_COPPER_BUFF;

	static {
		ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
		builder.push("nether_features");
		NETHER_FOOD_ROTTING = builder
				.comment("All food items except for the golden ones rot in nether over time")
				.define("netherFoodRotting", true);
		builder.pop();
		builder.push("world_features");
		ENABLE_COPPER_BUFF = builder
				.comment("Lightning striking a player with full copper gear would give the player speed")
				.define("enableCopperBuff", true);
		builder.pop();
		SPEC = builder.build();
	}

	public static void onLoad(ModConfigEvent.Loading event) {
		apply();
	}

	public static void onReload(ModConfigEvent.Reloading event) {
		apply();
	}

	private static void apply() {
		ModConfigValues.netherFoodRotting = NETHER_FOOD_ROTTING.get();
		ModConfigValues.enableCopperBuff = ENABLE_COPPER_BUFF.get();
	}
}
