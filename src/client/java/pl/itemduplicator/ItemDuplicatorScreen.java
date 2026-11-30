package pl.itemduplicator;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ItemDuplicatorScreen extends Screen {
    public ItemDuplicatorScreen() {
        super(Component.literal("ItemDuplicator"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addRenderableWidget(Button.builder(
            Component.literal("Kopiuj trzymany item (singleplayer creative)"),
            button -> {
                boolean success = ItemDuplicatorClient.duplicateHeldStackLocally(this.minecraft);
                if (success) {
                    ItemDuplicatorClient.showMessage(this.minecraft, "Skopiowano przedmiot w lokalnym świecie.");
                } else {
                    ItemDuplicatorClient.showMessage(this.minecraft,
                        "Dostępne tylko w lokalnym świecie singleplayer w trybie kreatywnym.");
                }
            }
        ).bounds(centerX - 145, centerY - 30, 290, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("Tryb trollowania: pokaż fałszywy komunikat"),
            button -> ItemDuplicatorClient.showMessage(
                this.minecraft,
                "§a[ItemDuplicator] §fOtrzymano 64x diament (efekt wizualny)"
            )
        ).bounds(centerX - 145, centerY, 290, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("Zamknij"),
            button -> this.onClose()
        ).bounds(centerX - 50, centerY + 40, 100, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 65, 0xFFFFFF);
        graphics.drawCenteredString(this.font,
            "Kopiowanie jest lokalne; serwer multiplayer zarządza ekwipunkiem.",
            this.width / 2, this.height / 2 + 72, 0xAAAAAA);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
