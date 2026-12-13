# UBS API · Organization

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiOrganizationAccessRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccessRequest`

Input for the organization access operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `UUID targetPlayerId()` | player selected as the operation target |
| `String role()` | role governing delegated access |
| `Set<ApiOrganizationPermission> permissions()` | effective or requested permission set |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAccessRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, UUID targetPlayerId, String role, Set<ApiOrganizationPermission> permissions)` | Creates the organization access request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationActor

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationActor`

Authenticated authority for organization operations. Choose the narrowest applicable identity.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActorType type()` | classification used to interpret this value |
| `UUID playerId()` | Minecraft player UUID |
| `String integrationNamespace()` | scope owned by the authenticated integration |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationActor(ApiOrganizationActorType type, UUID playerId, String integrationNamespace)` | Creates the organization actor from the supplied values. |
| `static ApiOrganizationActor player(UUID playerId)` | Constructs a player actor from a verified player UUID. |
| `static ApiOrganizationActor integration(String namespace)` | Constructs an integration actor scoped to the caller's own namespace.<br>`namespace` — namespace controlled by the calling integration |
| `static ApiOrganizationActor officialSystem()` | Constructs the trusted system authority. Never select this actor from user input. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationPermission

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationPermission`

Individual account rights checked against the acting member.

- `VIEW_BALANCE` — Grants the individual right to view balance.
- `VIEW_TRANSACTIONS` — Grants the individual right to view transactions.
- `DEPOSIT` — Grants the individual right to deposit.
- `WITHDRAW` — Grants the individual right to withdraw.
- `TRANSFER` — Grants the individual right to transfer.
- `MANAGE_MEMBERS` — Grants the individual right to manage members.
- `MANAGE_ACCOUNT` — Grants the individual right to manage account.
- `MANAGE_LIMITS` — Grants the individual right to manage limits.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationPermission[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationPermission valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationActorType

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationActorType`

Identifies the trust boundary used to authorize an organization request.

- `PLAYER` — A Minecraft player identified by UUID.
- `INTEGRATION` — A caller scoped to its own integration namespace.
- `OFFICIAL_SYSTEM` — Trusted in-process system adapter only. Never grant this authority to a remote user.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationActorType[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationActorType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationAccountActionRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccountActionRequest`

Input for the organization account action operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `String reason()` | diagnostic or audit explanation for the action |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAccountActionRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, String reason)` | Creates the organization account action request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationAccountRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccountRequest`

Input for the organization account operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `String namespace()` | namespace controlled by the calling integration |
| `String externalId()` | organization identifier within the integration's namespace |
| `UUID bankId()` | UUID of the issuing bank |
| `String accountType()` | machine-readable product or account classification |
| `String displayName()` | human-readable label shown to the user |
| `String purpose()` | intended use recorded at creation |
| `Map<String,String> metadata()` | caller-supplied attributes subject to server validation |
| `UUID initialOwnerPlayerId()` | player receiving the initial owner grant |
| `BigDecimal perTransactionLimit()` | ceiling for one payment in dollars |
| `BigDecimal dailySpendingLimit()` | daily spending ceiling in dollars |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAccountRequest(ApiOrganizationActor actor, String idempotencyKey, String namespace, String externalId, UUID bankId, String accountType, String displayName, String purpose, Map<String,String> metadata, UUID initialOwnerPlayerId, BigDecimal perTransactionLimit, BigDecimal dailySpendingLimit)` | Creates the organization account request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationAccountSnapshot

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccountSnapshot`

Point-in-time view of organization account data.

| Accessor | Meaning |
| --- | --- |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `ApiOrganizationOwnerType ownerType()` | kind of external principal that owns this account |
| `String namespace()` | namespace controlled by the calling integration |
| `String externalId()` | organization identifier within the integration's namespace |
| `String displayName()` | human-readable label shown to the user |
| `String accountType()` | machine-readable product or account classification |
| `String purpose()` | intended use recorded at creation |
| `UUID bankId()` | UUID of the issuing bank |
| `String bankName()` | display name of the bank at snapshot time |
| `String bankStatus()` | current status of the institution holding the account |
| `ApiOrganizationAccountStatus status()` | current lifecycle or operation state |
| `BigDecimal balance()` | account balance in dollars, subject to visibility |
| `boolean balanceVisible()` | whether the viewer may rely on the returned balance |
| `BigDecimal perTransactionLimit()` | ceiling for one payment in dollars |
| `BigDecimal dailySpendingLimit()` | daily spending ceiling in dollars |
| `BigDecimal dailySpent()` | amount already charged against the daily limit |
| `Map<String,String> metadata()` | caller-supplied attributes subject to server validation |
| `List<ApiOrganizationMemberSnapshot> members()` | participants and their current state |
| `Set<ApiOrganizationPermission> viewerPermissions()` | effective grants for the requesting actor |
| `String createdBy()` | actor recorded as the account creator |
| `Instant createdAt()` | creation time recorded by the server |
| `Instant updatedAt()` | last recorded change time |
| `Instant closedAt()` | closure time when the account is closed |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAccountSnapshot(UUID accountId, ApiOrganizationOwnerType ownerType, String namespace, String externalId, String displayName, String accountType, String purpose, UUID bankId, String bankName, String bankStatus, ApiOrganizationAccountStatus status, BigDecimal balance, boolean balanceVisible, BigDecimal perTransactionLimit, BigDecimal dailySpendingLimit, BigDecimal dailySpent, Map<String,String> metadata, List<ApiOrganizationMemberSnapshot> members, Set<ApiOrganizationPermission> viewerPermissions, String createdBy, Instant createdAt, Instant updatedAt, Instant closedAt)` | Creates the organization account snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationOwnerType

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationOwnerType`

Identifies the kind of organization owner in an account projection.

- `EXTERNAL` — An organization identified by an external ID and namespace.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationOwnerType[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationOwnerType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationAccountStatus

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccountStatus`

Operational state that controls permitted account changes.

- `OPEN` — Available for authorized operations.
- `FROZEN` — Restricted pending a status change.
- `CLOSED` — The account has been closed.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationAccountStatus[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationAccountStatus valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationMemberSnapshot

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationMemberSnapshot`

Point-in-time view of organization member data.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `String role()` | role governing delegated access |
| `Set<ApiOrganizationPermission> permissions()` | effective or requested permission set |
| `Instant grantedAt()` | time the member grant was recorded |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationMemberSnapshot(UUID playerId, String role, Set<ApiOrganizationPermission> permissions, Instant grantedAt)` | Creates the organization member snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationAccountUpdateRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAccountUpdateRequest`

Input for the organization account update operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `String displayName()` | human-readable label shown to the user |
| `String accountType()` | machine-readable product or account classification |
| `String purpose()` | intended use recorded at creation |
| `Map<String,String> metadata()` | caller-supplied attributes subject to server validation |
| `BigDecimal perTransactionLimit()` | ceiling for one payment in dollars |
| `BigDecimal dailySpendingLimit()` | daily spending ceiling in dollars |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAccountUpdateRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, String displayName, String accountType, String purpose, Map<String,String> metadata, BigDecimal perTransactionLimit, BigDecimal dailySpendingLimit)` | Creates the organization account update request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationAuditQuery

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationAuditQuery`

Filters applied to the organization audit history visible to the caller.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String namespace()` | namespace controlled by the calling integration |
| `String externalId()` | organization identifier within the integration's namespace |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `String externalReference()` | caller's stable reconciliation reference |
| `String category()` | classification used for filtering and reporting |
| `UUID actorPlayerId()` | verified player acting on the request, when applicable |
| `Instant since()` | lower time bound for the query |
| `Instant until()` | upper time bound for the query |
| `int limit()` | maximum records, default 100 and capped at 10,000 |
| `boolean includeFailed()` | whether the history query includes unsuccessful operations |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationAuditQuery(ApiOrganizationActor actor, String namespace, String externalId, UUID accountId, String externalReference, String category, UUID actorPlayerId, Instant since, Instant until, int limit, boolean includeFailed)` | Creates the organization audit query from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationBankStatusRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationBankStatusRequest`

Input for the organization bank status operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID bankId()` | UUID of the issuing bank |
| `String status()` | current lifecycle or operation state |
| `String reason()` | diagnostic or audit explanation for the action |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationBankStatusRequest(ApiOrganizationActor actor, String idempotencyKey, UUID bankId, String status, String reason)` | Creates the organization bank status request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationCapability

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationCapability`

Optional contracts that callers can discover through the organization provider.

- `ORGANIZATION_ACCOUNTS` — Advertises support for organization accounts.
- `NAMESPACED_EXTERNAL_OWNERS` — Advertises support for namespaced external owners.
- `CUSTOM_ACCOUNT_TYPES` — Advertises support for custom account types.
- `SHARED_ACCESS` — Advertises support for shared access.
- `FINE_GRAINED_PERMISSIONS` — Advertises support for fine grained permissions.
- `ACCOUNT_LIFECYCLE` — Advertises support for account lifecycle.
- `LEADERSHIP_TRANSFER` — Advertises support for leadership transfer.
- `IDEMPOTENT_TRANSACTIONS` — Advertises support for idempotent transactions.
- `UNIQUE_EXTERNAL_REFERENCES` — Advertises support for unique external references.
- `CANCELLABLE_OPERATIONS` — Advertises support for cancellable operations.
- `SOURCE_AND_SINK_OPERATIONS` — Advertises support for source and sink operations.
- `ATOMIC_TRANSFERS` — Advertises support for atomic transfers.
- `ORGANIZATION_LIMITS` — Advertises support for organization limits.
- `AUDIT_QUERIES` — Advertises support for audit queries.
- `PERSISTED_EVENTS` — Advertises support for persisted events.
- `BANK_STATUS_EVENTS` — Advertises support for bank status events.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationCapability[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationCapability valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationEventQuery

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationEventQuery`

Filters applied to the organization event history visible to the caller.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String namespace()` | namespace controlled by the calling integration |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `ApiOrganizationEventType type()` | classification used to interpret this value |
| `Instant since()` | lower time bound for the query |
| `Instant until()` | upper time bound for the query |
| `int limit()` | maximum number of matching records requested |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationEventQuery(ApiOrganizationActor actor, String namespace, UUID accountId, ApiOrganizationEventType type, Instant since, Instant until, int limit)` | Creates the organization event query from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationEventType

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationEventType`

Transition recorded in the organization audit stream.

- `ACCOUNT_CREATED` — Audit event for the account created transition.
- `ACCOUNT_UPDATED` — Audit event for the account updated transition.
- `ACCOUNT_CLOSED` — Audit event for the account closed transition.
- `ACCOUNT_FROZEN` — Audit event for the account frozen transition.
- `ACCOUNT_REOPENED` — Audit event for the account reopened transition.
- `ACCESS_CHANGED` — Audit event for the access changed transition.
- `LEADERSHIP_TRANSFERRED` — Audit event for the leadership transferred transition.
- `TRANSACTION_SUCCEEDED` — Audit event for the transaction succeeded transition.
- `TRANSACTION_FAILED` — Audit event for the transaction failed transition.
- `TRANSACTION_CANCELLED` — Audit event for the transaction cancelled transition.
- `OPERATION_FAILED` — Audit event for the operation failed transition.
- `OPERATION_CANCELLED` — Audit event for the operation cancelled transition.
- `BANK_SUSPENDED` — Audit event for the bank suspended transition.
- `BANK_LOCKDOWN` — Audit event for the bank lockdown transition.
- `BANK_REOPENED` — Audit event for the bank reopened transition.
- `BANK_REVOKED` — Audit event for the bank revoked transition.
- `BANK_STATUS_CHANGED` — Audit event for the bank status changed transition.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationEventType[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationEventType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationEventSnapshot

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationEventSnapshot`

Point-in-time view of organization event data.

| Accessor | Meaning |
| --- | --- |
| `UUID eventId()` | stable identifier of the persisted event |
| `ApiOrganizationEventType type()` | classification used to interpret this value |
| `Instant occurredAt()` | time assigned to the recorded event or posting |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `List<UUID> affectedAccountIds()` | account IDs to refresh after settlement |
| `UUID bankId()` | UUID of the issuing bank |
| `ApiOrganizationActorType actorType()` | source of authority used to validate the command |
| `UUID actorPlayerId()` | verified player acting on the request, when applicable |
| `String actorNamespace()` | namespace of the acting integration, when applicable |
| `String externalReference()` | caller's stable reconciliation reference |
| `String category()` | classification used for filtering and reporting |
| `String code()` | machine-readable outcome code |
| `String message()` | human-readable message for display |
| `Map<String,String> metadata()` | caller-supplied attributes subject to server validation |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationEventSnapshot(UUID eventId, ApiOrganizationEventType type, Instant occurredAt, UUID accountId, List<UUID> affectedAccountIds, UUID bankId, ApiOrganizationActorType actorType, UUID actorPlayerId, String actorNamespace, String externalReference, String category, String code, String message, Map<String,String> metadata)` | Creates the organization event snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationLeadershipTransferRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationLeadershipTransferRequest`

Input for the organization leadership transfer operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `UUID newLeaderPlayerId()` | player to receive the owner role |
| `String demotedRole()` | non-owner role assigned to the former leader |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationLeadershipTransferRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, UUID newLeaderPlayerId, String demotedRole)` | Creates the organization leadership transfer request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationMoneyRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationMoneyRequest`

Durable organization payment instruction. An external reference identifies the business transaction independently of retry identity.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `UUID counterpartyAccountId()` | other side of a transfer, when required |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `String externalReference()` | caller's stable reconciliation reference |
| `String category()` | classification used for filtering and reporting |
| `String description()` | readable description recorded with this entry |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationMoneyRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, UUID counterpartyAccountId, BigDecimal amount, String externalReference, String category, String description)` | Creates the organization money request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationOperationResult

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationOperationResult`

Organization receipt. Only SUCCEEDED confirms settlement. Reconcile PENDING with the original operation key.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationOperationStatus status()` | current lifecycle or operation state |
| `String code()` | machine-readable outcome code |
| `String message()` | human-readable message for display |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID operationId()` | durable receipt identifier |
| `boolean duplicate()` | whether this result replays a previous operation |
| `long revision()` | server revision for reconciliation |
| `Instant completedAt()` | completion time, when settled |
| `List<UUID> transactionIds()` | ledger entries produced by this operation |
| `List<UUID> affectedAccountIds()` | account IDs to refresh after settlement |
| `ApiOrganizationAccountSnapshot account()` | resulting account view, when supplied |
| `List<ApiOrganizationTransactionSnapshot> transactions()` | retained ledger entries matching the request |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationOperationResult(ApiOrganizationOperationStatus status, String code, String message, String idempotencyKey, UUID operationId, boolean duplicate, long revision, Instant completedAt, List<UUID> transactionIds, List<UUID> affectedAccountIds, ApiOrganizationAccountSnapshot account, List<ApiOrganizationTransactionSnapshot> transactions)` | Creates the organization operation result from the supplied values. |
| `boolean success()` | Tests whether the operation completed successfully. A replay can also be successful. |
| `ApiOrganizationOperationResult asDuplicate()` | Copies the recorded outcome with the duplicate flag set, without reapplying effects.<br>Returns operation receipt with status, code and affected accounts. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationOperationStatus

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationOperationStatus`

Lifecycle state of a recorded organization command. Only SUCCEEDED confirms settlement.

- `PENDING` — The request has no final receipt yet. Reconcile using its original key.
- `SUCCEEDED` — The operation completed successfully.
- `FAILED` — The operation was rejected or failed. Check the accompanying reason.
- `CANCELLED` — The pending operation was cancelled before execution.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationOperationStatus[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationOperationStatus valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationTransactionSnapshot

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationTransactionSnapshot`

Point-in-time view of organization transaction data.

| Accessor | Meaning |
| --- | --- |
| `UUID transactionId()` | ledger entry UUID |
| `UUID senderAccountId()` | account debited by the transaction |
| `UUID receiverAccountId()` | account credited by the transaction |
| `BigDecimal amount()` | dollar amount, with at most two decimal places for economy mutations |
| `Instant occurredAt()` | time assigned to the recorded event or posting |
| `String namespace()` | namespace controlled by the calling integration |
| `String externalReference()` | caller's stable reconciliation reference |
| `String category()` | classification used for filtering and reporting |
| `String description()` | readable description recorded with this entry |
| `ApiOrganizationOperationStatus status()` | current lifecycle or operation state |
| `String operationCode()` | outcome code of the associated operation |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationTransactionSnapshot(UUID transactionId, UUID senderAccountId, UUID receiverAccountId, BigDecimal amount, Instant occurredAt, String namespace, String externalReference, String category, String description, ApiOrganizationOperationStatus status, String operationCode)` | Creates the organization transaction snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationOperationType

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationOperationType`

Identifies the command associated with an organization operation.

- `CREATE_ACCOUNT` — Command to create account.
- `UPDATE_ACCOUNT` — Command to update account.
- `CLOSE_ACCOUNT` — Command to close account.
- `SET_STATUS` — Command to set status.
- `SET_MEMBER_ACCESS` — Command to set member access.
- `REMOVE_MEMBER` — Command to remove member.
- `TRANSFER_LEADERSHIP` — Command to transfer leadership.
- `TRANSFER` — Moves funds between two specified accounts.
- `SOURCE_FUNDS` — Command to source funds.
- `SINK_FUNDS` — Command to sink funds.
- `SET_BANK_STATUS` — Command to set bank status.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationOperationType[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationOperationType valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## ApiOrganizationRole

`enum net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationRole`

Predefined permission bundles. Inspect effective permissions for customized members.

- `NONE` — No access is granted.
- `VIEWER` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS.
- `DEPOSITOR` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS, DEPOSIT.
- `SPENDER` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS, TRANSFER.
- `TREASURER` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS, DEPOSIT, WITHDRAW, TRANSFER.
- `ADMINISTRATOR` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS, DEPOSIT, WITHDRAW, TRANSFER, MANAGE_MEMBERS, MANAGE_ACCOUNT, MANAGE_LIMITS.
- `OWNER` — Default grants are VIEW_BALANCE, VIEW_TRANSACTIONS, DEPOSIT, WITHDRAW, TRANSFER, MANAGE_MEMBERS, MANAGE_ACCOUNT, MANAGE_LIMITS.
- `CUSTOM` — Use the explicitly granted permissions.

| Public signature | Contract |
| --- | --- |
| `static ApiOrganizationRole[] values()` | Returns the constants in declaration order. |
| `static ApiOrganizationRole valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |
| `Set<ApiOrganizationPermission> defaultPermissions()` | Lists the role's baseline permissions. Check actual grants before authorizing a request. |
| `static ApiOrganizationRole parse(String value)` | Parses an organization role. Blank input becomes NONE and unknown nonblank input becomes CUSTOM.<br>`value` — new setting or payload supplied by the caller |

## ApiOrganizationStatusRequest

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationStatusRequest`

Input for the organization status operation. Submit through the matching provider.

| Accessor | Meaning |
| --- | --- |
| `ApiOrganizationActor actor()` | caller identity used for authorization |
| `String idempotencyKey()` | stable command key to reuse only for identical retries |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `ApiOrganizationAccountStatus status()` | current lifecycle or operation state |
| `String reason()` | diagnostic or audit explanation for the action |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationStatusRequest(ApiOrganizationActor actor, String idempotencyKey, UUID accountId, ApiOrganizationAccountStatus status, String reason)` | Creates the organization status request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiOrganizationValidationResult

`record net.austizz.ultimatebankingsystem.api.organization.ApiOrganizationValidationResult`

Point-in-time permission decision. The corresponding mutation rechecks access before execution.

| Accessor | Meaning |
| --- | --- |
| `boolean allowed()` | whether the requested access is granted |
| `String code()` | machine-readable outcome code |
| `String message()` | human-readable message for display |
| `UUID accountId()` | UBS account UUID, distinct from the owning player and bank |
| `Set<ApiOrganizationPermission> permissions()` | effective or requested permission set |
| `Instant evaluatedAt()` | time at which the access check ran |

| Public signature | Contract |
| --- | --- |
| `ApiOrganizationValidationResult(boolean allowed, String code, String message, UUID accountId, Set<ApiOrganizationPermission> permissions, Instant evaluatedAt)` | Creates the organization validation result from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## OrganizationApiEvent

`class net.austizz.ultimatebankingsystem.api.organization.events.OrganizationApiEvent`

Live server-side notification for integrations. The immutable snapshot is also persisted by UBS, so integrations that were offline can reconcile through UltimateOrganizationApi.events.

| Public signature | Contract |
| --- | --- |
| `OrganizationApiEvent(ApiOrganizationEventSnapshot snapshot)` | Creates the organization api event for this dispatch.<br>`snapshot` — immutable event data captured by the server |
| `ApiOrganizationEventSnapshot snapshot()` | Returns the event data captured at dispatch. |

## UbsOrganizationApiEvent

`class net.austizz.ultimatebankingsystem.api.organization.events.UbsOrganizationApiEvent`

Server-side organization API event data.

| Public signature | Contract |
| --- | --- |
| `UbsOrganizationApiEvent(ApiOrganizationEventSnapshot snapshot)` | Creates the ubs organization api event for this dispatch.<br>`snapshot` — immutable event data captured by the server |
| `ApiOrganizationEventSnapshot snapshot()` | Returns the event data captured at dispatch. |

## UltimateOrganizationApi

`interface net.austizz.ultimatebankingsystem.api.organization.UltimateOrganizationApi`

Organization ledger with namespace isolation, member permissions and durable operation receipts. Submit changes on the server thread.

| Public signature | Contract |
| --- | --- |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `Set<ApiOrganizationCapability> getCapabilities()` | Lists advertised organization features for integration negotiation. |
| `boolean supports(ApiOrganizationCapability capability)` | Checks one organization feature before constructing a request.<br>`capability` — feature to check before calling the extension |
| `Optional<ApiOrganizationOperationResult> findOperation(String idempotencyKey)` | Looks up a stored receipt by idempotency key. Keep the same key and payload on retry.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>Returns the matching value, or empty when unavailable. |
| `ApiOrganizationOperationResult cancelOperation(String idempotencyKey, ApiOrganizationActor actor, String reason)` | Attempts to cancel an operation by its original key. Cannot reverse an already settled transfer.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>`actor` — caller identity used for authorization<br>`reason` — diagnostic or audit explanation for the action<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult createAccount(ApiOrganizationAccountRequest request)` | Registers an organization account under an integration namespace, external ID and bank. Save its returned account ID.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `Optional<ApiOrganizationAccountSnapshot> getAccount(UUID accountId, ApiOrganizationActor viewer)` | Reads a viewer-scoped account. Check balanceVisible before displaying its balance.<br>`accountId` — UBS account UUID, distinct from the owning player and bank<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiOrganizationAccountSnapshot> findAccount(String namespace, String externalId, UUID bankId, ApiOrganizationActor viewer)` | Resolves a namespace, external ID and bank to the viewer's account projection.<br>`namespace` — namespace controlled by the calling integration<br>`externalId` — organization identifier within the integration's namespace<br>`bankId` — UUID of the issuing bank<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `List<ApiOrganizationAccountSnapshot> listAccounts(String namespace, UUID bankId, ApiOrganizationActor viewer)` | Lists organization accounts visible to the actor within the supplied namespace and bank scope.<br>`namespace` — namespace controlled by the calling integration<br>`bankId` — UUID of the issuing bank<br>`viewer` — identity whose access rules filter the returned data |
| `ApiOrganizationOperationResult updateAccount(ApiOrganizationAccountUpdateRequest request)` | Applies account metadata and spending policy changes after authorization.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult closeAccount(ApiOrganizationAccountActionRequest request)` | Requests closure after server validation. Keep the receipt and audit history.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setStatus(ApiOrganizationStatusRequest request)` | Changes the organization's account status with an audit reason.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setMemberAccess(ApiOrganizationAccessRequest request)` | Assigns the specified member role and permission grants after authority checks.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult removeMember(ApiOrganizationAccessRequest request)` | Revokes a member's account access without deleting the account.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult transferLeadership(ApiOrganizationLeadershipTransferRequest request)` | Appoints a new leader and applies the requested role to the outgoing leader.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationValidationResult validateAccess(UUID accountId, ApiOrganizationActor actor, ApiOrganizationPermission permission)` | Evaluates a single permission against current policy without applying an operation.<br>`accountId` — UBS account UUID, distinct from the owning player and bank<br>`actor` — caller identity used for authorization<br>`permission` — single access right to evaluate |
| `ApiOrganizationOperationResult transfer(ApiOrganizationMoneyRequest request)` | Settles a transfer to the counterparty account under the actor's permissions and spending limits.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult sourceFunds(ApiOrganizationMoneyRequest request)` | Credits an organization from an authorized external source. Use transfer when both balances are held in UBS.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult sinkFunds(ApiOrganizationMoneyRequest request)` | Debits an organization to an authorized external sink. Use transfer to credit another UBS account.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setBankStatus(ApiOrganizationBankStatusRequest request)` | Requests a bank-wide status change under the organization API's authority checks.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `Optional<ApiOrganizationTransactionSnapshot> findTransactionByExternalReference(String namespace, String externalReference, ApiOrganizationActor viewer)` | Resolves the integration's external transaction reference within its namespace and viewer permissions.<br>`namespace` — namespace controlled by the calling integration<br>`externalReference` — caller's stable reconciliation reference<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `List<ApiOrganizationTransactionSnapshot> audit(ApiOrganizationAuditQuery query)` | Reads visible transaction history under the query's filters, time range and limit.<br>`query` — filters and caller scope for the history request |
| `List<ApiOrganizationEventSnapshot> events(ApiOrganizationEventQuery query)` | Queries recorded organization events using actor scope and the requested type and time filters.<br>`query` — filters and caller scope for the history request |

## UltimateOrganizationApiImpl

`class net.austizz.ultimatebankingsystem.api.organization.UltimateOrganizationApiImpl`

General organization-account adapter. Organization state is kept separately from the legacy player access-role fields so new integrations cannot change the behaviour of existing personal accounts.

| Public signature | Contract |
| --- | --- |
| `UltimateOrganizationApiImpl()` | Creates a UBS service instance. Integrations should use the shared provider. |
| `UltimateOrganizationApiImpl(Supplier<CentralBank> centralBankSupplier, UltimateEconomyApi economyApi)` | Creates a UBS service instance. Integrations should use the shared provider.<br>`centralBankSupplier` — internal resolver for the current world's ledger<br>`economyApi` — service handling underlying monetary operations |
| `String getApiVersion()` | Identifies the contract version implemented by this module. Check capabilities before using optional features. |
| `Set<ApiOrganizationCapability> getCapabilities()` | Lists advertised organization features for integration negotiation. |
| `boolean supports(ApiOrganizationCapability capability)` | Checks one organization feature before constructing a request.<br>`capability` — feature to check before calling the extension |
| `Optional<ApiOrganizationOperationResult> findOperation(String idempotencyKey)` | Looks up a stored receipt by idempotency key. Keep the same key and payload on retry.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>Returns the matching value, or empty when unavailable. |
| `ApiOrganizationOperationResult cancelOperation(String idempotencyKey, ApiOrganizationActor actor, String reason)` | Attempts to cancel an operation by its original key. Cannot reverse an already settled transfer.<br>`idempotencyKey` — stable command key to reuse only for identical retries<br>`actor` — caller identity used for authorization<br>`reason` — diagnostic or audit explanation for the action<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult createAccount(ApiOrganizationAccountRequest request)` | Registers an organization account under an integration namespace, external ID and bank. Save its returned account ID.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `Optional<ApiOrganizationAccountSnapshot> getAccount(UUID accountId, ApiOrganizationActor viewer)` | Reads a viewer-scoped account. Check balanceVisible before displaying its balance.<br>`accountId` — UBS account UUID, distinct from the owning player and bank<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiOrganizationAccountSnapshot> findAccount(String namespace, String externalId, UUID bankId, ApiOrganizationActor viewer)` | Resolves a namespace, external ID and bank to the viewer's account projection.<br>`namespace` — namespace controlled by the calling integration<br>`externalId` — organization identifier within the integration's namespace<br>`bankId` — UUID of the issuing bank<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `List<ApiOrganizationAccountSnapshot> listAccounts(String namespace, UUID bankId, ApiOrganizationActor viewer)` | Lists organization accounts visible to the actor within the supplied namespace and bank scope.<br>`namespace` — namespace controlled by the calling integration<br>`bankId` — UUID of the issuing bank<br>`viewer` — identity whose access rules filter the returned data |
| `ApiOrganizationOperationResult updateAccount(ApiOrganizationAccountUpdateRequest request)` | Applies account metadata and spending policy changes after authorization.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult closeAccount(ApiOrganizationAccountActionRequest request)` | Requests closure after server validation. Keep the receipt and audit history.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setStatus(ApiOrganizationStatusRequest request)` | Changes the organization's account status with an audit reason.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setMemberAccess(ApiOrganizationAccessRequest request)` | Assigns the specified member role and permission grants after authority checks.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult removeMember(ApiOrganizationAccessRequest request)` | Revokes a member's account access without deleting the account.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult transferLeadership(ApiOrganizationLeadershipTransferRequest request)` | Appoints a new leader and applies the requested role to the outgoing leader.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationValidationResult validateAccess(UUID accountId, ApiOrganizationActor actor, ApiOrganizationPermission permission)` | Evaluates a single permission against current policy without applying an operation.<br>`accountId` — UBS account UUID, distinct from the owning player and bank<br>`actor` — caller identity used for authorization<br>`permission` — single access right to evaluate |
| `ApiOrganizationOperationResult transfer(ApiOrganizationMoneyRequest request)` | Settles a transfer to the counterparty account under the actor's permissions and spending limits.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult sourceFunds(ApiOrganizationMoneyRequest request)` | Credits an organization from an authorized external source. Use transfer when both balances are held in UBS.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult sinkFunds(ApiOrganizationMoneyRequest request)` | Debits an organization to an authorized external sink. Use transfer to credit another UBS account.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `ApiOrganizationOperationResult setBankStatus(ApiOrganizationBankStatusRequest request)` | Requests a bank-wide status change under the organization API's authority checks.<br>`request` — validated input for this call<br>Returns operation receipt with status, code and affected accounts. |
| `Optional<ApiOrganizationTransactionSnapshot> findTransactionByExternalReference(String namespace, String externalReference, ApiOrganizationActor viewer)` | Resolves the integration's external transaction reference within its namespace and viewer permissions.<br>`namespace` — namespace controlled by the calling integration<br>`externalReference` — caller's stable reconciliation reference<br>`viewer` — identity whose access rules filter the returned data<br>Returns the matching value, or empty when unavailable. |
| `List<ApiOrganizationTransactionSnapshot> audit(ApiOrganizationAuditQuery query)` | Reads visible transaction history under the query's filters, time range and limit.<br>`query` — filters and caller scope for the history request |
| `List<ApiOrganizationEventSnapshot> events(ApiOrganizationEventQuery query)` | Queries recorded organization events using actor scope and the requested type and time filters.<br>`query` — filters and caller scope for the history request |
