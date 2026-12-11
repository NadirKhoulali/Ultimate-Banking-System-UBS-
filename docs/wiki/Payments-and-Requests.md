# Pay a player or transfer between accounts

## Choose how to pay

Use `/ubs pay <player> <amount>` for a payment from your default account. For a particular source and destination, copy both account IDs and use `/ubs account transfer <senderAccountId> <receiverAccountId> <amount>`. Verify them before sending.

## Ask someone to pay

Use `/ubs request <player> <amount>` to ask an online player. The recipient reviews and accepts or declines. Check the request status before sending a second request.

If a transfer is refused, check the source balance, freeze status, applicable transfer limits and, for another bank, settlement capacity. Use [statements](Statements-and-Disputes.md) to find the original entry.
