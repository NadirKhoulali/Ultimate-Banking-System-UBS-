package example;

import net.austizz.ultimatebankingsystem.api.HudReservationsEvent;
import net.austizz.ultimatebankingsystem.api.pc.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = "ubs_example", value = Dist.CLIENT)
public final class ClientTools {
    private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath("ubs_example", "counter");
    private static boolean showCounter;
    private static int clicks;

    @SubscribeEvent
    public static void reserve(HudReservationsEvent event) {
        if (showCounter && !event.screenOpen() && !Minecraft.getInstance().options.hideGui) event.reserve(ID, 8, 8, 120, 14);
    }

    @SubscribeEvent
    public static void draw(net.neoforged.neoforge.client.event.RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (showCounter && mc.screen == null && !mc.options.hideGui) {
            event.getGuiGraphics().drawString(mc.font, "Clicks " + clicks, 8, 8, 0xFFFFFFFF);
        }
    }

    @SubscribeEvent
    public static void menu(PcDesktopMenuEvent event) {
        event.add(Component.literal(showCounter ? "Hide click count" : "Show click count"),
                () -> showCounter = !showCounter);
    }

    @SubscribeEvent
    public static void register(PcAppRegistrationEvent event) {
        event.register(ID, Component.literal("Counter"), PcWindowOptions.DEFAULT, Counter::new);
    }

    private static final class Counter implements PcAppContent {
        private int x, y;
        @Override public void layout(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
        }
        @Override public void render(GuiGraphics g, int mx, int my, float partialTick) {
            g.drawString(Minecraft.getInstance().font, "Clicks " + clicks, x + 8, y + 8, 0xFFFFFFFF);
        }
        @Override public boolean mouseClicked(double mx, double my, int button) {
            if (button != 0) return false;
            clicks++;
            return true;
        }
    }
}
