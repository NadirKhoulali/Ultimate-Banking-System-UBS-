# Use an ATM

## Sign in

Use an ATM, select the account and follow the PIN prompt. For first use, set and confirm a four-digit PIN. On later visits, enter the existing PIN. Check the account shown on the next screen. Use a debit card when the machine requests one.

## Deposit or withdraw cash

Select Deposit for physical tender you are putting into the account. Select Withdraw for cash you want to receive. Check the available balance, the ATM limit and any remaining daily allowance before confirming. Reopen History to verify the posted amount.

## Investigate a payment

Select a transaction in History to inspect it. Use the dispute action, enter a reason that identifies the problem and submit once. Return to the same entry for the status and the bank's response. See [statements and disputes](Statements-and-Disputes.md).

![ATM main menu](images/guide-07.png)

## Withdraw Rules

Temporary limits expire according to elapsed real time. Changing the Minecraft day or sleeping through the night does not end a temporary limit. When it expires, the permanent personal limit applies again, subject to the bank’s limits.

Validation path:

- account ownership
- account freeze state
- per-transaction ATM limit
- daily ATM limit
- balance availability
- whole-dollar amount requirement (ATM withdraw is bills only)
- bill dispense feasibility

Success result:

- balance decreases
- daily withdrawn amount updates
- bill items are dispensed
- transaction entry is recorded

## Deposit Rules

Validation path:

- account ownership
- account freeze state
- required legal-tender cash denominations in inventory (bills + coins)
- exact amount representation by available cash items

Success result:

- selected cash items are removed
- balance increases
- transaction entry is recorded

## Transfer Rules

- sender must belong to requesting player
- sender and receiver must be different accounts
- frozen accounts are blocked
- result logs transactions on both sides
- recipient receives balance-changed notification

## Pay Request UI

`Pay Requests` includes:

- inbox list
- `Accept`, `Decline`, and `Choose Account` controls
- `Create Pay Request` action

Create flow:

- choose online target player (search + scroll list)
- enter amount
- choose destination account (primary is default)
- submit request
