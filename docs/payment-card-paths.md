# Debit cards and credit card bills

| Card you present | What happens when the purchase succeeds |
| --- | --- |
| Debit | The payment comes out of the linked deposit account. |
| Credit | The purchase uses the card's available credit. The balance appears on the credit line. |

## Get a card
A teller can issue a debit card for an eligible account product. To apply for a standalone credit product, use `/ubs card apply <bank> <product>` with a bank and product from the command suggestions. You can have a credit line at a bank where you have no checking account.

## Read and pay the bill
Hold the credit card to identify the line and run `/ubs card statement`. Available credit is what you can still spend. Outstanding is what you owe now. Statement due is the billed amount. Use `/ubs card statement YYYY-MM` for a closed month.

The billing month follows the world's banking zone. A closed statement records the opening balance, purchases, payments and closing balance. If you have several credit lines, run /ubs card lines to identify the right one. Use /ubs card line <id> statement to inspect it directly.

Use `/ubs card pay <amount> from <checking>` to select one of your eligible checking accounts, including at another bank. Read the updated statement after payment. For a disputed deposit-account entry, start with ATM history. [How to dispute an entry](wiki/Statements-and-Disputes.md).


[Product setup and artwork](wiki/Bank-Products.md) · [Renderer and model reference](Credit-Card-Model.md).
