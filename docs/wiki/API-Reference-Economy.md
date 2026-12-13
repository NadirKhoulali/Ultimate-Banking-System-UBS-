# UBS API · Economy

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiAccessibleAccountSnapshot

`record net.austizz.ultimatebankingsystem.api.economy.ApiAccessibleAccountSnapshot`

One visible account with principal identity and effective access. Visibility does not imply ownership.

| Accessor | Meaning |
| --- | --- |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `ApiAccountPrincipalType principalType()` | ownership model, independent of access grants |
| `String principalId()` | durable player or institution identifier |
| `UUID playerId()` | Minecraft player UUID |
| `UUID bankId()` | UUID of the issuing bank |
| `String bankName()` | display name of the bank at snapshot time |
| `String bankStatus()` | current status of the institution holding the account |
| `String accountType()` | machine-readable product or account classification |
| `String accountTypeLabel()` | display name of the account type |
| `String businessLabel()` | display label for a business account |
| `BigDecimal balance()` | account balance in dollars, subject to visibility |
| `boolean primary()` | whether this is the player's default account |
| `boolean frozen()` | whether account operations are restricted |
| `String frozenReason()` | explanation of the current freeze, when supplied |
| `Map<UUID,ApiAccountRole> accessRoles()` | explicit grants indexed by player |
| `ApiAccountRole viewerRole()` | effective role of the requesting viewer |
| `Set<ApiAccountCapability> capabilities()` | operations supported in this context |
| `LocalDateTime createdAt()` | creation time recorded by the server |

| Public signature | Contract |
| --- | --- |
| `ApiAccessibleAccountSnapshot(UUID accountId, ApiAccountPrincipalType principalType, String principalId, UUID playerId, UUID bankId, String bankName, String bankStatus, String accountType, String accountTypeLabel, String businessLabel, BigDecimal balance, boolean primary, boolean frozen, String frozenReason, Map<UUID,ApiAccountRole> accessRoles, ApiAccountRole viewerRole, Set<ApiAccountCapability> capabilities, LocalDateTime createdAt)` | Creates the accessible account snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiAccountPrincipalType

`enum net.austizz.ultimatebankingsystem.api.economy.ApiAccountPrincipalType`

Distinguishes a human owner from an institution independently of account grants.

- `PLAYER` — A Minecraft player identified by UUID.
- `INSTITUTION` — A non-player owner identified by a durable principal ID.

| Public signature | Contract |
| --- | --- |
| `static ApiAccountPrincipalType[] values()` | Returns the constants in declaration order. |
| `static ApiAccountPrincipalType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiAccountRole

`enum net.austizz.ultimatebankingsystem.api.economy.ApiAccountRole`

Cumulative access levels for accounts visible in economy snapshots.

- `NONE` — Grants no account capabilities.
- `VIEW` — Grants VIEW.
- `DEPOSIT` — Grants VIEW, DEPOSIT.
- `WITHDRAW` — Grants VIEW, DEPOSIT, WITHDRAW.
- `MANAGE` — Grants VIEW, DEPOSIT, WITHDRAW, MANAGE.
- `OWNER` — Grants VIEW, DEPOSIT, WITHDRAW, MANAGE.

| Public signature | Contract |
| --- | --- |
| `static ApiAccountRole[] values()` | Returns the constants in declaration order. |
| `static ApiAccountRole valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `Set<ApiAccountCapability> capabilities()` | Lists effective permissions implied by this economy role. |
| `static ApiAccountRole parse(String value)` | Parses a role case-insensitively. Unknown or blank input grants NONE.<br>`value` — new setting or payload supplied by the caller |

## ApiAccountCapability

`enum net.austizz.ultimatebankingsystem.api.economy.ApiAccountCapability`

Actions available to a viewer of an account projection.

- `VIEW` — Permits reading the account.
- `DEPOSIT` — Permits the corresponding deposit operation.
- `WITHDRAW` — Permits the corresponding withdraw operation.
- `MANAGE` — Includes account administration.

