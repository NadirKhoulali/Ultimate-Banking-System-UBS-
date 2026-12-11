# UBS command reference

Type `/ubs` in Minecraft chat. Select a topic to browse it, or type the path yourself. For example, `/ubs help account transfer` shows both ways to move money between accounts. Selecting an action in the guide puts it in chat for review. Press **Tab** to complete a command and **Enter** to submit it.

| To do this | Use |
| --- | --- |
| Open your first checking account | `/ubs account open` |
| See your primary balance | `/ubs balance` |
| Choose an account and read its history | `/ubs account list` |
| Pay a player 25 from your default account | `/ubs pay Alex 25` |
| Request 25 from an online player | `/ubs request Alex 25` |
| Read your credit card bill | `/ubs card statement` |
| Browse operator tools | `/ubs admin` |
| Change your HUD style | `/ubshud` |

## Reading the map

Each line below is an executable form. Replace angle-bracketed arguments with values. Pages start at 1. Account, transaction, credit line and request IDs are UUIDs. In an account detail view, select an ID to copy it. Use a month such as `2026-12` for statements. Help takes a sequence of literal topics followed by an optional page, for example `/ubs help account 2`.

Most account actions need a player. Bank ownership, shared-account roles, active NPC sessions and server configuration can further limit individual actions. Job administration requires Minecraft permission level 2. Other administration and the calendar report require level 3. Everyone can read the central bank rate with `/ubs rates`.

## Shortcuts and earlier spellings

Paths in the same row use the corresponding arguments from the command map. The original server dispatcher exposed 440 executable paths across 14 roots, including aliases and callback commands.

| Earlier spelling | Current entry point |
| --- | --- |
| `/account …`, `/bank …` | `/ubs account …`, `/ubs bank …` |
| `/ubscard …`, `/bankteller …`, `/cashier …` | `/ubs card …`, `/ubs teller …`, `/ubs cashier …` |
| `/delivery cancel <delivery_id>`, `/job cancel <delivery_id>` | `/ubs delivery cancel <delivery_id>` |
| `/heist …`, `/wiki`, `/ubsdiag …` | `/ubs heist …`, `/ubs wiki`, `/ubs diagnostics …` |
| `/account balance`, `/account send …`, `/account payrequest …` | `/ubs balance`, `/ubs pay …`, `/ubs request …` |
| `/bank admin …` | The original level-3 administration actions under `/ubs admin …` |
| `/ubs admin <action> …` for moderation, charter and oversight | Add the section before the action, e.g. `/ubs admin moderation freeze Alex`. The former direct spellings still work. |
| `/ubs admin deferrenwal …` | `/ubs admin charter deferrenewal …` |
| `/centralbank`, `/centralbank rate` | `/ubs rates` |
| `/centralbank …` policy and reports | `/ubs admin centralbank …` |
| `/ubs centralbank`, `/ubs centralbank interest …`, `/ubs centralbank market …` | `/ubs admin centralbank overview`, `interest …`, `market …` |
| `/ubs bank save`, `/ubs bank rename …` | `/ubs admin bank save`, `/ubs admin bank rename …` |
| `/ubs money …`, `/ubs give …`, `/ubs seed …`, `/ubs vending …` | Same action under `/ubs admin` |
| `/ubs admin machine …`, `/ubs admin migrate numismatics …` | `/ubs admin vending …`, `/ubs admin import numismatics …` |

## Everyday commands and help

```text
/ubs
/ubs balance
/ubs help
/ubs help <topic>
/ubs pay <player> <amount>
/ubs pay <player> <amount> <bankName>
/ubs rates
/ubs request <player> <amount>
/ubs request <player> <amount> <destinationAccountId>
/ubs time
/ubs time report
/ubs wiki
```

## Accounts and payments

