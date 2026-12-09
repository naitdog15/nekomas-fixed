package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.render.tab.screens.credits.ModCreditScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreditsAndAttributionScreen.class)
public abstract class CreditAndAttributeScreenMixin extends Screen {
    @Shadow @Final private static Component CREDITS_BUTTON;
    @Shadow @Final private static Component ATTRIBUTION_BUTTON;
    @Shadow @Final private static Component LICENSES_BUTTON;
    @Shadow @Final private HeaderAndFooterLayout layout;

    @Shadow
    protected abstract void openCreditsScreen();

    @Unique
    private static final Component MOD_CREDITS_BUTTON = Component.translatable("credits.button.credits");

    protected CreditAndAttributeScreenMixin(Component title) {
        super(title);
    }

    // replaces the whole init so the extra button takes part in the layout
    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$init(CallbackInfo ci) {
        this.layout.addToHeader(new StringWidget(this.getTitle(), this.font));
        GridLayout grid = this.layout.addToContents(new GridLayout()).spacing(8);
        grid.defaultCellSetting().alignHorizontallyCenter();
        GridLayout.RowHelper helper = grid.createRowHelper(1);
        helper.addChild(Button.builder(CREDITS_BUTTON, button -> this.openCreditsScreen()).width(210).build());
        helper.addChild(Button.builder(MOD_CREDITS_BUTTON, button -> this.minecraft.setScreen(ModCreditScreen.create(this))).width(210).build());
        helper.addChild(Button.builder(ATTRIBUTION_BUTTON, ConfirmLinkScreen.confirmLink("https://aka.ms/MinecraftJavaAttribution", this, true)).width(210).build());
        helper.addChild(Button.builder(LICENSES_BUTTON, ConfirmLinkScreen.confirmLink("https://aka.ms/MinecraftJavaLicenses", this, true)).width(210).build());
        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose()).build());
        this.layout.arrangeElements();
        this.layout.visitWidgets(this::addRenderableWidget);
        ci.cancel();
    }
}
