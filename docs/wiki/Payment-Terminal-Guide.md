# Charge a purchase at a terminal

## Counter terminal

Check the displayed price and pay using an eligible card or the offered account method. Wait for the approval or denial before repeating the interaction. At a cashier-linked terminal, manage checkout and the settlement account through the shop's controls.

![Fixed terminal approved payment](images/guide-24.png)

## Handheld terminal

Shift-right-click the handheld terminal to set its label, amount and receiver. Save, check the amount and use it on the target player to attempt the charge. The handheld model handles payments. Use a fixed terminal for redstone feedback.

![Handheld payment terminal settings showing the merchant account, price and save button](images/guide-92.png)

[How cards are funded](Debit-and-Credit-Cards.md) · [Shop checkout](Retail-Shop-System.md).

## Payment Source Rules

When a player pays at terminal:

- A held debit card spends from its deposit account. A held credit card charges its credit line, including cards issued to players who have no deposit account at that bank.
- Otherwise terminal uses the player primary account.
- If no primary account exists and no valid card is held, payment is denied.

## Merchant Destination Rules

- Terminal must have a merchant account configured.
- Merchant and payer may be the same account (self-buy is allowed).
- Price is configured in whole dollars.

## Configuration UI

Open with Shift + right-click.

Configurable fields:

- Shop name
- Price (whole-dollar amount)
- Merchant account selector
- Success Pulse toggle
- Failure Pulse toggle
- Idle Pulse toggle
- Success signal strength (`1..15`)
- Failure signal strength (`1..15`)
- Idle signal strength (`1..15`)

Save writes config to the block entity.

### Handheld Config UI

Open with Shift + right-click while holding handheld terminal.

Configurable fields:

- Terminal name
- Price (whole-dollar amount)
- Merchant account selector

Save writes config directly to the handheld item.

Validation notes:

- Handheld price accepts whole dollars up to and including the configured max.
- Default max is `50000` and is controlled by `GlobalMaxSingleTransaction`.
- Values above the configured max are rejected on save with an explicit max-limit error.

## Redstone Behavior

- Terminal outputs comparator-style power from block `POWER_LEVEL` (`0..15`).
- Success/failure use configured strength while feedback state is active.
- Idle output stays continuously active at idle strength if Idle Pulse is enabled.

## Feedback / Lock Window

- After payment result, terminal enters a short busy window (currently 2 seconds).
- During this window, interaction is blocked for everyone.
- Result texture state is shown globally to all players (`success` or `denied`).
- The same success/denied feedback window is applied to handheld terminals in-hand.

## Commands Related to Terminal Payments

Alternative command flow:

- `/account shop pay <amount> [shop]`

Notes:

- Uses held valid credit card account when a card is in hand.
- Otherwise falls back to primary account.
- If `[shop]` parses as UUID, UBS treats it as merchant account ID.

## Troubleshooting

### "Terminal is busy"

Wait for the result window to clear, then interact again.

### "This terminal is not configured"

Set a merchant account in terminal config UI and save.

### "Set a primary account first"

Set a primary account, or hold a valid credit card linked to one of your accounts.

### "Payment failed: ..."

Common causes:

- insufficient funds
- expired/blocked/invalid credit card
- missing merchant account
- invalid terminal price
- configured max exceeded (handheld save validation)
