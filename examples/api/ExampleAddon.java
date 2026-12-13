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
