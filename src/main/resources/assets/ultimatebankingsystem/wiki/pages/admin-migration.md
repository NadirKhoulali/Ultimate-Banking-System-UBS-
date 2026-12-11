# Upgrade UBS or import an economy

## Upgrade an existing UBS world

Stop the server and back up the complete world and configuration. Keep the old JAR. On a copy, install the same 2.2.0 build on the server and clients. Check BankTimeZone before first start. Open a known account, card, active loan, shop and box, then restart and compare again.

Keep the bank data file and its sibling **ubs-bank-history** directory together. The automatic calendar backup covers affected files. For a full rollback restore the complete original backup with the old JAR.

## Import another economy

For Create: Numismatics, open `/ubs admin import numismatics`, choose a source, review the conversion policy and run preflight. Read the reconciliation result before releasing maintenance mode. The import menu also supports file-based sources. Use the importer that matches the actual source economy.