| Public signature | Contract |
| --- | --- |
| `static ApiAccountCapability[] values()` | Returns the constants in declaration order. |
| `static ApiAccountCapability valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiEconomyActorType

`enum net.austizz.ultimatebankingsystem.api.economy.ApiEconomyActorType`

Authority under which an economy command is evaluated.

- `PLAYER` — A Minecraft player identified by UUID.
- `OFFICIAL_SYSTEM` — Trusted in-process system adapter only. Never grant this authority to a remote user.

| Public signature | Contract |
| --- | --- |
| `static ApiEconomyActorType[] values()` | Returns the constants in declaration order. |
| `static ApiEconomyActorType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiEconomyOperationRequest

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomyOperationRequest`

One replayable economy command. Preserve the exact request across retries, including metadata and transfer legs.

| Accessor | Meaning |
| --- | --- |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `ApiEconomyOperationType type()` | classification used to interpret this value |
| `ApiEconomyActorType actorType()` | source of authority used to validate the command |
| `UUID actorPlayerId()` | verified player acting on the request, when applicable |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `UUID counterpartyAccountId()` | other side of a transfer, when required |
| `UUID bankId()` | UUID of the issuing bank |
| `UUID targetPlayerId()` | player selected as the operation target |
| `String institutionId()` | stable identity of the non-player principal |
| `String escrowId()` | stable identifier of the held funds |
| `String role()` | role governing delegated access |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `String reference()` | ledger description for audit, independent of the idempotency key |
| `Map<String,String> metadata()` | caller-supplied attributes subject to server validation |
| `List<ApiEconomyTransferLeg> legs()` | individual movements making up this operation |

| Public signature | Contract |
| --- | --- |
| `ApiEconomyOperationRequest(String idempotencyKey, ApiEconomyOperationType type, ApiEconomyActorType actorType, UUID actorPlayerId, UUID accountId, UUID counterpartyAccountId, UUID bankId, UUID targetPlayerId, String institutionId, String escrowId, String role, BigDecimal amount, String reference, Map<String,String> metadata, List<ApiEconomyTransferLeg> legs)` | Creates the economy operation request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomyOperationType

`enum net.austizz.ultimatebankingsystem.api.economy.ApiEconomyOperationType`

Selects the required accounts, target identity and validation rules of an economy request.

- `TRANSFER` — Moves funds between two specified accounts.
- `TRANSFER_TO_PRIMARY` — Pays the current primary account of the target player.
- `SET_PRIMARY_ACCOUNT` — Changes which account receives primary payments.
- `PROVISION_INSTITUTION_ACCOUNT` — Creates an account for a persistent institution.
- `SET_ACCESS_ROLE` — Updates an account grant for a target player.
- `SET_ACCOUNT_FROZEN` — Changes the target account freeze flag.
- `ADMIN_DEPOSIT` — Credits a balance under trusted administrative authority.
- `ADMIN_WITHDRAW` — Debits a balance under trusted administrative authority.
- `CREATE_ESCROW` — Creates a holding arrangement for subsequent funding.
- `FUND_ESCROW` — Moves a contribution into escrow.
- `RELEASE_ESCROW` — Settles held funds to the intended recipients.
- `REFUND_ESCROW` — Returns held contributions.

| Public signature | Contract |
| --- | --- |
| `static ApiEconomyOperationType[] values()` | Returns the constants in declaration order. |
| `static ApiEconomyOperationType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiEconomyTransferLeg

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomyTransferLeg`

A single directed movement of dollars in a multi-leg command.

| Accessor | Meaning |
| --- | --- |
| `UUID senderAccountId()` | account debited by the transaction |
| `UUID receiverAccountId()` | account credited by the transaction |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `String reference()` | ledger description for audit, independent of the idempotency key |

| Public signature | Contract |
| --- | --- |
| `ApiEconomyTransferLeg(UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, String reference)` | Creates the economy transfer leg from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomyOperationResult

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomyOperationResult`

Outcome of an economy operation request. Check the outcome before using returned data.

| Accessor | Meaning |
| --- | --- |
| `ApiEconomyOperationStatus status()` | current lifecycle or operation state |
| `String code()` | machine-readable outcome code |
| `String message()` | human-readable message for display |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID operationId()` | durable receipt identifier |
| `boolean duplicate()` | whether this result replays a previous operation |
| `long revision()` | server revision for reconciliation |
| `Instant completedAt()` | completion time, when settled |
| `List<UUID> transactionIds()` | ledger entries produced by this operation |
| `List<UUID> affectedAccountIds()` | account IDs to refresh after settlement |
| `ApiEscrowSnapshot escrow()` | state of the affected holding arrangement, if applicable |

| Public signature | Contract |
| --- | --- |
| `ApiEconomyOperationResult(ApiEconomyOperationStatus status, String code, String message, String idempotencyKey, UUID operationId, boolean duplicate, long revision, Instant completedAt, List<UUID> transactionIds, List<UUID> affectedAccountIds, ApiEscrowSnapshot escrow)` | Creates the economy operation result from the supplied values. |
| `boolean success()` | Tests whether the operation completed successfully. A replay can also be successful. |
| `ApiEconomyOperationResult asDuplicate()` | Copies the recorded outcome with the duplicate flag set, without reapplying effects.<br>Returns settlement receipt including replay status. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomyOperationStatus

`enum net.austizz.ultimatebankingsystem.api.economy.ApiEconomyOperationStatus`

Final outcome persisted for a replayable economy command.

- `SUCCEEDED` — The operation completed successfully.
- `FAILED` — The operation was rejected or failed. Check the accompanying reason.

| Public signature | Contract |
| --- | --- |
| `static ApiEconomyOperationStatus[] values()` | Returns the constants in declaration order. |
| `static ApiEconomyOperationStatus valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiEscrowSnapshot

`record net.austizz.ultimatebankingsystem.api.economy.ApiEscrowSnapshot`

Point-in-time view of escrow data.

| Accessor | Meaning |
| --- | --- |
| `String escrowId()` | stable identifier of the held funds |
| `String purpose()` | intended use recorded at creation |
| `String status()` | current lifecycle or operation state |
| `UUID holdingAccountId()` | account containing funds awaiting settlement |
| `BigDecimal balance()` | account balance in dollars, subject to visibility |
| `List<UUID> contributorAccountIds()` | accounts that supplied the held funds |
| `Instant createdAt()` | creation time recorded by the server |
| `Instant completedAt()` | completion time, when settled |

| Public signature | Contract |
| --- | --- |
| `ApiEscrowSnapshot(String escrowId, String purpose, String status, UUID holdingAccountId, BigDecimal balance, List<UUID> contributorAccountIds, Instant createdAt, Instant completedAt)` | Creates the escrow snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomySnapshot

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomySnapshot`

Point-in-time view of economy data.

| Accessor | Meaning |
| --- | --- |
| `String apiVersion()` | version reported by the module producing this snapshot |
| `long revision()` | server revision for reconciliation |
| `Instant generatedAt()` | time the server captured this projection |
| `List<ApiAccessibleAccountSnapshot> accounts()` | account data in the requested scope |
| `List<ApiEconomyTransactionSnapshot> transactions()` | retained ledger entries matching the request |
| `List<ApiEscrowSnapshot> escrows()` | holding arrangements visible in this projection |

| Public signature | Contract |
| --- | --- |
| `ApiEconomySnapshot(String apiVersion, long revision, Instant generatedAt, List<ApiAccessibleAccountSnapshot> accounts, List<ApiEconomyTransactionSnapshot> transactions, List<ApiEscrowSnapshot> escrows)` | Creates the economy snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomyTransactionSnapshot

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomyTransactionSnapshot`

