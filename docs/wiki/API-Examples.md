# Run the UBS example addon

[Developer handbook](API-Index.md) · [Complete Java and TOML files](API-Example-Source.md)

The example registers a store dashboard definition, prints server capabilities and adds a small counter to the PC. Its checkout class demonstrates payment construction. Installing the addon does **not** make a payment or create accounts.

## Try it in a development checkout

Use Java 21 and the UBS 2.2.0 source tree. Run these tasks at the repository root. On macOS or Linux use `./gradlew`.

```powershell
.\gradlew.bat testApiExamples apiExampleJar
```

`testApiExamples` builds the UBS JAR, compiles the examples against it and runs `example.ExampleChecks`. Expect `UBS API examples passed`. It checks valid and invalid dashboard definitions, deterministic payment requests, price validation, denomination arithmetic, snapshot limits, notification timing, clipboard copies and typed drag data. These checks use no player inventory and need no running world.

Install **both** the normal UBS JAR from `build/libs` and `build/api/ubs-example-1.0.0.jar` in a separate test profile. In multiplayer, use matching versions on the server and client. Keep the sources and JavaDoc classifiers out of the mods folder.

1. Start a test world. The server log should include `Available UBS features` once server data is available. The store diagnostic reports the counts of banks, shop types, careers and active sessions without logging player data. The addon also registers a definition under `ubs_example`. The dashboard registry stores it for a host to consume.
2. Sign in to the modern PC. Install **Counter** through Marketplace, open it and left-click in the window. The count increments. Multiple windows in this example share the same client-side count.
3. Right-click the desktop and choose **Show click count**. Close the PC. The counter draws at the top left of the HUD and reserves its rectangle. Use **Hide click count** to turn it off.
4. Remove the example addon from the test installation when finished. Its counter is in memory only.

## Use it in your own mod

Follow the [dependency setup](Developer-Integration-Tutorial.md). Copy the [source files](API-Example-Source.md) to the indicated paths. Use your own mod ID consistently in the TOML, annotations, resource locations and dashboard registration. In an existing mod, register the server listener from your existing entry point and merge the dependency block. The independent `ExampleChecks` runner can remain outside the distributable JAR.

| File | What to adapt |
| --- | --- |
| `ExampleAddon.java` | Server startup, feature discovery and dashboard/widget registration |
| `ClientTools.java` | Client-only listeners, window factory, menu command and HUD reservation |
| `Checkout.java` | A player payment and a member-authorized organization invoice |
| `ExampleChecks.java` | Offline regression checks with explicit failures |
| `neoforge.mods.toml` | Required dependency and supported versions |

## Settle one purchase

Build `Checkout.payment(order, buyer, source, merchant, price)` from a **server-owned** order. Resolve the buyer from the authenticated connection and the merchant from the store. A player UUID and an account UUID cannot be used interchangeably.

Persist the request before calling `Checkout.settle(saved)` on the logical server thread. Keep the returned operation ID and status on the order. The server can return a successful duplicate when recovering after an interruption. Only fulfill an order once, keyed by its order ID. Never use the duplicate flag as the sole delivery record. A crash may have happened after the payment but before delivery.

For a company invoice, `Checkout.payInvoice` uses an authenticated member actor. The organization account must allow the transfer and the member must have the necessary permission. The supplier argument is a destination account UUID. Use an existing invoice ID for retries. See [receipt handling](API-Contracts.md).

## Build and check the reference

```powershell
.\gradlew.bat writeApiReference
.\gradlew.bat checkApiDocs
```

The first task updates the generated Markdown and the example source page. Review the diff before publishing. The second runs the compiler inventory, stale-page checks, examples, JavaDoc validation and packaging. It also runs under `check`. Edit JavaDoc at the declaration or edit the actual example file, then regenerate. Direct changes to generated pages fail verification.

| Output | Use |
| --- | --- |
| `build/docs/api/index.html` | Browse JavaDoc locally, including inherited methods |
| `build/libs/ultimatebankingsystem-2.2.0-javadoc.jar` | Attach the reference in an IDE |
| `build/libs/ultimatebankingsystem-2.2.0-sources.jar` | Attach the annotated API sources |
| `build/api/ubs-example-1.0.0.jar` | Optional example addon for a test installation |

`publishToMavenLocal` attaches both documentation classifiers to the UBS publication. For a flat-directory dependency, attach the matching files manually in your IDE.
