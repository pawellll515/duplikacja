
package pl.itemduplicator;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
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
            Component.literal("Kopiuj trzymany item"),
            button -> {

                boolean success =
                    ItemDuplicatorClient.duplicateHeldStackLocally(
                        Minecraft.getInstance()
                    );

                if (success) {
                    ItemDuplicatorClient.showMessage(
                        Minecraft.getInstance(),
                        "Skopiowano przedmiot!"
                    );
                } else {
                    ItemDuplicatorClient.showMessage(
                        Minecraft.getInstance(),
                        "Wymagany singleplayer i tryb kreatywny!"
                    );
                }
            }
        ).bounds(centerX - 145, centerY - 30, 290, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("Tryb trollowania"),
            button -> ItemDuplicatorClient.showMessage(
                Minecraft.getInstance(),
                "§a[ItemDuplicator] §fOtrzymano 64x diament! (efekt wizualny)"
            )
        ).bounds(centerX - 145, centerY, 290, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("Zamknij"),
            button -> this.onClose()
        ).bounds(centerX - 50, centerY + 40, 100, 20).build());
    }

    @Override
    public void extractRenderState(
        GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {

        graphics.fill(
            0, 0,
            this.width, this.height,
            0xC0101010
        );

        super.extractRenderState(graphics, mouseX, mouseY, delta);

        graphics.text(
            this.font,
            this.title,
            this.width / 2 - this.font.width(this.title) / 2,
            this.height / 2 - 65,
            0xFFFFFFFF
        );

        String info = "Kopiowanie lokalne; multiplayer zarzadza ekwipunkiem.";

        graphics.text(
            this.font,
            info,
            this.width / 2 - this.font.width(info) / 2,
            this.height / 2 + 72,
            0xFFAAAAAA
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
