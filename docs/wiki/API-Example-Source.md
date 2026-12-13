# Working UBS addon examples

[Developer index](API-Index.md) · [Run the examples](API-Examples.md)

Save each block under the indicated path in a NeoForge 1.21.1 project with UBS 2.2.0. The example addon registers a dashboard definition and a client counter. The checkout helpers only move money when called explicitly.

## src/main/java/example/ExampleAddon.java

```java
package example;

import net.austizz.ultimatebankingsystem.api.UltimateBankingApiProvider;
import net.austizz.ultimatebankingsystem.api.dashboard.*;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@Mod("ubs_example")
public final class ExampleAddon {
    public ExampleAddon() {
        NeoForge.EVENT_BUS.addListener(ExampleAddon::started);
    }

    static DashboardDefinition dashboard() {
        var widget = DashboardWidgetDefinition.builder("cash", DashboardWidgetType.KEY_VALUE)
                .title("Cash denominations")
                .dataProvider(context -> java.util.Map.of("bills",
                        UltimateBankingApiProvider.get().getSupportedBillDenominations()))
                .build();
        var panel = DashboardPanelDefinition.builder("store", "Store").widget(widget).build();
        return DashboardDefinition.builder("ubs_example", "Market").panel(panel).build();
    }

    private static void started(ServerStartedEvent event) {
        var registry = UltimateBankingDashboardApiProvider.get();
        var result = registry.registerDashboard(dashboard());
        if (!result.success()) throw new IllegalStateException(result.message());
        var server = UltimateBankingApiProvider.server();
        if (server.isAvailable()) {
            System.getLogger("ubs_example").log(System.Logger.Level.INFO,
                    "Available UBS features: " + server.getAvailableFeatures());
            var banks = UltimateBankingApiProvider.banks();
            var shops = UltimateBankingApiProvider.shops();
            var careers = UltimateBankingApiProvider.jobs();
            var sessions = UltimateBankingApiProvider.heists();
            System.getLogger("ubs_example").log(System.Logger.Level.INFO,
                    "Store diagnostic: banks=" + banks.getBanks().size()
                    + ", shop types=" + shops.getSupportedShopTypes().size()
                    + ", careers=" + careers.getRegisteredJobIds().size()
                    + ", active sessions=" + sessions.getActiveSessions().size());
        }
    }
}
```

## src/main/java/example/ClientTools.java

```java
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
```

## src/main/java/example/Checkout.java

```java
package example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.austizz.ultimatebankingsystem.api.UltimateBankingApiProvider;
import net.austizz.ultimatebankingsystem.api.economy.*;
import net.austizz.ultimatebankingsystem.api.organization.*;

/** Call only after authenticating the player, validating the order and loading its saved price. */
public final class Checkout {
    private Checkout() {}

    public static ApiEconomyOperationRequest payment(UUID order, UUID buyer, UUID source,
                                                      UUID merchant, BigDecimal price) {
        if (price.signum() <= 0 || price.scale() > 2) throw new IllegalArgumentException("Invalid price");
        return new ApiEconomyOperationRequest("market:" + Objects.requireNonNull(order),
                ApiEconomyOperationType.TRANSFER, ApiEconomyActorType.PLAYER,
                Objects.requireNonNull(buyer), Objects.requireNonNull(source),
                Objects.requireNonNull(merchant), null, null, "", "", "", price,
                "Store order " + order, Map.of(), List.of());
    }

    /** Logical server thread. Persist the original request before calling, then persist the receipt. */
    public static ApiEconomyOperationResult settle(ApiEconomyOperationRequest saved) {
        return UltimateBankingApiProvider.economy().execute(saved);
    }

    /** The caller supplies an authenticated member, an existing organization and a verified invoice. */
    public static ApiOrganizationOperationResult payInvoice(UUID invoice, UUID member,
            UUID organizationAccount, UUID supplierAccount, BigDecimal price) {
        var request = new ApiOrganizationMoneyRequest(ApiOrganizationActor.player(member),
                "invoice:" + Objects.requireNonNull(invoice), organizationAccount, supplierAccount,
                price, invoice.toString(), "supplies", "Inventory purchase");
        return UltimateBankingApiProvider.organizations().transfer(request);
    }
}
```

## src/main/java/example/ExampleChecks.java

```java
package example;

import java.math.BigDecimal;
import java.util.UUID;
import net.austizz.ultimatebankingsystem.api.*;
import net.austizz.ultimatebankingsystem.api.dashboard.*;
import net.austizz.ultimatebankingsystem.api.economy.*;
import net.austizz.ultimatebankingsystem.api.pc.*;

public final class ExampleChecks {
    public static void main(String[] args) {
        var registry = new DashboardRegistry();
        var result = registry.registerDashboard(ExampleAddon.dashboard());
        check(result.success(), result.message());
        check(registry.getWidget("UBS_EXAMPLE", "store", "cash").isPresent(), "widget lookup");
        check(!registry.registerDashboard(DashboardDefinition.builder("!", "Bad").build()).success(),
                "invalid dashboard ID");
        var order = UUID.randomUUID();
        var player = UUID.randomUUID();
        var source = UUID.randomUUID();
        var merchant = UUID.randomUUID();
        var request = Checkout.payment(order, player, source, merchant, new BigDecimal("2.50"));
        check(request.equals(Checkout.payment(order, player, source, merchant,
                new BigDecimal("2.50"))), "repeatable request");
        check(request.actorType() == ApiEconomyActorType.PLAYER &&
                request.counterpartyAccountId().equals(merchant), "payment identity");
        try {
            Checkout.payment(order, player, source, merchant, new BigDecimal("2.501"));
            throw new AssertionError("fractional cents accepted");
        } catch (IllegalArgumentException expected) { /* validation rejected the price */ }
        check(ApiCashResult.ok(25, 3).totalDollarValue() == 75, "face value times piece count");
        check(ApiEconomySnapshotRequest.forPlayer(player).transactionLimit() == 10_000, "player limit");
        check(ApiEconomySnapshotRequest.reconciliation().transactionLimit() == 50_000, "reconciliation limit");
        check(ApiNotificationRequest.info("test").durationMs(1).build().durationMs() == 1500, "duration clamp");
        byte[] image = {1, 2};
        var clipboard = new PcClipboard.Image("copy.png", image);
        image[0] = 9;
        check(clipboard.bytes()[0] == 1, "clipboard copy");
        var data = PcDragDrop.Data.of(PcDragDrop.TEXT, "hello");
        check("hello".equals(data.get(PcDragDrop.TEXT).orElseThrow()), "typed drag");
        System.out.println("UBS API examples passed");
    }
    private static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }
}
```

## src/main/resources/META-INF/neoforge.mods.toml

```toml
modLoader="javafml"
loaderVersion="[4,)"
license="All Rights Reserved"

[[mods]]
modId="ubs_example"
version="1.0.0"
displayName="UBS Example Store"

[[dependencies.ubs_example]]
modId="ultimatebankingsystem"
type="required"
versionRange="[2.2.0,2.3.0)"
ordering="AFTER"
side="BOTH"

[[dependencies.ubs_example]]
modId="minecraft"
type="required"
versionRange="[1.21.1]"
side="BOTH"
```
