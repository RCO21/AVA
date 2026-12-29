package io.github.rco21.avatarmod.client.gui;

import io.github.rco21.avatarmod.Avatarmod;
import io.github.rco21.avatarmod.network.ModNetworking.SelectBendingPayload;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;

public class BendingSelectScreen extends Screen {

    private static final ResourceLocation BACKGROUND_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Avatarmod.MODID, "textures/gui/bendingchoice.png");

    public BendingSelectScreen() {
        super(Component.literal("Choose Your Bending"));
    }

    @Override
    protected void init() {
        super.init();

        int buttonWidth = 80;
        int buttonHeight = 20;

        // Horizontal centers for the left and right halves of the screen
        int leftCenterX = (this.width / 4) - (buttonWidth / 2);
        int rightCenterX = (this.width * 3 / 4) - (buttonWidth / 2);

        // Vertical positions near the top of each quadrant (above the element symbols)
        int topRowY = 18;
        int bottomRowY = (this.height / 2) + 12;

        // TL water
        this.addRenderableWidget(Button.builder(Component.literal("Water"), btn -> selectElement("water"))
                .bounds(leftCenterX, topRowY, buttonWidth, buttonHeight)
                .tooltip(Tooltip.create(Component.literal("Waterbending: Fluidity, adaptability, and mastery over water and ice.")))
                .build());

        // TR air
        this.addRenderableWidget(Button.builder(Component.literal("Air"), btn -> selectElement("air"))
                .bounds(rightCenterX, topRowY, buttonWidth, buttonHeight)
                .tooltip(Tooltip.create(Component.literal("Airbending: Freedom, agility, and swift movement through the wind.")))
                .build());

        // BL earth
        this.addRenderableWidget(Button.builder(Component.literal("Earth"), btn -> selectElement("earth"))
                .bounds(leftCenterX, bottomRowY, buttonWidth, buttonHeight)
                .tooltip(Tooltip.create(Component.literal("Earthbending: Strength, resilience, and unyielding defense.")))
                .build());

        // BR fire
        this.addRenderableWidget(Button.builder(Component.literal("Fire"), btn -> selectElement("fire"))
                .bounds(rightCenterX, bottomRowY, buttonWidth, buttonHeight)
                .tooltip(Tooltip.create(Component.literal("Firebending: Power, passion, and fierce offensive energy.")))
                .build());
    }

    private void selectElement(String element) {
        PacketDistributor.sendToServer(new SelectBendingPayload(element));
        this.onClose();
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.blit(BACKGROUND_TEXTURE, 0, 0, 0, 0, this.width, this.height, this.width, this.height);
        this.renderTransparentBackground(graphics);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 6, 0xFFFFFF);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}