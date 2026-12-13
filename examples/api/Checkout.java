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
