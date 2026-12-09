package net.greenjab.nekomasfixed.render.tab;

import net.greenjab.nekomasfixed.screen.config.ConfigOption;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.function.Consumer;

public class OptionWidgets {
    public static CycleButton<Boolean> toggle(ConfigOption<Boolean> option, boolean editable, Consumer<Boolean> onChange) {
        Component desc = option.description();
        CycleButton<Boolean> button = CycleButton.onOffBuilder(option.get())
                .withTooltip(value -> Tooltip.create(desc))
                .create(0, 0, 310, 20, option.label(), (b, value) -> {
                    option.set(value);
                    onChange.accept(value);
                });
        button.active = editable;
        return button;
    }

    public static CycleButton<Boolean> toggle(ConfigOption<Boolean> option, boolean editable) {
        return toggle(option, editable, value -> { });
    }

    public static IntSlider slider(ConfigOption<Integer> option, int min, int max, boolean editable) {
        IntSlider slider = new IntSlider(option, min, max);
        slider.setTooltip(Tooltip.create(option.description()));
        slider.active = editable;
        return slider;
    }

    public static class IntSlider extends AbstractSliderButton {
        private final ConfigOption<Integer> option;
        private final Component label;
        private final int min;
        private final int max;

        private IntSlider(ConfigOption<Integer> option, int min, int max) {
            super(0, 0, 310, 20, CommonComponents.EMPTY, (option.get() - min) / (double) (max - min));
            this.option = option;
            this.label = option.label();
            this.min = min;
            this.max = max;
            this.updateMessage();
        }

        @Override
        protected void updateMessage() {
            if (label == null) return;
            this.setMessage(Component.empty().append(label).append(": " + (min + (int) Math.round(this.value * (max - min)))));
        }

        @Override
        protected void applyValue() {
            int stepped = min + (int) Math.round(this.value * (max - min));
            option.set(stepped);
            this.value = (stepped - min) / (double) (max - min);
        }
    }
}
