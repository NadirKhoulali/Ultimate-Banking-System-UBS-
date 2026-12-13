# Upgrade an addon to UBS 2.2.0

[Developer handbook](API-Index.md) · [Integration setup](Developer-Integration-Tutorial.md) · [World migration](Migration-Guide.md)

This page covers Java integrations. Back up the world and follow the separate world migration guide before testing an existing server. The table compares the source tags in this repository against the 2.2.0 API. A source comparison cannot establish that an arbitrary third-party binary will run unchanged.

## Pick the version you are leaving

| Source tag | Changes to check |
| --- | --- |
| `v2.1.0` | The banking provider exposed `get()`. Keep it for balances, instruments and legacy alerts. Use the specialized modules for server state, bank and shop management, session lifecycle and replayable economy commands. Discover price scope and notification options before using newer methods. |
| `v2.1.1` and `v2.1.2` | Both tagged providers already expose `get`, `server`, `banks`, `shops`, `heists` and `economy`. The 2.2.0 provider adds `organizations`, its alias `organizationAccounts` and `jobs`. The base finance interface signatures match these tags. |
| Older or custom forks | Check the actual provider in your installed JAR. Recompile against the intended target and test the oldest version advertised in your dependency range. |

The `jobs()` declaration has an `AvailableSince` annotation for 2.1.2, but the repository's `v2.1.2` tag lacks this method. If your addon calls it directly, require UBS 2.2.0 unless you have tested a specific earlier build with that method.

## Version and feature checks

The mod version, dashboard version and PC service version are independent. In this build `get().getApiVersion()`, `economy().getApiVersion()`, `organizations().getApiVersion()` and `jobs().getApiVersion()` report `2.2.0`. Dashboard metadata reports `2.0.0` and `PcAppServices.API_VERSION` is `1`.

For a 2.2-only addon, the [working example](API-Example-Source.md) declares `[2.2.0,2.3.0)`. Widen your dependency range only after testing the extra versions. If UBS is optional, isolate all classes that import UBS until your loader has confirmed the dependency and version. A runtime check inside a class that already references unavailable types can be too late.

Use `server().isFeatureAvailable(...)` for capabilities such as `ORGANIZATION_ACCOUNTS`, `ORGANIZATION_AUDIT` and `ORGANIZATION_EVENTS`. Use `organizations().supports(...)` for individual organization operations. Handle unknown enum values when translating external data.

## Move one workflow at a time

- **Payments.** Keep account IDs separate from player IDs. A finance reference describes a posting. For durable retries use an economy command with its own idempotency key. Never replay a completed legacy transaction as a new command while migrating.
- **Shared funds.** Preserve existing institutional principal IDs. Organization accounts use a namespace, external ID and bank. Look up an account before provisioning. Verify grants and balance visibility with the real member actor. A player with access is not necessarily the owner.
- **Notifications.** Legacy UI alerts remain available. Move long-lived status updates to a named channel and a stable notification ID. Use `dismissNotification` or `clearNotificationChannel` when work ends.
- **PC apps.** Preserve namespaced app IDs to keep existing installations and shortcuts. Register content factories on the client bus. Keep saved data on the correct drive and release window resources in `closed()`. A dashboard definition cannot substitute for a PC app factory.
- **HUD.** Reserve only visible rectangles on every dispatch. Recompute bounds in scaled GUI coordinates after resizing.

## Acceptance checks

Compile against the target JAR, then start a dedicated server without client classes loaded on the server. Check a player with no primary account, a denied transfer, a valid transfer, an identical retry and a conflicting retry. Restart and reconcile the same order ID. Confirm one settled movement and one fulfillment. Verify a scoped viewer cannot see another organization's data. For client addons, test at two GUI scales, reopen a saved file, cancel a picker and close and reopen the window.

The [reference check](API-Examples.md#build-and-check-the-reference) detects undocumented declarations and stale generated pages. It does not certify third-party behavior or data migration.
