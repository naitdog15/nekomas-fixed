package net.greenjab.nekomasfixed.network;

import net.greenjab.nekomasfixed.config.NekomasFixedConfig;

public final class ServerFlags {

    // volatile: the server thread writes these and the client thread reads them
    private static volatile boolean turtleArmourAbilities = true;
    private static volatile boolean offhandAttack = true;
    private static volatile boolean featherKnockback = true;
    private static volatile boolean featherFallingSavesCrops = true;
    private static volatile boolean sickleCombo = true;
    private static volatile boolean spearInteractions = true;
    private static volatile boolean wildfireShieldBlocking = true;
    private static volatile boolean harnesses = true;

    private static volatile boolean fromServer;

    private ServerFlags() {
    }

    public static boolean turtleArmourAbilities() {
        return turtleArmourAbilities;
    }

    public static boolean offhandAttack() {
        return offhandAttack;
    }

    public static boolean featherKnockback() {
        return featherKnockback;
    }

    public static boolean featherFallingSavesCrops() {
        return featherFallingSavesCrops;
    }

    public static boolean sickleCombo() {
        return sickleCombo;
    }

    public static boolean spearInteractions() {
        return spearInteractions;
    }

    public static boolean wildfireShieldBlocking() {
        return wildfireShieldBlocking;
    }

    public static boolean harnesses() {
        return harnesses;
    }

    public static void fromSpec() {
        if (fromServer) {
            return;
        }
        readSpec();
    }

    public static void fromRunningServer() {
        fromServer = false;
        readSpec();
    }

    private static void readSpec() {
        if (!NekomasFixedConfig.SPEC.isLoaded()) {
            return;
        }
        turtleArmourAbilities = NekomasFixedConfig.TURTLE_ARMOUR_ABILITIES.get();
        offhandAttack = NekomasFixedConfig.OFFHAND_ATTACK.get();
        featherKnockback = NekomasFixedConfig.FEATHER_KNOCKBACK.get();
        featherFallingSavesCrops = NekomasFixedConfig.FEATHER_FALLING_SAVES_CROPS.get();
        sickleCombo = NekomasFixedConfig.SICKLE_COMBO.get();
        spearInteractions = NekomasFixedConfig.SPEAR_INTERACTIONS.get();
        wildfireShieldBlocking = NekomasFixedConfig.WILDFIRE_SHIELD_BLOCKING.get();
        harnesses = NekomasFixedConfig.HARNESSES.get();
    }

    public static void fromServer(boolean turtle, boolean offhand, boolean knockback, boolean crops,
                                  boolean combo, boolean spears, boolean shieldBlocking, boolean harnessesFlag) {
        turtleArmourAbilities = turtle;
        offhandAttack = offhand;
        featherKnockback = knockback;
        featherFallingSavesCrops = crops;
        sickleCombo = combo;
        spearInteractions = spears;
        wildfireShieldBlocking = shieldBlocking;
        harnesses = harnessesFlag;
        fromServer = true;
    }

    public static void forget() {
        fromServer = false;
        fromSpec();
    }

    public static ConfigFlagsPayload asPayload() {
        return new ConfigFlagsPayload(
                NekomasFixedConfig.TURTLE_ARMOUR_ABILITIES.get(),
                NekomasFixedConfig.OFFHAND_ATTACK.get(),
                NekomasFixedConfig.FEATHER_KNOCKBACK.get(),
                NekomasFixedConfig.FEATHER_FALLING_SAVES_CROPS.get(),
                NekomasFixedConfig.SICKLE_COMBO.get(),
                NekomasFixedConfig.SPEAR_INTERACTIONS.get(),
                NekomasFixedConfig.WILDFIRE_SHIELD_BLOCKING.get(),
                NekomasFixedConfig.HARNESSES.get());
    }
}