```text
/ubs account
/ubs account balance
/ubs account business create <label> <bankName>
/ubs account business grant <accountId> <player> <role>
/ubs account business revoke <accountId> <player>
/ubs account business transferowner <accountId> <player>
/ubs account cd break <accountId>
/ubs account cd confirm
/ubs account cheque write <player> <amount>
/ubs account close <bankName>
/ubs account credit
/ubs account delete <accountId>
/ubs account dispute
/ubs account dispute <account> <transaction> <reason>
/ubs account dispute list
/ubs account dispute list <page>
/ubs account help
/ubs account help <topic>
/ubs account hud account <accountId>
/ubs account hud move <position>
/ubs account hud primary
/ubs account hud toggle
/ubs account info
/ubs account info <accountId>
/ubs account info bank <bankName>
/ubs account info list
/ubs account joint close <accountId>
/ubs account joint create <player> <bankName>
/ubs account joint deposit <accountId> <amount>
/ubs account joint info <accountId>
/ubs account joint transfer <fromAccountId> <toAccountId> <amount>
/ubs account joint withdraw <accountId> <amount>
/ubs account list
/ubs account list <page>
/ubs account loan confirm
/ubs account loan request <amount>
/ubs account loan status
/ubs account note write <amount>
/ubs account open
/ubs account payrequest <player> <amount>
/ubs account payrequest <player> <amount> <destinationAccountId>
/ubs account pickpocket status
/ubs account pickpocket toggle
/ubs account primary bank <bankName>
/ubs account primary set <accountId>
/ubs account safebox deposit
/ubs account safebox list
/ubs account safebox withdraw <slot>
/ubs account send <player> <amount>
/ubs account send <player> <amount> <bankName>
/ubs account shop pay <amount>
/ubs account shop pay <amount> <shop>
/ubs account statement
/ubs account statement <account>
/ubs account statement <account> <month>
/ubs account statement <account> <month> <page>
/ubs account statement postings <account> <month> <page>
/ubs account transaction <transactionId>
/ubs account transaction list <accountId>
/ubs account transaction list <accountId> <page>
/ubs account transfer <fromAccountId> <toAccountId> <amount>
/ubs account transfer bank <fromBank> <toBank> <amount>
```

## Credit cards

```text
/ubs card
/ubs card apply <bank> <product>
/ubs card issue
/ubs card issue <product>
/ubs card line <id> pay <amount>
/ubs card line <id> pay <amount> from <checking>
/ubs card line <id> replace
/ubs card line <id> statement
/ubs card lines
/ubs card pay <amount>
/ubs card pay <amount> from <checking>
/ubs card replace
/ubs card replace <product>
/ubs card statement
/ubs card statement <month>
/ubs card statement <month> <page>
```

## Bank ownership and services

```text
/ubs bank
/ubs bank accounts
/ubs bank appeal <message>
/ubs bank borrow <amount>
/ubs bank cds
/ubs bank cofounder add <player>
/ubs bank cofounder list
/ubs bank color <value>
/ubs bank create <name>
/ubs bank create <name> <ownershipModel>
/ubs bank dashboard
/ubs bank employees
/ubs bank fire <player>
/ubs bank heist
/ubs bank heist abandon
/ubs bank heist start
/ubs bank heist start <bankName>
/ubs bank help
/ubs bank help <topic>
/ubs bank hire <player> <role> <salary>
/ubs bank info <bankName>
/ubs bank lend accept <offerId>
/ubs bank lend market
/ubs bank lend offer <amount> <annualRate> <term>
/ubs bank limit set <type> <amount>
/ubs bank limit view
/ubs bank list
/ubs bank loan active
/ubs bank loan apply <bankName> <product> <amount>
/ubs bank loan create <name> <maxAmount> <interestRate> <duration>
/ubs bank loan list <bankName>
/ubs bank loans
/ubs bank motto <text>
/ubs bank quit <bankName>
/ubs bank reserve
/ubs bank role assign <player> <role>
/ubs bank role list
/ubs bank role revoke <player>
/ubs bank shares
/ubs bank shares set <player> <percent>
/ubs bank teller count
/ubs bank teller get
```

## Jobs

```text
/ubs job
/ubs job leave
/ubs job market
/ubs job status
```

## Courier deliveries

```text
/ubs delivery
/ubs delivery cancel <delivery_id>
```

## Bank teller

```text
/ubs teller
/ubs teller account <accountId>
/ubs teller cancel
/ubs teller choose <mode>
/ubs teller page <direction>
```

## Shop cashier

```text
/ubs cashier
/ubs cashier cancel
```

## Heist planner

```text
/ubs heist
/ubs heist abandon
/ubs heist plan
```

## Hologram diagnostics

```text
/ubs diagnostics
/ubs diagnostics holograms
/ubs diagnostics holograms at <base>
/ubs diagnostics holograms clear
/ubs diagnostics holograms here
/ubs diagnostics holograms report
```

## Client HUD

`/ubshud`, `/ubshud help`, and `/ubshud style` list the styles installed on your client. Choose `/ubshud style iris`, `merchant`, or `workbench`. The Create integration also enables `/ubshud style brassworks`.

## Administration

```text
/ubs admin
```

## Administration · bank

