# UBS API · Job

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiJobDefinition

`record net.austizz.ultimatebankingsystem.api.job.ApiJobDefinition`

Immutable public metadata for one registered UBS career.

| Accessor | Meaning |
| --- | --- |
| `String id()` | stable identifier for this entry |
| `String displayName()` | human-readable label shown to the user |
| `String description()` | readable description recorded with this entry |
| `String iconItemId()` | item registry ID used for the job icon |
| `String buyerName()` | display name of the career buyer |
| `String catalogHeading()` | caption above the career's item list |
| `String activityLabel()` | name of the progress metric shown in the job UI |
| `int baseValueCents()` | base value in cents |

| Public signature | Contract |
| --- | --- |
| `ApiJobDefinition(String id, String displayName, String description, String iconItemId, String buyerName, String catalogHeading, String activityLabel, int baseValueCents)` | Creates the job definition from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiJobMarketSnapshot

`record net.austizz.ultimatebankingsystem.api.job.ApiJobMarketSnapshot`

Global job-market rotation and bounded supply snapshot.

| Accessor | Meaning |
| --- | --- |
| `long minecraftDay()` | server world day used for the market snapshot |
| `String moneySpotlightFamily()` | item family with the current payout bonus |
| `String xpSpotlightFamily()` | item family with the current experience bonus |
| `int moneySpotlightBonusPercent()` | percentage payout bonus for the featured family |
| `int xpSpotlightBonusPercent()` | experience bonus percentage for the featured family |
| `long serverDailyPayoutCents()` | server daily payout in cents |
| `long serverDailyNormalizedRawUnitsMilli()` | server daily normalized raw units in thousandths |

| Public signature | Contract |
| --- | --- |
| `ApiJobMarketSnapshot(long minecraftDay, String moneySpotlightFamily, String xpSpotlightFamily, int moneySpotlightBonusPercent, int xpSpotlightBonusPercent, long serverDailyPayoutCents, long serverDailyNormalizedRawUnitsMilli)` | Creates the job market snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiJobQuote

`record net.austizz.ultimatebankingsystem.api.job.ApiJobQuote`

A live registered-job catalog quote. Monetary values are cents.

| Accessor | Meaning |
| --- | --- |
| `String itemId()` | namespaced item registry ID |
| `String displayName()` | human-readable label shown to the user |
| `String family()` | catalog or activity family |
| `String category()` | classification used for filtering and reporting |
| `long configuredQuoteCents()` | configured quote in cents |
| `long liveQuoteCents()` | live quote in cents |
| `int normalizedRawUnitsMilli()` | normalized raw units in thousandths |
| `int xpWeightPercent()` | relative experience weight of this item in percent |
| `int minimumShopSamples()` | minimum sample count for market pricing |

| Public signature | Contract |
| --- | --- |
| `ApiJobQuote(String itemId, String displayName, String family, String category, long configuredQuoteCents, long liveQuoteCents, int normalizedRawUnitsMilli, int xpWeightPercent, int minimumShopSamples)` | Creates the job quote from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiJobSaleResult

`record net.austizz.ultimatebankingsystem.api.job.ApiJobSaleResult`

Result of a controlled job sale initiated with a live server player context.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `String itemId()` | namespaced item registry ID |
| `int quantity()` | number of items submitted for sale |
| `BigDecimal payout()` | verified amount paid for the sale |
| `long xpGained()` | career experience actually credited by this sale |

