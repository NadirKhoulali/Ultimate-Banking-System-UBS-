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
