# UBS API · General

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiFeature

`enum net.austizz.ultimatebankingsystem.api.general.ApiFeature`

Features advertised by the current UBS server.

- `BANKING` — Advertises support for banking.
- `SHOPS` — Advertises support for shops.
- `HEISTS` — Advertises support for heists.
- `SMARTPHONE` — Advertises support for smartphone.
- `SAFETY_DEPOSIT_BOXES` — Advertises support for safety deposit boxes.
- `RFID_ACCESS` — Advertises support for rfid access.
- `PHYSICAL_CURRENCY` — Advertises support for physical currency.
- `WALLET` — Advertises support for wallet.
- `OWNER_PC` — Advertises support for owner pc.
- `INSTITUTIONAL_ECONOMY` — Advertises support for institutional economy.
- `IDEMPOTENT_OPERATIONS` — Advertises support for idempotent operations.
- `MONETARY_ESCROW` — Advertises support for monetary escrow.
- `ORGANIZATION_ACCOUNTS` — Advertises support for organization accounts.
- `ORGANIZATION_AUDIT` — Advertises support for organization audit.
- `ORGANIZATION_EVENTS` — Advertises support for organization events.

| Public signature | Contract |
| --- | --- |
| `static ApiFeature[] values()` | Returns the constants in declaration order. |
| `static ApiFeature valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiPlayerPortfolioSnapshot

`record net.austizz.ultimatebankingsystem.api.general.ApiPlayerPortfolioSnapshot`

Point-in-time view of player portfolio data.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `int accountCount()` | number of accounts in this snapshot's scope |
| `UUID primaryAccountId()` | designated default account, when available |
| `BigDecimal totalBalance()` | combined account balance in dollars |
| `List<UUID> ownedBankIds()` | banks owned directly by the player |
| `List<UUID> accessibleBankIds()` | banks visible under ownership or delegated access |
| `List<UUID> ownedShopIds()` | shops owned directly by the player |
| `List<UUID> accessibleShopIds()` | shops accessible through ownership or participation |
| `UUID currentHeistSessionId()` | session associated with the player, if any |

| Public signature | Contract |
| --- | --- |
| `ApiPlayerPortfolioSnapshot(UUID playerId, int accountCount, UUID primaryAccountId, BigDecimal totalBalance, List<UUID> ownedBankIds, List<UUID> accessibleBankIds, List<UUID> ownedShopIds, List<UUID> accessibleShopIds, UUID currentHeistSessionId)` | Creates the player portfolio snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiServerSnapshot

`record net.austizz.ultimatebankingsystem.api.general.ApiServerSnapshot`

Point-in-time view of server data.

| Accessor | Meaning |
| --- | --- |
| `String apiVersion()` | version reported by the module producing this snapshot |
| `int onlinePlayers()` | count of players connected at snapshot time |
| `int banks()` | number of registered banks |
| `int accounts()` | account data in the requested scope |
| `int shops()` | number of registered shops |
| `int activeHeists()` | number of sessions currently active |
| `Set<ApiFeature> features()` | capabilities advertised by the server |

| Public signature | Contract |
| --- | --- |
| `ApiServerSnapshot(String apiVersion, int onlinePlayers, int banks, int accounts, int shops, int activeHeists, Set<ApiFeature> features)` | Creates the server snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## UltimateServerApi

`interface net.austizz.ultimatebankingsystem.api.general.UltimateServerApi`

Server readiness and feature discovery. Inspect capabilities before enabling optional integrations.

| Public signature | Contract |
| --- | --- |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `ApiServerSnapshot getSnapshot()` | Reads the current server counts and advertised features. |
| `Set<ApiFeature> getAvailableFeatures()` | Lists capabilities advertised by the installed server module. |
| `boolean isFeatureAvailable(ApiFeature feature)` | Checks whether the named feature is advertised before using it.<br>`feature` — server capability to test |
| `List<UUID> getOnlinePlayerIds()` | Lists UUIDs of currently connected players. |
| `Optional<ApiPlayerPortfolioSnapshot> getPlayerPortfolio(UUID playerId)` | Summarizes one player's accounts, businesses and current heist, if available.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |

## UltimateServerApiImpl

`class net.austizz.ultimatebankingsystem.api.general.UltimateServerApiImpl`

UBS implementation of `UltimateServerApi`. Obtain the shared service from UltimateBankingApiProvider.

| Public signature | Contract |
| --- | --- |
| `UltimateServerApiImpl()` | Constructs a service instance. Use the shared provider in addons. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `ApiServerSnapshot getSnapshot()` | Reads the current server counts and advertised features. |
| `Set<ApiFeature> getAvailableFeatures()` | Lists capabilities advertised by the installed server module. |
| `boolean isFeatureAvailable(ApiFeature feature)` | Checks whether the named feature is advertised before using it.<br>`feature` — server capability to test |
| `List<UUID> getOnlinePlayerIds()` | Lists UUIDs of currently connected players. |
| `Optional<ApiPlayerPortfolioSnapshot> getPlayerPortfolio(UUID playerId)` | Summarizes one player's accounts, businesses and current heist, if available.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |
