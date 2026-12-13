# UBS API · Placeholder

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## PapiPlaceholderBridge

`class net.austizz.ultimatebankingsystem.api.placeholder.PapiPlaceholderBridge`

Adapter contract for a PAPI expansion or another placeholder host.

| Public signature | Contract |
| --- | --- |
| `static String resolve(UUID playerId, String params)` | Evaluates a placeholder parameter in the specified player's context.<br>`playerId` — Minecraft player UUID<br>`params` — player placeholder expression |
| `static String resolveText(UUID playerId, String text)` | Expands supported placeholders embedded in the supplied text.<br>`playerId` — Minecraft player UUID<br>`text` — supplied plain text content |

## UbsLeaderboardIntegrations

`class net.austizz.ultimatebankingsystem.api.placeholder.UbsLeaderboardIntegrations`

Optional bridge to NeoEssentials' named, non-player leaderboard API.

| Public signature | Contract |
| --- | --- |
| `static void install()` | Installs UBS compatibility hooks during the integration lifecycle. UBS owns this step. |
| `static void uninstall()` | Removes registered leaderboard hooks during shutdown. |

## UbsPlaceholderIntegrations

`class net.austizz.ultimatebankingsystem.api.placeholder.UbsPlaceholderIntegrations`

Optional integrations for placeholder providers that may not be installed.

| Public signature | Contract |
| --- | --- |
| `static void install()` | Installs UBS compatibility hooks during the integration lifecycle. UBS owns this step. |
