# Set up premises and a working vault

## Make a vault ready

1. In **Premises**, name and claim a premise. Set an outside exit and choose its access policy.
2. In **Safe**, choose **Claim safe area** inside that premise. Install a complete vault door and a deposit row inside the area.
3. Open the missing row step for the required module positions. Fill a row with compatible box modules. A cover alone cannot make the vault ready.
4. Open the missing viewing-room step. Claim a room in the premise and set the customer, teller and tray positions and facing inside it. Recheck readiness.

## Assign or inspect a box

Filter the deposit box wall by status or search by box number or player. Select a door to populate the action center. Choose **Assign this box**, search the player by name and select an account at this bank. Check the box number before confirming.

## Set rental policy

Set prices by box size. Choose account holders or walk-ins separately from the per-player cap. Select one box, a custom cap, unlimited or rentals closed. Existing renters keep their boxes when the bank lowers the cap. Use Access logs, Alarms and Vault storage to investigate activity.

![Safe shows the first unmet setup requirement and the action to claim a safe area.](images/vault-setup.png)

## Deposit Rows

Each row block can hold up to four physical module positions. Modules can be small, medium, large, extra-large, or a cover where allowed. At least one row in a ready vault must be completely assignable; an empty cover cannot be used to bypass the only-row requirement.

The Safe app maps every loaded row and reports:

- position and dimension
- module types
- free, assigned, locked, covered, and unavailable positions
- owner and rental status for assigned boxes
- locate controls without exposing box contents

## Private Viewing Rooms

Private rooms are attached to a bank premise.

For each room, the owner claims bounds and captures three anchors:

- customer position and facing
- teller position and facing
- full-size deposit-box tray display position and facing

Rooms cannot overlap and all anchors must remain inside the room. Multiple rooms can be configured as bank level capacity allows.

When a customer requests access:

1. UBS reserves one ready room and one teller.
2. The customer and teller are moved to their room anchors.
3. The customer's exact box is temporarily removed from its row; the row slot remains reserved and visibly open.
4. A full-size tray is rendered at the display anchor with the box inventory arranged in layers above it.
5. Only that customer can interact with that tray/box. Other room/world interactions are denied.
6. The customer interacts with the teller and confirms completion.
7. UBS restores the box, row door, teller, and both players' original state/position.

Timeout, death, disconnect, dimension change, server stop, or recovery also runs cleanup. A teller serves one customer at a time.

## Leasing and Pricing

The Bank Teller `Safe Box` tab shows available sizes and the bank's price per size. Sold-out sizes are disabled. A bank can price small, medium, large, and extra-large boxes independently.

Bank owners open **Safe → Deposit boxes → Customer rental policy** on the banking PC to set two rules independently.

- **Who can rent** can require an account at this bank or admit walk-ins. A walk-in becomes a rental customer when they claim their first box. They pay any fee in exact cash and can pay recurring rent under **My boxes** when due.
- **Boxes per player** can allow one box, a custom limit, unlimited boxes, or close new rentals. The limit counts all of a player's boxes at this bank across payment methods and accounts.

Banks start with one box per player and require a local account. Changing either rule applies to future claims. Customers select a numbered box under **My boxes** to request private viewing, including when they already exceed a new cap. Each new box stores its own contents. Existing assignments keep their numbers and items.

## Safe Operations App

The Bank Owner PC Safe app includes:

- Box Wall: live physical row map and assignment status
- Private Viewing Rooms: claims, anchors, availability, rename/suspend/delete
- Access Logs: box, door, pallet, inventory, and safe interaction audit records
- Alarms: alarm state, default/custom sound, test/restart/stop controls
- Vault Storage: simplified safe-area map with rows, metal pallets, chests, counts, and value details
- Pricing Policy: size-specific rent configuration
- Locked Queue: overdue/locked review

Vault Storage values use actual cash value or shop-market statistics. Detail modals show item counts and distinguish pallets from other inventories; contents are never exposed through the public row ownership map.

## Premise Protection

Non-staff players inside a protected bank premise cannot break/place blocks, use destructive interactions, or damage the site with projectiles/explosions. Modded explosion events are handled where NeoForge exposes cancellable world/block damage hooks. Denied placement restores/synchronizes the player's held stack rather than consuming it.

## Commands

Legacy account commands remain for compatible worlds:

```text
/account safebox list
/account safebox deposit
/account safebox withdraw <slot>
```

Normal physical access should use the Bank Teller.
