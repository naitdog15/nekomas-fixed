package net.greenjab.nekomasfixed.mixin.client;

import net.greenjab.nekomasfixed.render.tab.screens.credits.ModCreditScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonLinks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreditsAndAttributionScreen.class)
public abstract class CreditAndAttributeScreenMixin extends Screen {
    @Shadow @Final private static Component TITLE;
    @Shadow @Final private static Component CREDITS_BUTTON;
    @Shadow @Final private static Component ATTRIBUTION_BUTTON;
    @Shadow @Final private static Component LICENSES_BUTTON;
    @Shadow @Final private HeaderAndFooterLayout layout;

    @Unique
    private static final Component MOD_CREDITS_BUTTON = Component.translatable("credits.button.credits");

    protected CreditAndAttributeScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void nekomasfixed$init(CallbackInfo ci) {
        this.layout.addTitleHeader(TITLE, this.font);
        LinearLayout content = this.layout.addToContents(LinearLayout.vertical()).spacing(8);
        content.defaultCellSetting().alignHorizontallyCenter();
        content.addChild(Button.builder(CREDITS_BUTTON, button -> this.minecraft.setScreen(new WinScreen(false, () -> this.minecraft.setScreen(this)))).width(210).build());
        content.addChild(Button.builder(MOD_CREDITS_BUTTON, button -> this.minecraft.setScreen(ModCreditScreen.create(this))).width(210).build());
        content.addChild(Button.builder(ATTRIBUTION_BUTTON, ConfirmLinkScreen.confirmLink(this, CommonLinks.ATTRIBUTION)).width(210).build());
        content.addChild(Button.builder(LICENSES_BUTTON, ConfirmLinkScreen.confirmLink(this, CommonLinks.LICENSES)).width(210).build());
        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose()).width(200).build());
        this.layout.arrangeElements();
        this.layout.visitWidgets(this::addRenderableWidget);
        ci.cancel();
    }
}
