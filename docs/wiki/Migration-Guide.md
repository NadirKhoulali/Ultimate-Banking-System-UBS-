# Upgrade an existing server or import another economy

## Before the first 2.2.0 start

1. Stop the server. Copy the complete world and config directories and retain the original UBS JAR.
2. Install matching client and server JARs. Choose BankTimeZone in the common config before the first calendar-enabled start.
3. On a copy of the world, compare a known customer's balances, transactions, card, open loan and box contents. Check shop stock and its linked account. Restart the server and repeat.
4. The automatic copy of affected files is under the world's ubs-migrations/calendar-v1 directory. Keep data/ubs-bank-history with the bank file. Restore the original world, config and mod together when rolling back.

Direct upgrades and restarts were verified from all 17 published NeoForge builds from 1.1.0 through 2.1.2 on Minecraft 1.21.1. Releases through 1.2.4 could write empty item records in safe-box slots. The new reader frees those slots. Recovering a missing item ID and quantity requires an earlier backup or manual replacement.

## Import another economy

For Create: Numismatics, open `/ubs admin import numismatics`, choose a source, review the conversion policy and run preflight. Read the reconciliation result before releasing maintenance mode. The import menu also supports file-based sources. Use the importer that matches the actual source economy.

## Importing from other systems

UBS can import account data from common server economy/banking plugins.

## Supported Sources

- Generic CSV export
- EssentialsX userdata (`.yml/.yaml`)
- CMI userdata (`.yml/.yaml`)
- iConomy text/CSV exports
- Create: Numismatics SavedData and active-world physical currency

Create: Numismatics uses a guarded, resumable world migration rather than the lightweight balance import commands below. See [Create: Numismatics Migration](Numismatics-Migration.md).

## Commands

- `/ubs admin import csv <path>`
- `/ubs admin import essentialsx <path>`
- `/ubs admin import cmi <path>`
- `/ubs admin import iconomy <path>`

Alias: `/bank admin import ...`

## CSV Format

Header is optional. Columns:

`player_uuid_or_name,bank_name,account_type,balance,pin,is_primary,history`

Notes:

- `player_uuid_or_name`: UUID or player name.
- `account_type`: enum name or display label.
- `pin`: blank or 4 digits.
- `is_primary`: optional (`true/false/yes/no/1/0`).
- `history`: optional:
`timestamp|signedAmount|description;timestamp|signedAmount|description`
- Timestamp format: `YYYY-MM-DDTHH:mm:ss`.
- Signed amount: `+` incoming, `-` outgoing.

## EssentialsX / CMI

Use a userdata folder path or a single YAML file path.
Importer reads values like `money` / `balance` and maps them to UBS accounts.

## iConomy

Importer accepts lines in either format:

- `player,balance`
- `player:balance`

Player can be UUID or name.

## Import Feedback

Each import command provides:

- created account count
- updated account count
- imported history entry count
- failed row/file count
- first errors in chat

Detailed warnings are also logged in server logs.

## Limitations

- Histories are imported when source data provides a compatible field/value.
- Some plugins do not store transaction history in the main balance files.
- Unsupported fields are ignored instead of failing the whole import run.