| Public signature | Contract |
| --- | --- |
| `ApiJobSaleResult(boolean success, String reason, String itemId, int quantity, BigDecimal payout, long xpGained)` | Creates the job sale result from the supplied values. |
| `static ApiJobSaleResult fail(String reason)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns verified payout and XP, or the rejection reason. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiJobSnapshot

`record net.austizz.ultimatebankingsystem.api.job.ApiJobSnapshot`

Read-only progress snapshot for one player's active UBS job.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `String activeJobId()` | registry identifier of the player's selected career |
| `String activeJobName()` | display name of the player's selected career |
| `int level()` | current progression level |
| `long xp()` | cumulative career experience points |
| `long xpToNextLevel()` | remaining career experience required to advance |
| `BigDecimal dailyEarnings()` | career earnings credited for the current day |
| `long dailyNormalizedRawUnitsMilli()` | daily normalized raw units in thousandths |
| `BigDecimal lifetimeEarnings()` | cumulative recorded career earnings |
| `long lifetimeNormalizedRawUnitsMilli()` | lifetime normalized raw units in thousandths |

| Public signature | Contract |
| --- | --- |
| `ApiJobSnapshot(UUID playerId, String activeJobId, String activeJobName, int level, long xp, long xpToNextLevel, BigDecimal dailyEarnings, long dailyNormalizedRawUnitsMilli, BigDecimal lifetimeEarnings, long lifetimeNormalizedRawUnitsMilli)` | Creates the job snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## UltimateJobApi

`interface net.austizz.ultimatebankingsystem.api.job.UltimateJobApi`

Public read API for the job system and the controlled player-context sale entry point.

| Public signature | Contract |
| --- | --- |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<String> getRegisteredJobIds()` | Lists registered career IDs for discovery. |
| `default Optional<ApiJobDefinition> getJobDefinition(String jobId)` | Returns immutable metadata for one registered job.<br>`jobId` — registered career identifier<br>Returns the matching value, or empty when unavailable. |
| `default List<ApiJobDefinition> getJobDefinitions()` | Returns immutable metadata for every registered job. |
| `Optional<ApiJobSnapshot> getPlayerJob(UUID playerId)` | Reads active career, XP and earnings for this player.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |
| `List<ApiJobQuote> getLumberjackQuotes()` | Lists Lumberjack item quotes. Use getJobQuotes for other careers. |
| `Optional<ApiJobQuote> getLumberjackQuote(String itemId)` | Reads the Lumberjack quote for one registry item.<br>`itemId` — namespaced item registry ID<br>Returns the matching value, or empty when unavailable. |
| `ApiJobMarketSnapshot getLumberjackMarket()` | Reads the Lumberjack daily market and spotlights. |
| `default ApiJobMarketSnapshot getJobMarket(String jobId)` | Returns the current shared market rotation; the job ID is accepted for generic integrations.<br>`jobId` — registered career identifier |
| `default List<ApiJobQuote> getJobQuotes(String jobId)` | Returns the live catalog for any registered job.<br>`jobId` — registered career identifier |
| `default Optional<ApiJobQuote> getJobQuote(String jobId, String itemId)` | Finds one live quote in a registered job catalog.<br>`jobId` — registered career identifier<br>`itemId` — namespaced item registry ID<br>Returns the matching value, or empty when unavailable. |
| `int getLevelForXp(long xp)` | Converts cumulative career XP into a level using the server progression curve.<br>`xp` — cumulative career experience points |
| `ApiJobSaleResult sellLumberjack(ServerPlayer player, String itemId, int quantity)` | Sells carried plain wood for the supplied live player. The server revalidates the quote, active job, account, inventory, and daily limits before committing anything.<br>`player` — authenticated online player whose inventory or progress is involved<br>`itemId` — namespaced item registry ID<br>`quantity` — number of items submitted for sale<br>Returns verified payout and XP, or the rejection reason. |
| `default ApiJobSaleResult sell(ServerPlayer player, String jobId, String itemId, int quantity)` | Sells carried plain goods for the requested registered job.<br>`player` — authenticated online player whose inventory or progress is involved<br>`jobId` — registered career identifier<br>`itemId` — namespaced item registry ID<br>`quantity` — number of items submitted for sale<br>Returns verified payout and XP, or the rejection reason. |
| `default void recordActivity(ServerPlayer player, String metric, String family, long amount)` | Records a supported non-sale activity for a player's active job.<br>`player` — authenticated online player whose inventory or progress is involved<br>`metric` — verified server activity identifier<br>`family` — catalog or activity family<br>`amount` — verified increment for this metric |

## UltimateJobApiImpl

`class net.austizz.ultimatebankingsystem.api.job.UltimateJobApiImpl`

Default server-backed implementation of `UltimateJobApi`.

| Public signature | Contract |
| --- | --- |
| `UltimateJobApiImpl()` | Constructs a service instance. Use the shared provider in addons. |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<String> getRegisteredJobIds()` | Lists registered career IDs for discovery. |
| `Optional<ApiJobDefinition> getJobDefinition(String jobId)` | Returns immutable metadata for one registered job.<br>`jobId` — registered career identifier<br>Returns the matching value, or empty when unavailable. |
| `List<ApiJobDefinition> getJobDefinitions()` | Returns immutable metadata for every registered job. |
| `Optional<ApiJobSnapshot> getPlayerJob(UUID playerId)` | Reads active career, XP and earnings for this player.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |
| `List<ApiJobQuote> getLumberjackQuotes()` | Lists Lumberjack item quotes. Use getJobQuotes for other careers. |
| `List<ApiJobQuote> getJobQuotes(String jobId)` | Returns the live catalog for any registered job.<br>`jobId` — registered career identifier |
| `Optional<ApiJobQuote> getLumberjackQuote(String itemId)` | Reads the Lumberjack quote for one registry item.<br>`itemId` — namespaced item registry ID<br>Returns the matching value, or empty when unavailable. |
| `ApiJobMarketSnapshot getLumberjackMarket()` | Reads the Lumberjack daily market and spotlights. |
| `ApiJobMarketSnapshot getJobMarket(String jobId)` | Returns the current shared market rotation; the job ID is accepted for generic integrations.<br>`jobId` — registered career identifier |
| `int getLevelForXp(long xp)` | Converts cumulative career XP into a level using the server progression curve.<br>`xp` — cumulative career experience points |
| `ApiJobSaleResult sellLumberjack(ServerPlayer player, String itemId, int quantity)` | Sells carried plain wood for the supplied live player. The server revalidates the quote, active job, account, inventory, and daily limits before committing anything.<br>`player` — authenticated online player whose inventory or progress is involved<br>`itemId` — namespaced item registry ID<br>`quantity` — number of items submitted for sale<br>Returns verified payout and XP, or the rejection reason. |
| `ApiJobSaleResult sell(ServerPlayer player, String jobId, String itemId, int quantity)` | Sells carried plain goods for the requested registered job.<br>`player` — authenticated online player whose inventory or progress is involved<br>`jobId` — registered career identifier<br>`itemId` — namespaced item registry ID<br>`quantity` — number of items submitted for sale<br>Returns verified payout and XP, or the rejection reason. |
| `void recordActivity(ServerPlayer player, String metric, String family, long amount)` | Records a supported non-sale activity for a player's active job.<br>`player` — authenticated online player whose inventory or progress is involved<br>`metric` — verified server activity identifier<br>`family` — catalog or activity family<br>`amount` — verified increment for this metric |
