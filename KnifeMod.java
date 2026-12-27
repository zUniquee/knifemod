package de.knifemod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.List;

public class KnifeMod implements ModInitializer {
    public static final List<Item> KNIVES = new ArrayList<>();

    @Override
    public void onInitialize() {
        for (String id : new String[]{"frostzahn","glutklinge","schattendorn","smaragdsichel","sonnensaebel","neonstachel"}) {
            RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of("knifemod", id));
            Item knife = new Item(new Item.Settings().registryKey(key).sword(ToolMaterial.IRON, 3f, -2.0f));
            KNIVES.add(Registry.register(Registries.ITEM, key, knife));
        }
        PayloadTypeRegistry.playC2S().register(GiveKnifePayload.ID, GiveKnifePayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(GiveKnifePayload.ID, (payload, context) -> {
            int i = payload.index();
            if (i < 0 || i >= KNIVES.size()) return;
            var inventory = context.player().getInventory();
            // altes Messer entfernen, damit man nur eins hat
            for (int s = 0; s < inventory.size(); s++) {
                if (KNIVES.contains(inventory.getStack(s).getItem())) inventory.removeStack(s);
            }
            inventory.insertStack(new ItemStack(KNIVES.get(i)));
        });
    }
}
