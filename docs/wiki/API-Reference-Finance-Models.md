# UBS API · Finance Models

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiAccountSnapshot

`record net.austizz.ultimatebankingsystem.api.ApiAccountSnapshot`

Point-in-time view of account data.

| Accessor | Meaning |
| --- | --- |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `UUID playerId()` | Minecraft player UUID |
| `UUID bankId()` | UUID of the issuing bank |
| `String accountType()` | machine-readable product or account classification |
| `String accountTypeLabel()` | display name of the account type |
| `BigDecimal balance()` | account balance in dollars, subject to visibility |
| `boolean primary()` | whether this is the player's default account |
| `boolean frozen()` | whether account operations are restricted |
| `String frozenReason()` | explanation of the current freeze, when supplied |
| `LocalDateTime createdAt()` | creation time recorded by the server |

| Public signature | Contract |
| --- | --- |
| `ApiAccountSnapshot(UUID accountId, UUID playerId, UUID bankId, String accountType, String accountTypeLabel, BigDecimal balance, boolean primary, boolean frozen, String frozenReason, LocalDateTime createdAt)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiAlertResult

`record net.austizz.ultimatebankingsystem.api.ApiAlertResult`

Outcome of an alert request. Check the outcome before using returned data.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `UUID playerId()` | Minecraft player UUID |
| `String title()` | heading shown to the user |
| `String message()` | human-readable message for display |
| `boolean alertSuccess()` | success indicator shown inside the alert, independent of delivery |
| `int durationMs()` | display duration in milliseconds |
| `ApiAlertTone tone()` | presentation category for the legacy alert |
| `int toneCode()` | numeric representation of the selected alert tone |

| Public signature | Contract |
| --- | --- |
| `ApiAlertResult(boolean success, String reason, UUID playerId, String title, String message, boolean alertSuccess, int durationMs, ApiAlertTone tone, int toneCode)` | Constructs the record in the component order shown above. |
| `static ApiAlertResult ok(UUID playerId, String title, String message, boolean alertSuccess, int durationMs, ApiAlertTone tone)` | Builds a successful result without invoking the underlying operation.<br>Returns delivery result for the addressed player. |
| `static ApiAlertResult fail(String reason, UUID playerId)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns delivery result for the addressed player. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiAlertTone

`enum net.austizz.ultimatebankingsystem.api.ApiAlertTone`

Legacy UI alert category with a numeric transport code.

- `SUCCESS` — Success presentation, wire code 0.
- `ERROR` — Error presentation, wire code 1.
- `INFO` — Info presentation, wire code 2.
- `WARNING` — Warning presentation, wire code 3.

| Public signature | Contract |
| --- | --- |
| `static ApiAlertTone[] values()` | Returns the constants in declaration order. |
| `static ApiAlertTone valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `int id()` | Returns the stable identifier used to encode this value. |
| `static ApiAlertTone fromId(int id)` | Decodes a wire identifier. Unknown input falls back to SUCCESS.<br>`id` — numeric wire identifier |

## ApiBankSnapshot

`record net.austizz.ultimatebankingsystem.api.ApiBankSnapshot`

Point-in-time view of bank data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `String bankName()` | display name of the bank at snapshot time |
| `UUID ownerId()` | UUID of the owner |
| `String status()` | current lifecycle or operation state |
| `BigDecimal declaredReserve()` | funds declared by the bank as reserves, in dollars |
| `BigDecimal totalDeposits()` | aggregate customer deposits in dollars |
| `BigDecimal minimumRequiredReserve()` | required reserve in dollars at snapshot time |
| `BigDecimal reserveRatio()` | actual reserves divided by deposits, or one if deposits are nonpositive |
| `BigDecimal outstandingLoanBalance()` | remaining loan principal reported by the bank in dollars |
| `BigDecimal maxLendableAmount()` | lending capacity reported by the bank in dollars |
| `double interestRate()` | bank's configured interest rate |
| `int accountCount()` | number of accounts in this snapshot's scope |

| Public signature | Contract |
| --- | --- |
| `ApiBankSnapshot(UUID bankId, String bankName, UUID ownerId, String status, BigDecimal declaredReserve, BigDecimal totalDeposits, BigDecimal minimumRequiredReserve, BigDecimal reserveRatio, BigDecimal outstandingLoanBalance, BigDecimal maxLendableAmount, double interestRate, int accountCount)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBlockBounds

`record net.austizz.ultimatebankingsystem.api.ApiBlockBounds`

Inclusive, dimension-scoped cuboid. The constructor sorts the endpoints along each axis.

| Accessor | Meaning |
| --- | --- |
| `String dimension()` | namespaced Minecraft dimension |
| `int minX()` | inclusive lower X coordinate |
| `int minY()` | inclusive lower Y coordinate |
| `int minZ()` | inclusive lower Z coordinate |
| `int maxX()` | inclusive upper X coordinate |
| `int maxY()` | inclusive upper Y coordinate |
| `int maxZ()` | inclusive upper Z coordinate |

| Public signature | Contract |
| --- | --- |
| `ApiBlockBounds(String dimension, int minX, int minY, int minZ, int maxX, int maxY, int maxZ)` | Creates the block bounds from the supplied values. |
| `long volume()` | Counts blocks in the inclusive cuboid, including both boundary planes. |
| `boolean contains(ApiBlockPosition position)` | Tests an inclusive block position and requires a matching dimension.<br>`position` — dimension and block coordinates |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBlockPosition

`record net.austizz.ultimatebankingsystem.api.ApiBlockPosition`

Dimension and integer block coordinates, independent of world loading.

| Accessor | Meaning |
| --- | --- |
| `String dimension()` | namespaced Minecraft dimension |
| `int x()` | horizontal coordinate |
| `int y()` | vertical coordinate |
| `int z()` | world depth coordinate |

| Public signature | Contract |
| --- | --- |
| `ApiBlockPosition(String dimension, int x, int y, int z)` | Creates the block position from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiCashResult

`record net.austizz.ultimatebankingsystem.api.ApiCashResult`

Physical inventory receipt. The legacy totalDollarValue field is expressed in cents for coin calls and dollars for bills.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `int denomination()` | face value per piece in dollars for bills or cents for coin results |
| `int billCount()` | number of physical pieces, including coins for coin results |
| `int totalDollarValue()` | face value times count, in cents for coin operations despite the legacy name |

| Public signature | Contract |
| --- | --- |
| `ApiCashResult(boolean success, String reason, int denomination, int billCount, int totalDollarValue)` | Constructs the record in the component order shown above. |
| `static ApiCashResult ok(int denomination, int billCount)` | Builds a successful result without invoking the underlying operation.<br>Returns inventory outcome and face-value total in the denomination unit. |
| `static ApiCashResult fail(String reason, int denomination, int billCount)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns inventory outcome and face-value total in the denomination unit. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiItemResult

`record net.austizz.ultimatebankingsystem.api.ApiItemResult`

Outcome of an item request. Check the outcome before using returned data.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `ItemStack itemStack()` | issued physical item, usable only after a successful result |
| `String referenceId()` | identifier of the issued instrument |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |

| Public signature | Contract |
| --- | --- |
| `ApiItemResult(boolean success, String reason, ItemStack itemStack, String referenceId, BigDecimal amount)` | Constructs the record in the component order shown above. |
| `static ApiItemResult ok(ItemStack itemStack, String referenceId, BigDecimal amount)` | Builds a successful result without invoking the underlying operation.<br>Returns issuance outcome and the instrument on success. |
| `static ApiItemResult fail(String reason)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns issuance outcome and the instrument on success. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiManagementResult

`record net.austizz.ultimatebankingsystem.api.ApiManagementResult`

Outcome of a management request. Check the outcome before using returned data.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String message()` | human-readable message for display |

| Public signature | Contract |
| --- | --- |
| `ApiManagementResult(boolean success, String message)` | Creates the management result from the supplied values. |
| `static ApiManagementResult ok(String message)` | Builds a successful result without invoking the underlying operation.<br>Returns success and an explanatory message. |
| `static ApiManagementResult fail(String message)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns success and an explanatory message. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiNotificationPlacement

`enum net.austizz.ultimatebankingsystem.api.ApiNotificationPlacement`

Preferred notification location. `#AUTO` adapts to priority and whether a full-screen menu is open.

- `AUTO` — Auto presentation, wire code 0.
- `TOP_RIGHT` — Top right presentation, wire code 1.
- `TOP_CENTER` — Top center presentation, wire code 2.
- `BOTTOM_RIGHT` — Bottom right presentation, wire code 3.

| Public signature | Contract |
| --- | --- |
| `static ApiNotificationPlacement[] values()` | Returns the constants in declaration order. |
| `static ApiNotificationPlacement valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `int id()` | Returns the stable identifier used to encode this value. |
| `static ApiNotificationPlacement fromId(int id)` | Decodes a wire identifier. Unknown input falls back to AUTO.<br>`id` — numeric wire identifier |

## ApiNotificationPriority

`enum net.austizz.ultimatebankingsystem.api.ApiNotificationPriority`

Controls ordering and visual emphasis independently from notification type.

- `LOW` — Low presentation, wire code 0.
- `NORMAL` — Normal presentation, wire code 1.
- `HIGH` — High presentation, wire code 2.
- `CRITICAL` — Critical presentation, wire code 3.

| Public signature | Contract |
| --- | --- |
| `static ApiNotificationPriority[] values()` | Returns the constants in declaration order. |
| `static ApiNotificationPriority valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `int id()` | Returns the stable identifier used to encode this value. |
| `static ApiNotificationPriority fromId(int id)` | Decodes a wire identifier. Unknown input falls back to NORMAL.<br>`id` — numeric wire identifier |

## ApiNotificationRequest

`record net.austizz.ultimatebankingsystem.api.ApiNotificationRequest`

Immutable request for the UBS notification API. <p>An empty ID is replaced by a generated ID. Reusing an ID with `replaceExisting(true)` updates a visible notification in place, which is useful for progress reporting.</p>

| Accessor | Meaning |
| --- | --- |
| `String id()` | stable identifier for this entry |
| `String channel()` | group used for scoped dismissal |
| `String source()` | name of the sending application |
| `String title()` | heading shown with the notification |
| `String message()` | human-readable message for display |
| `String detail()` | secondary text describing this event |
| `ApiNotificationType type()` | classification used to interpret this value |
| `ApiNotificationPriority priority()` | relative delivery and display importance |
| `ApiNotificationPlacement placement()` | preferred screen position |
| `int durationMs()` | display duration in milliseconds |
| `float progress()` | fraction from zero to one, or a progress sentinel |
| `boolean sticky()` | whether to keep the notification visible until dismissed |
| `boolean playSound()` | whether to request audible notification feedback |
| `boolean replaceExisting()` | whether the matching notification should be replaced |

- `float NO_PROGRESS = -1.0` — Hides the notification progress indicator.
- `float INDETERMINATE_PROGRESS = -2.0` — Shows activity without a known fraction.

| Public signature | Contract |
| --- | --- |
| `ApiNotificationRequest(String id, String channel, String source, String title, String message, String detail, ApiNotificationType type, ApiNotificationPriority priority, ApiNotificationPlacement placement, int durationMs, float progress, boolean sticky, boolean playSound, boolean replaceExisting)` | Creates the notification request from the supplied values. |
| `static ApiNotificationRequest.Builder builder(ApiNotificationType type, String message)` | Starts a builder for `ApiNotificationRequest`. Call build after configuring optional values.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder success(String message)` | Starts a success notification for the supplied message.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder error(String message)` | Starts a high-priority error notification.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder warning(String message)` | Starts a high-priority warning notification.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder info(String message)` | Starts a general informational notification.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder transaction(String message)` | Starts a transaction notification on the banking channel.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder security(String message)` | Starts a security notification with security defaults.<br>Returns the builder for further configuration. |
| `static ApiNotificationRequest.Builder progress(String id, String message)` | Starts a progress notification for a continuing operation.<br>Returns the builder for further configuration. |
| `boolean hasProgress()` | Tests for determinate or indeterminate progress. Hidden progress returns false. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiNotificationRequest.Builder

`class net.austizz.ultimatebankingsystem.api.ApiNotificationRequest.Builder`

Fluent configuration for `ApiNotificationRequest`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `ApiNotificationRequest.Builder id(String value)` | Sets the notification identity used for replacement and dismissal.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder channel(String value)` | Sets the channel and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder source(String value)` | Sets name of the sending application and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder title(String value)` | Sets heading shown to the user and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder detail(String value)` | Sets secondary text describing this event and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder priority(ApiNotificationPriority value)` | Sets relative delivery and display importance and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder placement(ApiNotificationPlacement value)` | Sets preferred screen position and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder durationMs(int value)` | Sets display duration in milliseconds and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder progress(float value)` | Sets the displayed progress fraction and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder indeterminateProgress()` | Shows progress without a known fraction. Returns this builder.<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder noProgress()` | Hides the progress indicator. Returns this builder.<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder sticky(boolean value)` | Sets whether to keep the notification visible until dismissed and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder playSound(boolean value)` | Sets play sound and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest.Builder replaceExisting(boolean value)` | Sets whether the matching notification should be replaced and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `ApiNotificationRequest build()` | Creates the configured `ApiNotificationRequest` value. |

## ApiNotificationType

`enum net.austizz.ultimatebankingsystem.api.ApiNotificationType`

Visual intent for the UBS notification renderer. Types affect iconography, accent color, default title, and presentation without changing priority.

- `SUCCESS` — Success presentation, wire code 0.
- `ERROR` — Error presentation, wire code 1.
- `WARNING` — Warning presentation, wire code 2.
- `INFO` — Info presentation, wire code 3.
- `TRANSACTION` — Transaction presentation, wire code 4.
- `SECURITY` — Security presentation, wire code 5.
- `MESSAGE` — Message presentation, wire code 6.
- `PROGRESS` — Progress presentation, wire code 7.
- `SYSTEM` — System presentation, wire code 8.

| Public signature | Contract |
| --- | --- |
| `static ApiNotificationType[] values()` | Returns the constants in declaration order. |
| `static ApiNotificationType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `int id()` | Returns the stable identifier used to encode this value. |
| `static ApiNotificationType fromId(int id)` | Decodes a wire identifier. Unknown input falls back to INFO.<br>`id` — numeric wire identifier |

## ApiNotificationResult

`record net.austizz.ultimatebankingsystem.api.ApiNotificationResult`

Result returned after sending or controlling a UBS notification.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `UUID playerId()` | Minecraft player UUID |
| `String notificationId()` | stable ID for targeted dismissal or replacement |
| `String channel()` | group used for scoped dismissal |

| Public signature | Contract |
| --- | --- |
| `ApiNotificationResult(boolean success, String reason, UUID playerId, String notificationId, String channel)` | Constructs the record in the component order shown above. |
| `static ApiNotificationResult ok(UUID playerId, String notificationId, String channel)` | Builds a successful result without invoking the underlying operation.<br>Returns delivery outcome and notification identity. |
| `static ApiNotificationResult fail(String reason, UUID playerId)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns delivery outcome and notification identity. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiPickpocketSnapshot

`record net.austizz.ultimatebankingsystem.api.ApiPickpocketSnapshot`

Point-in-time view of pickpocket data.

| Accessor | Meaning |
| --- | --- |
| `UUID thiefPlayerId()` | UUID of the player who took the item |
| `UUID victimPlayerId()` | UUID of the affected player |
| `String victimNameSnapshot()` | victim name recorded at the time of the incident |
| `long timestampMillis()` | timestamp in in thousandthsseconds |
| `String stolenStackSummary()` | recorded description of the affected stack |

| Public signature | Contract |
| --- | --- |
| `ApiPickpocketSnapshot(UUID thiefPlayerId, UUID victimPlayerId, String victimNameSnapshot, long timestampMillis, String stolenStackSummary)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiResult

`record net.austizz.ultimatebankingsystem.api.ApiResult`

Basic balance operation result. Check success before interpreting balanceAfter.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `BigDecimal balanceAfter()` | resulting balance in dollars for the reported account |

| Public signature | Contract |
| --- | --- |
| `ApiResult(boolean success, String reason, BigDecimal balanceAfter)` | Constructs the record in the component order shown above. |
| `static ApiResult ok(BigDecimal balanceAfter)` | Builds a successful result without invoking the underlying operation.<br>Returns outcome, reason and reported balance. |
| `static ApiResult fail(String reason, BigDecimal balanceAfter)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns outcome, reason and reported balance. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiShopPriceScope

`enum net.austizz.ultimatebankingsystem.api.ApiShopPriceScope`

Defines which physical shop displays contribute to a market-price sample.

- `REGULAR` — Registered, setup-complete shops that are currently open; creative displays are excluded.
- `INCLUDE_ALL` — Every indexed shop-mode display, including creative and unregistered displays.
- `ALL_SHELVES_EXCLUDE_CREATIVE` — Every indexed non-creative shop-mode display, whether registered or not.
- `CREATIVE_ONLY` — Only indexed creative shop-mode displays.

| Public signature | Contract |
| --- | --- |
| `static ApiShopPriceScope[] values()` | Returns the constants in declaration order. |
| `static ApiShopPriceScope valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiShopPriceStatistics

`record net.austizz.ultimatebankingsystem.api.ApiShopPriceStatistics`

A price-per-item sample in cents. Median and average are both exposed to avoid hidden policy choices.

| Accessor | Meaning |
| --- | --- |
| `boolean available()` | whether a usable price sample exists |
| `String itemId()` | namespaced item registry ID |
| `ApiShopPriceScope scope()` | indexed shelf population to sample |
| `int sampleCount()` | number of indexed prices contributing to the result |
| `long medianPriceCents()` | median price in cents |
| `long averagePriceCents()` | average price in cents |
| `long minimumPriceCents()` | minimum price in cents |
| `long maximumPriceCents()` | maximum price in cents |

| Public signature | Contract |
| --- | --- |
| `ApiShopPriceStatistics(boolean available, String itemId, ApiShopPriceScope scope, int sampleCount, long medianPriceCents, long averagePriceCents, long minimumPriceCents, long maximumPriceCents)` | Creates the shop price statistics from the supplied values. |
| `static ApiShopPriceStatistics unavailable(String itemId, ApiShopPriceScope scope)` | Builds a result with no usable price sample. Check available before comparing prices. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiTransactionResult

`record net.austizz.ultimatebankingsystem.api.ApiTransactionResult`

Receipt for one financial change. Check success before using the transaction ID. Only one resulting balance is reported.

| Accessor | Meaning |
| --- | --- |
| `boolean success()` | whether the operation succeeded |
| `String reason()` | diagnostic or audit explanation for the action |
| `UUID transactionId()` | ledger entry UUID |
| `UUID senderAccountId()` | account debited by the transaction |
| `UUID receiverAccountId()` | account credited by the transaction |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `BigDecimal balanceAfter()` | resulting balance in dollars for the reported account |
| `String description()` | readable description recorded with this entry |

| Public signature | Contract |
| --- | --- |
| `ApiTransactionResult(boolean success, String reason, UUID transactionId, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, BigDecimal balanceAfter, String description)` | Constructs the record in the component order shown above. |
| `static ApiTransactionResult ok(UUID transactionId, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, BigDecimal balanceAfter, String description)` | Builds a successful result without invoking the underlying operation.<br>Returns posting outcome, transaction ID and reported balance. |
| `static ApiTransactionResult fail(String reason, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, BigDecimal balanceAfter, String description)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>Returns posting outcome, transaction ID and reported balance. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiTransactionSnapshot

`record net.austizz.ultimatebankingsystem.api.ApiTransactionSnapshot`

Point-in-time view of transaction data.

| Accessor | Meaning |
| --- | --- |
| `UUID transactionId()` | ledger entry UUID |
| `UUID senderAccountId()` | account debited by the transaction |
| `UUID receiverAccountId()` | account credited by the transaction |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `LocalDateTime timestamp()` | date and time of the ledger posting |
| `String description()` | readable description recorded with this entry |

| Public signature | Contract |
| --- | --- |
| `ApiTransactionSnapshot(UUID transactionId, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, LocalDateTime timestamp, String description)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |
