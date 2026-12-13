# Money, authority and failure handling

[Developer handbook](API-Index.md) · [Payment example](API-Examples.md) · [Operation types](Developer-API.md#idempotent-operations)

## Pick the correct operation

| Situation | API | What to keep |
| --- | --- | --- |
| Display a balance | `get().getBalance(accountId)` | Check `success()` before displaying `balanceAfter()`. A missing account can report zero with a failure. |
| Move money between two accounts in a trusted server action | `get().transfer(from, to, amount, reference)` | Check the transaction ID. The reference is descriptive and cannot prevent a second charge. |
| Retry a remote order or recover after a timeout | `economy().execute(request)` | Persist the request, idempotency key and receipt. Preserve your separate order fulfillment state. |
| Pay from a company or guild | `organizations().transfer(request)` | Persist the operation ID and business reference. Respect member grants and spending limits. |
| Deliver physical cash | `giveDollarBills` or `giveCoins` | Verify the inventory receipt. Pair with account changes only through a workflow that handles failure. |
| Sell verified career items | `jobs().sell(...)` | Use the returned payout and XP. The sale already handles inventory and payment. |

The basic finance interface accepts account IDs directly. Your integration must authenticate the player, verify ownership or granted authority, derive the price and destination from server state and prevent duplicate submissions. Never expose raw deposit, withdrawal or system calls to a client. Use `server.execute(...)` on the Minecraft server instance to hand work back from a background worker. Keep network waits off the server thread.

## Read the right units

| Value | Meaning | Example |
| --- | --- | --- |
| Finance `long` amount | Whole dollars | `25L` is $25.00 |
| Economy `BigDecimal` amount | Positive dollars with at most two decimals | `new BigDecimal("0.25")` is a quarter |
| Coin denomination and shelf quote | Cents | `25` is $0.25 |
| `ApiCashResult.totalDollarValue()` | Legacy name for denomination × pieces | Three 25-cent coins give **75 cents**. Three $5 bills give **15 dollars**. Check success first. |
| `getPlayerCashOnHand` | Whole dollars, fraction discarded | $2.75 returns `2`. Use `getPlayerCashOnHandCents` for `275`. |
| `ApiNotificationRequest.progress` | Fraction or sentinel | `0.5F` is 50%. `-1` hides and `-2` animates. |
| `PcAppNotification.progress` | Integer percentage or sentinel | `50` is 50%. `-1` hides and `-2` animates. |
| Cooldowns and display durations | Milliseconds when named `Millis` or `Ms` | `1500` is 1.5 seconds |
| Session durations | Server ticks when named `Ticks` | 20 ticks at normal speed are one second. |

For a successful basic deposit or withdrawal, `ApiTransactionResult.balanceAfter()` belongs to the changed account. For a transfer it belongs to the **sender**. Fetch the receiver separately if authorized. A direct deposit or withdrawal can use a synthetic external counterparty. Use the actual sender and receiver fields for reconciliation.

## Recover a payment

A durable key identifies a single command. For economy requests use 8–160 characters from letters, digits, dot, underscore, colon and hyphen. For example, persist `market:` plus the order UUID. Save the original operation type, actor, IDs, money value, description, metadata and legs alongside it.

1. Call `execute` once on the server thread. Save the receipt and operation ID.
2. On timeout, call `findOperation(originalKey)`. If the result is absent, determine whether the server was available. Retry the **identical** request with its original key.
3. Reconcile a successful receipt with the order's fulfillment state. Never issue an item twice for the same order. A replay may represent a paid order whose delivery did not finish.
4. For a failed receipt, use the machine-readable code to choose the next step. Preserve the original outcome. A genuinely new, corrected order needs its own key and authorization.

| Outcome | Response |
| --- | --- |
| `SERVER_UNAVAILABLE` | Wait until the ledger loads and reconcile using the original key. |
| `INVALID_IDEMPOTENCY_KEY` | Correct the invalid key format before the first valid submission. |
| `IDEMPOTENCY_CONFLICT` | Stop. Compare the saved request with the submitted one. Never silently create another order. |
| `ACCESS_DENIED` | Recheck the actor, permissions and source account. |
| `POLICY_LIMIT` | Explain the limit and wait for an eligible payment. |
| `RECEIVER_PRIMARY_NOT_FOUND` | Ask the recipient to select a primary account before authorizing a new attempt. |
| `OPERATION_IN_FLIGHT` during organization cancellation | Reconcile the original request. A started operation cannot be cancelled by this method. |

Organization receipts can also be `PENDING` or `CANCELLED`. Only the original actor can cancel a pending operation before execution begins. Cancellation cannot reverse a settled payment. Treat an unexpected code as unresolved until the record can be reconciled.

## History is bounded

The finance history helpers default to 50 entries for a nonpositive limit and cap requests at 500. The economy snapshot factories request the preceding 366 days with a limit of 10,000 for a player and 50,000 for reconciliation. The server may retain less. A custom snapshot request clamps the supplied limit to 0–50,000 and the reader uses 10,000 for a nonpositive value.

Use `forPlayer` for a player's visible accounts. Access grants do not make an institutional balance part of personal wealth. Only a trusted adapter should request `reconciliation()`. Keep your own durable receipts when an audit must outlive the retention window. A gap in observed revisions calls for a fresh projection.
