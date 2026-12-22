package dev.yzdmr.aura;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public final class AuraScreen extends Screen {
    private static final int[][] COLORS = {
            {0x35D9FF, 0x2D65FF, 0x8B35FF, 0xE535FF},
            {0xFF3158, 0xFF8A24, 0xFFE34A, 0x39E66B},
            {0xFFFFFF, 0xA7A7A7, 0x252525, 0xFFB6D9}
    };
    private TextFieldWidget hexField;
    private ButtonWidget toggle;

    public AuraScreen() { super(Text.literal("Aura Settings")); }

    @Override
    protected void init() {
        int left = this.width / 2 - 104;
        int top = this.height / 2 - 92;
        toggle = this.addDrawableChild(ButtonWidget.builder(
                toggleText(), b -> {
                    AuraConfig.enabled = !AuraConfig.enabled;
                    AuraConfig.save();
                    b.setMessage(toggleText());
                }).dimensions(left, top, 208, 20).build());

        for (int row = 0; row < COLORS.length; row++) {
            for (int col = 0; col < COLORS[row].length; col++) {
                int color = COLORS[row][col];
                int x = left + col * 53;
                int y = top + 30 + row * 27;
                this.addDrawableChild(ButtonWidget.builder(
                        Text.literal(String.format("#%06X", color)),
                        b -> { AuraConfig.rgb = color; AuraConfig.save(); hexField.setText(String.format("%06X", color)); })
                        .dimensions(x, y, 50, 22).build());
            }
        }

        hexField = new TextFieldWidget(this.textRenderer, left, top + 119, 135, 20, Text.literal("HEX"));
        hexField.setMaxLength(6);
        hexField.setText(String.format("%06X", AuraConfig.rgb));
        this.addDrawableChild(hexField);
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Apply HEX"), b -> {
            String value = hexField.getText().replace("#", "").trim();
            if (value.matches("[0-9a-fA-F]{6}")) {
                AuraConfig.rgb = Integer.parseInt(value, 16);
                AuraConfig.save();
            }
        }).dimensions(left + 140, top + 119, 68, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(left, top + 148, 208, 20).build());
    }

    private Text toggleText() {
        return Text.literal("Aura: " + (AuraConfig.enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 112, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "Choose a color", this.width / 2 - 104, this.height / 2 - 57, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer, "Custom HEX", this.width / 2 - 104, this.height / 2 + 30, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() { return false; }
}
