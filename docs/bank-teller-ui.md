# Bank teller UI

The customer screen has a navy service menu beside a light transaction form. The menu uses the mod's item icons and collapses to icons with tooltips at narrow GUI scales. The form scrolls independently, keeping its main action and transaction result visible. Summary shows the selected account, account totals, pocket cash, the next scheduled event and the full last result.

Cash actions show the amount on the confirmation button. On wide screens a balance slip shows the selected balance and an estimate after the transaction. On compact screens the estimate appears below the action. The server sends the final result after submission.

| Service | Available actions | What the form shows |
| --- | --- | --- |
| Cash | Withdraw bills and coins, deposit exact cash, deposit all | Source or destination account. Withdraw and exact deposit have an amount field, presets, Pocket and Clear. Deposit All shows the carried total. |
| Cheques & notes (Instruments on compact screens) | Issue a cheque or bank note, redeem either to an account or to cash | Issue and Redeem have distinct forms. Issuance requires whole dollars. Only a cheque asks for a recipient. |
| Cards | Issue or replace a debit card, issue a credit card | Debit shows the linked account, card status and fees. Replacement requires confirmation. Credit offers have their own selector and starting limit. |
| Safe box | Rent a box, view a selected box, pay cash rent | **My boxes** lists the customer’s numbered rentals at this bank. **Rent a box** shows eligibility, the per-player limit, available sizes and prices. Walk-in customers can pay in cash without opening a deposit account. |
| Accounts | Open a deposit product at the teller's bank | Product, opening fee and applicable payment options. Certificates show the configured term in days and APR. Free products can be opened without a funding account. |

Cash/card payment is available for applicable fees. A player can still choose the account that receives a debit card while paying the fee in person. A cash deposit or withdrawal has no fee selector.

## Layout checks

- At 480 × 270 scaled resolution, try a successful deposit and a rejected withdrawal. Each result should appear below the controls. Open Summary to read a long result in full.
- At a narrower resolution, use the wheel, Page Up/Page Down or the Up/Down buttons to reach the bottom of a cheque form. The service menu, submit button and footer should remain visible.
- With two eligible accounts, select cash/card fee payment on the debit page, switch accounts and open or cancel a replacement.
- With no accounts, open a zero-fee product. For a certificate, compare the term and APR before submitting.
- Visit a teller without a ready vault. On a configured bank, check a sold-out size and the viewing action for an existing assignment.

[Teller screen](../src/main/java/net/austizz/ultimatebankingsystem/gui/screens/BankTellerScreen.java) · [Teller service](../src/main/java/net/austizz/ultimatebankingsystem/npc/BankTellerService.java) · [In-world fee payment](../src/main/java/net/austizz/ultimatebankingsystem/npc/BankTellerPaymentInteractionManager.java)
