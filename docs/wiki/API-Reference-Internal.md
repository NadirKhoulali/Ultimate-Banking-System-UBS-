# UBS API · Internal

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiInternals

`class net.austizz.ultimatebankingsystem.api.internal.ApiInternals`

Internal bridge to mutable Minecraft and UBS state. Addons should use the provider APIs instead.

| Public signature | Contract |
| --- | --- |
| `static MinecraftServer server()` | Looks up the current Minecraft server. May be null outside a running world. |
| `static CentralBank centralBank()` | Resolves the current world's internal ledger. Restricted to UBS implementation code. |
| `static ServerPlayer onlinePlayer(UUID playerId)` | Resolves an online server player or null when unavailable.<br>`playerId` — Minecraft player UUID |
| `static boolean canMutate(MinecraftServer server)` | Tests whether the current thread is eligible to change server state.<br>`server` — current logical Minecraft server |
| `static ApiBlockPosition position(String dimension, BlockPos pos)` | Converts an internal world location to a dimension and block coordinates.<br>`dimension` — namespaced Minecraft dimension<br>`pos` — block coordinates within the level |
| `static ApiBlockPosition position(SafeExitSnapshot exit)` | Converts an internal world location to a dimension and block coordinates.<br>`exit` — designated exit position |
| `static ApiBlockBounds bounds(SafeBlockBounds bounds)` | Converts an internal claimed area to public inclusive block bounds.<br>`bounds` — inclusive limits of the claimed region |
