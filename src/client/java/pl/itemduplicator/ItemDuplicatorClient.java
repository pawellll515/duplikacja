
package pl.itemduplicator;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class ItemDuplicatorClient implements ClientModInitializer {

    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {

        openMenuKey = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.itemduplicator.open_menu",
                InputConstants.KEY_R,
                KeyMapping.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                if (client.player != null) {
                    client.gui.setScreen(new ItemDuplicatorScreen());
                }
            }
        });
    }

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

        return client.player.getInventory().add(copy);
    }

    static void showMessage(Minecraft client, String message) {

        if (client.player != null) {
            client.player.sendOverlayMessage(Component.literal(message));
        }
    }
}
