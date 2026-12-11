# Connect server integrations

UBS exposes its economy to other server mods through the in-process Java API. An integration can read bank, shop, job or organization records. Money-changing operations must run on the server thread with the appropriate authority. A stable operation ID lets a retried request return its original result.

For shared treasuries, verify the principal and player grants. Reconcile balances, operations and escrow against a server snapshot before considering a transfer complete. Optional leaderboard and placeholder integrations can publish player balances, bank deposits or shop revenue. Physical-cash totals can include supported nested inventories.

See the Developer API and integration tutorial in the repository wiki for signatures, examples and supported providers. [Institutional accounts](Institutional-Accounts.md).
