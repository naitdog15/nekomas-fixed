package net.greenjab.nekomasfixed.screen.config;

import net.greenjab.nekomasfixed.config.NekomasFixedClientConfig;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraftforge.common.ForgeConfigSpec;

import java.util.function.BooleanSupplier;

/** A TOML-backed value shown on a config screen. The TOML file stays the only source of truth. */
public final class ConfigOption<T> {
    public final ForgeConfigSpec spec;
    public final ForgeConfigSpec.ConfigValue<T> value;
    public final String key;
    private boolean lockedInWorld;
    private BooleanSupplier available = () -> true;

    private ConfigOption(ForgeConfigSpec spec, ForgeConfigSpec.ConfigValue<T> value) {
        this.spec = spec;
        this.value = value;
        this.key = value.getPath().get(value.getPath().size() - 1);
    }

    public static <T> ConfigOption<T> of(ForgeConfigSpec spec, ForgeConfigSpec.ConfigValue<T> value) {
        return new ConfigOption<>(spec, value);
    }

    public ConfigOption<T> lockedInWorld() {
        this.lockedInWorld = true;
        return this;
    }

    public ConfigOption<T> availableWhen(BooleanSupplier available) {
        this.available = available;
        return this;
    }

    public boolean isLockedInWorld() {
        return lockedInWorld;
    }

    public boolean isAvailable() {
        return available.getAsBoolean();
    }

    public boolean isClientSide() {
        return spec == NekomasFixedClientConfig.SPEC;
    }

    public T get() {
        return spec.isLoaded() ? value.get() : value.getDefault();
    }

    public void set(T newValue) {
        if (spec.isLoaded()) {
            value.set(newValue);
        }
    }

    public void save() {
        if (spec.isLoaded()) {
            spec.save();
        }
    }

    public Component label() {
        return Component.translatable("config.nekomasfixed." + key + ".label");
    }

    public Component description() {
        MutableComponent out = Component.empty();
        for (int i = 0; I18n.exists("config.nekomasfixed." + key + ".tooltip." + i); i++) {
            if (i > 0) out.append("\n");
            out.append(Component.translatable("config.nekomasfixed." + key + ".tooltip." + i));
        }
        return out;
    }
}
