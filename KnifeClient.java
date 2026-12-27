package de.knifemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class KnifeClient implements ClientModInitializer {
    public static final int DURATION = 50; // Ticks (2,5 Sekunden)
    public static int inspectTicks = 0;
    private static final KeyBinding.Category CATEGORY =
            KeyBinding.Category.create(Identifier.of("knifemod", "main"));
    private static int slot = -1;

    @Override
    public void onInitializeClient() {
        KeyBinding menu = key("key.knifemod.menu", GLFW.GLFW_KEY_K);
        KeyBinding inspect = key("key.knifemod.inspect", GLFW.GLFW_KEY_Y);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;
            while (menu.wasPressed()) client.setScreen(new KnifeScreen());
            if (inspectTicks > 0) inspectTicks--;
            if (slot != client.player.getInventory().getSelectedSlot()) inspectTicks = 0;
            while (inspect.wasPressed()) {
                if (KnifeMod.KNIVES.contains(client.player.getMainHandStack().getItem())) {
                    inspectTicks = DURATION;
                    slot = client.player.getInventory().getSelectedSlot();
                }
            }
        });
    }

    private static KeyBinding key(String name, int code) {
        return KeyBindingHelper.registerKeyBinding(
                new KeyBinding(name, InputUtil.Type.KEYSYM, code, CATEGORY));
    }
}
