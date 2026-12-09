package net.greenjab.nekomasfixed.render.tab.screens;

import net.greenjab.nekomasfixed.render.tab.screens.credits.ModCreditScreen;
import net.greenjab.nekomasfixed.screen.config.TabLiterals;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.function.Function;

public class InGameEditScreen extends Screen {
    private final Screen parent;
    private final boolean withWorldGen;
    private final boolean withCredits;
    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    public InGameEditScreen(Screen parent) {
        this(parent, false, false);
    }

    public InGameEditScreen(Screen parent, boolean withWorldGen, boolean withCredits) {
        super(TabLiterals.MAIN_TITLE);
        this.parent = parent;
        this.withWorldGen = withWorldGen;
        this.withCredits = withCredits;
    }

    @Override
    protected void init() {
        this.layout.addToHeader(new StringWidget(this.title, this.font));

        GridLayout grid = this.layout.addToContents(new GridLayout());
        grid.rowSpacing(8);
        GridLayout.RowHelper helper = grid.createRowHelper(1);

        if (this.withWorldGen) this.addEntry(helper, TabLiterals.WORLD_MENU_TITLE, WorldGenConfigScreen::create);
        this.addEntry(helper, TabLiterals.NETHER_TITLE, NetherConfigScreen::create);
        this.addEntry(helper, TabLiterals.ENTITY_TITLE, EntityConfigScreen::create);
        this.addEntry(helper, TabLiterals.ITEM_TITLE, ItemConfigScreen::create);
        this.addEntry(helper, TabLiterals.BLOCKS_TITLE, BlockConfigScreen::create);
        this.addEntry(helper, TabLiterals.OTHER_TITLE, OtherConfigScreen::create);
        if (this.withCredits) this.addEntry(helper, TabLiterals.CREDITS, ModCreditScreen::create);

        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, b -> this.onClose()).width(200).build());

        this.layout.arrangeElements();
        this.layout.visitWidgets(this::addRenderableWidget);
    }

    private void addEntry(GridLayout.RowHelper helper, Component title, Function<Screen, Screen> factory) {
        helper.addChild(Button.builder(title, b -> this.minecraft.setScreen(factory.apply(this))).width(200).build());
    }

    @Override
    protected void repositionElements() {
        this.layout.arrangeElements();
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(this.parent);
    }
}