```text
/ubs admin bank level add <bankId> <levels>
/ubs admin bank level clear <bankId>
/ubs admin bank level delete <bankId>
/ubs admin bank level remove <bankId> <levels>
/ubs admin bank level set <bankId> <level>
/ubs admin bank premise
/ubs admin bank premise add <bank>
/ubs admin bank premise cancel
/ubs admin bank premise delete <premiseId>
/ubs admin bank premise exit <premiseId>
/ubs admin bank premise info <premiseId>
/ubs admin bank premise list
/ubs admin bank premise list <bank>
/ubs admin bank premise mode <premiseId> <mode>
/ubs admin bank rename <newName>
/ubs admin bank save
/ubs admin bank viewingroom
/ubs admin bank viewingroom anchor <roomId> <anchor>
/ubs admin bank viewingroom cancel
/ubs admin bank viewingroom claim <bank>
/ubs admin bank viewingroom delete <roomId>
/ubs admin bank viewingroom info <roomId>
/ubs admin bank viewingroom list
/ubs admin bank viewingroom list <bank>
/ubs admin bank viewingroom reactivate <roomId>
/ubs admin bank viewingroom rename <roomId> <name>
/ubs admin bank viewingroom suspend <roomId>
/ubs admin bank viewingroom validate <roomId>
```

## Administration · centralbank

```text
/ubs admin centralbank
/ubs admin centralbank audit
/ubs admin centralbank audit <bankName>
/ubs admin centralbank interest set <rate>
/ubs admin centralbank ledger
/ubs admin centralbank ledger suspense
/ubs admin centralbank market
/ubs admin centralbank market set <commodity> <price>
/ubs admin centralbank market show
/ubs admin centralbank opm history
/ubs admin centralbank opm inject <amount>
/ubs admin centralbank opm withdraw <amount>
/ubs admin centralbank overview
/ubs admin centralbank rate
/ubs admin centralbank rate set <rate>
/ubs admin centralbank report
/ubs admin centralbank report history
```

## Administration · charter

```text
/ubs admin charter
/ubs admin charter appeal <appealId> approve
/ubs admin charter appeal <appealId> approve <reason>
/ubs admin charter appeal <appealId> deny
/ubs admin charter appeal <appealId> deny <reason>
/ubs admin charter appeals
/ubs admin charter applications
/ubs admin charter applications approve <applicationId>
/ubs admin charter applications deny <applicationId>
/ubs admin charter applications deny <applicationId> <reason>
/ubs admin charter deferrenewal <bankName>
/ubs admin charter rateexempt <bankName>
/ubs admin charter revoke <bankName>
/ubs admin charter revoke <bankName> <reason>
/ubs admin charter setcap <bankName> <amount>
/ubs admin charter suspend <bankName>
/ubs admin charter suspend <bankName> <reason>
/ubs admin charter unlock <bankName>
/ubs admin charter unsuspend <bankName>
/ubs admin charter waivefee <player>
```

## Administration · give

```text
/ubs admin give <player> metal_pallet bars gold
/ubs admin give <player> metal_pallet bars gold <amount>
/ubs admin give <player> metal_pallet bars gold full
/ubs admin give <player> metal_pallet bars gold half
/ubs admin give <player> metal_pallet bars silver
/ubs admin give <player> metal_pallet bars silver <amount>
/ubs admin give <player> metal_pallet bars silver full
/ubs admin give <player> metal_pallet bars silver half
/ubs admin give <player> metal_pallet money_stacks fifty_dollar
/ubs admin give <player> metal_pallet money_stacks fifty_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks fifty_dollar full
/ubs admin give <player> metal_pallet money_stacks fifty_dollar half
/ubs admin give <player> metal_pallet money_stacks five_dollar
/ubs admin give <player> metal_pallet money_stacks five_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks five_dollar full
/ubs admin give <player> metal_pallet money_stacks five_dollar half
/ubs admin give <player> metal_pallet money_stacks hundred_dollar
/ubs admin give <player> metal_pallet money_stacks hundred_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks hundred_dollar full
/ubs admin give <player> metal_pallet money_stacks hundred_dollar half
/ubs admin give <player> metal_pallet money_stacks one_dollar
/ubs admin give <player> metal_pallet money_stacks one_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks one_dollar full
/ubs admin give <player> metal_pallet money_stacks one_dollar half
/ubs admin give <player> metal_pallet money_stacks ten_dollar
/ubs admin give <player> metal_pallet money_stacks ten_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks ten_dollar full
/ubs admin give <player> metal_pallet money_stacks ten_dollar half
/ubs admin give <player> metal_pallet money_stacks twenty_dollar
/ubs admin give <player> metal_pallet money_stacks twenty_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks twenty_dollar full
/ubs admin give <player> metal_pallet money_stacks twenty_dollar half
/ubs admin give <player> metal_pallet money_stacks two_dollar
/ubs admin give <player> metal_pallet money_stacks two_dollar <amount>
/ubs admin give <player> metal_pallet money_stacks two_dollar full
/ubs admin give <player> metal_pallet money_stacks two_dollar half
```

