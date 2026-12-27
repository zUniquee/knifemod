package de.knifemod;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class KnifeScreen extends Screen {
    public KnifeScreen() { super(Text.literal("Messer auswählen")); }

    @Override
    protected void init() {
        for (int i = 0; i < KnifeMod.KNIVES.size(); i++) {
            int index = i;
            addDrawableChild(ButtonWidget.builder(KnifeMod.KNIVES.get(i).getName(), b -> {
                ClientPlayNetworking.send(new GiveKnifePayload(index));
                close();
            }).dimensions(width / 2 - 70, 40 + i * 24, 140, 20).build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFFFF);
        for (int i = 0; i < KnifeMod.KNIVES.size(); i++) {
            context.drawItem(new ItemStack(KnifeMod.KNIVES.get(i)), width / 2 - 92, 42 + i * 24);
        }
    }

    @Override
    public boolean shouldPause() { return false; }
}
