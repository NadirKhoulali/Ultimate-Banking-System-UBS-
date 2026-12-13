# UBS developer handbook

Build an addon for **UBS 2.2.0**, Minecraft 1.21.1, NeoForge and Java 21. UBS runs inside Minecraft. Your addon calls Java services on the server or contributes controls on the client.

**First integration** · [Set up dependencies](Developer-Integration-Tutorial.md) → [Run the store addon](API-Examples.md) → [Read the source](API-Example-Source.md)

**Existing integration** · [Migrate from 2.1.x](API-Migration.md) · [Check units and failures](API-Contracts.md) · [Build JavaDoc](API-Examples.md#build-and-check-the-reference)

## Choose a service

Start with `net.austizz.ultimatebankingsystem.api.UltimateBankingApiProvider`. The method in the middle column returns the shared service. Each reference page lists exact overloads, parameter names, return types and related records. Use the page outline to jump to a type.

| I want to… | Call | Reference |
| --- | --- | --- |
| Read balances, send notifications, issue instruments or query prices | `get()` | [Finance methods](API-Reference-Finance.md) · [Results and notifications](API-Reference-Finance-Models.md) |
| Check readiness and discover installed features | `server()` | [Server and portfolios](API-Reference-General.md) |
| Inspect premises, staffing, rates or vault readiness | `banks()` | [Bank management](API-Reference-Bank.md) |
| Manage shop participants, hours or ownership checks | `shops()` | [Shop management](API-Reference-Shop.md) |
| Reconcile balances, retry a payment or settle escrow | `economy()` | [Economy and operations](API-Reference-Economy.md) |
| Give a guild or company its own account | `organizations()` or `organizationAccounts()` | [Organizations, permissions and events](API-Reference-Organization.md) |
| Read market quotes, verify a sale or record activity | `jobs()` | [Jobs](API-Reference-Job.md) |
| Inspect sessions or subscribe to lifecycle events | `heists()` | [Heist API](API-Reference-Heist.md) |

Use the [integration guide](Developer-API.md) for role tables, request recipes, escrow, career mechanics and placeholder tokens. Use the generated reference above when you need the exact Java declaration.

## Extend the interface

| Integration | Entry point | Where to start |
| --- | --- | --- |
| Add a PC app, file handler or desktop command | `PcAppRegistrationEvent`, `PcDesktopMenuEvent` | [PC tutorial](PC-App-API.md) · [PC reference](API-Reference-Pc.md) |
| Prevent the UBS HUD from covering another mod | `HudReservationsEvent` | [HUD walkthrough](API-Extensions.md) · [HUD reference](API-Reference-HUD.md) |
| Supply metadata to a dashboard host | `UltimateBankingDashboardApiProvider.get()` | [Dashboard walkthrough](API-Extensions.md) · [Dashboard reference](API-Reference-Dashboard.md) |
| Expand player placeholders or connect a scoreboard | `PapiPlaceholderBridge` | [Tokens](Developer-API.md#placeholders) · [Bridges](API-Reference-Placeholder.md) |

## What counts as public

The reference includes public Java types under `net.austizz.ultimatebankingsystem.api` and its subpackages, including nested types, constructors, default methods, builders, record accessors and enum helpers. Inherited Java and Minecraft members belong to their defining libraries. The compiler-generated record equality and display methods appear with each record.

Visibility is broader than the supported addon contract. Use provider interfaces for normal integrations. Public implementation classes, [internal state adapters](API-Reference-Internal.md) and compatibility installers are documented for maintainers. Avoid constructing those services or caching mutable world objects. The [server integrations guide](Server-Integrations.md) covers configuration outside Java.
