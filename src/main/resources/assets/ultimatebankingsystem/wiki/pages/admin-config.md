# Configure the economy and calendar

Open the generated common configuration for server policy. Check the transaction, withdrawal, loan, job and shop sections before changing an individual bank. A bank may also apply product or account limits.
 
**AccountTransactionLogLimit** sets the retained transaction count per account. The default is 10,000. Review the impact on older history before reducing it. Keep the world data and ledger history files together when copying a server.

Set **BankTimeZone** before the first calendar-enabled start. Confirm the world zone and next reset with `/ubs time`. Shop schedules use the server's schedule time and offer a client-local display. [Banking calendar](wiki:calendar) · [Upgrade procedure](wiki:admin-migration).