Point-in-time view of economy transaction data.

| Accessor | Meaning |
| --- | --- |
| `UUID transactionId()` | ledger entry UUID |
| `UUID senderAccountId()` | account debited by the transaction |
| `UUID receiverAccountId()` | account credited by the transaction |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `LocalDateTime occurredAt()` | time assigned to the recorded event or posting |
| `String description()` | readable description recorded with this entry |

| Public signature | Contract |
| --- | --- |
| `ApiEconomyTransactionSnapshot(UUID transactionId, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, LocalDateTime occurredAt, String description)` | Creates the economy transaction snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiEconomySnapshotRequest

`record net.austizz.ultimatebankingsystem.api.economy.ApiEconomySnapshotRequest`

Scope and history bounds for a point-in-time economy projection. Only a trusted adapter should request all accounts.

| Accessor | Meaning |
| --- | --- |
| `UUID viewerPlayerId()` | player whose grants determine visible accounts |
| `boolean includeAllAccounts()` | trusted reconciliation scope across owners |
| `boolean includeTransactions()` | whether retained ledger entries are requested |
| `Instant transactionsSince()` | earliest transaction timestamp to include |
| `int transactionLimit()` | requested history cap clamped to 0 through 50,000 |

| Public signature | Contract |
| --- | --- |
| `ApiEconomySnapshotRequest(UUID viewerPlayerId, boolean includeAllAccounts, boolean includeTransactions, Instant transactionsSince, int transactionLimit)` | Creates the economy snapshot request from the supplied values. |
| `static ApiEconomySnapshotRequest forPlayer(UUID playerId)` | Requests accounts visible to one player and up to 10,000 retained transactions since 366 days ago.<br>`playerId` — Minecraft player UUID |
| `static ApiEconomySnapshotRequest reconciliation()` | Requests an all-account snapshot and up to 50,000 transactions from the last 366 days. Restrict to a trusted adapter. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## UltimateEconomyApi

`interface net.austizz.ultimatebankingsystem.api.economy.UltimateEconomyApi`

Authoritative projection and command interface. Execute on the logical server thread and retain the original command key across retries.

| Public signature | Contract |
| --- | --- |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `ApiEconomySnapshot snapshot(ApiEconomySnapshotRequest request)` | Reads the requested projection and its economy revision on the logical server thread.<br>`request` — validated input for this call |
| `Optional<ApiEconomyOperationResult> findOperation(String idempotencyKey)` | Looks up a stored receipt by idempotency key. Keep the same key and payload on retry.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>Returns the matching value, or empty when unavailable. |
| `ApiEconomyOperationResult execute(ApiEconomyOperationRequest request)` | Submits one operation on the logical server thread. Identical retries return the saved outcome. A changed payload under the same key conflicts.<br>`request` — validated input for this call<br>Returns settlement receipt including replay status. |

## UltimateEconomyApiImpl

`class net.austizz.ultimatebankingsystem.api.economy.UltimateEconomyApiImpl`

UBS implementation of `UltimateEconomyApi`. Obtain the shared service from UltimateBankingApiProvider.

| Public signature | Contract |
| --- | --- |
| `UltimateEconomyApiImpl()` | Creates a UBS service instance. Integrations should use the shared provider. |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `ApiEconomySnapshot snapshot(ApiEconomySnapshotRequest request)` | Reads the requested projection and its economy revision on the logical server thread.<br>`request` — validated input for this call |
| `Optional<ApiEconomyOperationResult> findOperation(String idempotencyKey)` | Looks up a stored receipt by idempotency key. Keep the same key and payload on retry.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>Returns the matching value, or empty when unavailable. |
| `ApiEconomyOperationResult execute(ApiEconomyOperationRequest request)` | Submits one operation on the logical server thread. Identical retries return the saved outcome. A changed payload under the same key conflicts.<br>`request` — validated input for this call<br>Returns settlement receipt including replay status. |