## Administration · heist

```text
/ubs admin heist abort <sessionId>
/ubs admin heist allowinsider
/ubs admin heist allowinsider <player>
/ubs admin heist clearcooldown bank <bankId>
/ubs admin heist clearcooldown player <player>
/ubs admin heist clearvictimprotection <playerId>
/ubs admin heist disallowinsider
/ubs admin heist disallowinsider <player>
/ubs admin heist inspect <sessionId>
/ubs admin heist list
/ubs admin heist recover <sessionId>
```

## Administration · import

```text
/ubs admin import cmi <path>
/ubs admin import csv <path>
/ubs admin import essentialsx <path>
/ubs admin import iconomy <path>
/ubs admin import numismatics
/ubs admin import numismatics file <server_path>
/ubs admin import numismatics open
/ubs admin import numismatics report
/ubs admin import numismatics status
/ubs admin import numismatics world
```

## Administration · job

```text
/ubs admin job npc edit
/ubs admin job reload
/ubs admin job spawn blacksmith
/ubs admin job spawn buyer
/ubs admin job spawn buyer <job>
/ubs admin job spawn chef
/ubs admin job spawn courier
/ubs admin job spawn farmer
/ubs admin job spawn fisherman
/ubs admin job spawn herbalist
/ubs admin job spawn hunter
/ubs admin job spawn job <job>
/ubs admin job spawn lumberjack
/ubs admin job spawn market
/ubs admin job spawn miner
/ubs admin job spawn salvager
/ubs admin job spawn tailor
/ubs admin job test buyer
```

## Administration · loan

```text
/ubs admin loan approve <player>
/ubs admin loan deny <player>
/ubs admin loan deny <player> <reason>
/ubs admin loan pending
```

## Administration · moderation

```text
/ubs admin moderation
/ubs admin moderation flags
/ubs admin moderation freeze <player>
/ubs admin moderation freeze <player> <reason>
/ubs admin moderation freeze account <accountId>
/ubs admin moderation freeze account <accountId> <reason>
/ubs admin moderation unfreeze <player>
/ubs admin moderation unfreeze account <accountId>
/ubs admin moderation view <player>
```

## Administration · money

```text
/ubs admin money deposit <accountId> <amount>
/ubs admin money withdraw <accountId> <amount>
```

## Administration · oversight

```text
/ubs admin oversight
/ubs admin oversight audit <bankName>
/ubs admin oversight bankrun <bankName>
/ubs admin oversight compliance
/ubs admin oversight compliance <bankName>
/ubs admin oversight report
/ubs admin oversight reserve <bankName>
```

## Administration · schedule

```text
/ubs admin schedule add <sourceAccountId> <targetAccountId> <amount> <frequency>
/ubs admin schedule list
/ubs admin schedule remove <paymentId>
```

## Administration · seed

```text
/ubs admin seed banking
/ubs admin seed leaderboard
/ubs admin seed leaderboard remove
```

## Administration · shop

```text
/ubs admin shop level add <shopId> <levels>
/ubs admin shop level remove <shopId> <levels>
/ubs admin shop level set <shopId> <level>
/ubs admin shop shelves done
/ubs admin shop shelves fill
/ubs admin shop view <player>
```

## Administration · vending

```text
/ubs admin vending give creative
/ubs admin vending give creative <target>
/ubs admin vending give regular
/ubs admin vending give regular <target>
```

## Interactive chat callbacks

UBS supplies these IDs through interactive chat prompts.

```text
/ubs_action <id>
/ubs_action <id> cancel
/ubs_payrequest accept <requestId>
/ubs_payrequest accept <requestId> <accountId>
/ubs_payrequest choose <requestId>
/ubs_payrequest decline <requestId>
```


## At the keyboard

For everyday payments start with [the first account guide](Player-Guide.md). For permission levels and administrative actions, see [operator commands](Admin-Commands.md).
