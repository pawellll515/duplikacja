package pl.itemduplicator;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

public final class ItemDuplicatorClient implements ClientModInitializer {
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                "key.itemduplicator.open_menu",
                GLFW.GLFW_KEY_R,
                KeyMapping.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.player != null) {
                    client.setScreen(new ItemDuplicatorScreen());
                }
            }
        });
    }

    /**
     * Adds a copy only in a local singleplayer creative world.
     * Multiplayer inventories are server-authoritative and are intentionally untouched.
     */
    static boolean duplicateHeldStackLocally(Minecraft client) {
        if (client.player == null || !client.hasSingleplayerServer()) {
            return false;
        }

        if (!client.player.getAbilities().instabuild) {
            return false;
        }

        ItemStack held = client.player.getMainHandItem();
        if (held.isEmpty()) {
            return false;
        }

        ItemStack copy = held.copy();
        if (!client.player.getInventory().add(copy)) {
            client.player.drop(copy, false);
        }
        return true;
    }

    static void showMessage(Minecraft client, String message) {
        if (client.player != null) {
            client.player.displayClientMessage(Component.literal(message), false);
        }
    }
}
