# Dashboard, HUD and event integrations

[Developer handbook](API-Index.md) · [Working source](API-Example-Source.md) · [PC tutorial](PC-App-API.md)

## Register a dashboard definition

The [dashboard API](API-Reference-Dashboard.md) has its own schema version, `2.0.0`. It stores metadata and callbacks in memory. A consumer must render the definition, authenticate callers and dispatch requests. Registration alone creates neither a PC window nor a listening web server. For an installable PC app, use `PcAppRegistrationEvent`.

1. Start a `DashboardDefinition` with your mod ID and a title. Use lowercase IDs of 2–64 characters matching `[a-z0-9_][a-z0-9_.-]{1,63}`.
2. Use a panel for a group of widgets, or a page for a tree of components. A widget can expose a data provider, action handler and custom route handler. Page components may contain child components and actions.
3. Keep panel IDs and page IDs unique within the definition. Widget IDs are scoped to a panel. Component IDs must be unique across a page including descendants. Action IDs must be unique within a component.
4. Call `UltimateBankingDashboardApiProvider.get().registerDashboard(definition)`. Inspect `success()` and `message()`. Successful registration under the same mod ID replaces its prior definition. Register the whole definition each time.
5. Look up the result through `UltimateBankingDashboardApiProvider.registry().getWidget(modId, panelId, widgetId)`. The example uses `ubs_example`, `store` and `cash`. A new `DashboardRegistry()` is isolated and useful for tests.

The [example addon](API-Example-Source.md) builds a key/value widget. For a page layout, start with `DashboardComponents.stack` or `twoColumn`. `table` and `chartPanel` create child IDs ending in `-table` or `-chart`. Reserve those IDs when placing other children on the same page.

The host passes a `DashboardRequestContext` to callbacks. Treat paths, query values and submitted data as untrusted. A session ID is not a player permission. Resolve the authenticated actor and schedule world changes on the server thread. Return `DashboardResponse.ok`, `badRequest`, `notFound`, `methodNotAllowed` or `serverError` to the caller. Keep exception details in server logs.

## Reserve a visible HUD area

Subscribe to [HudReservationsEvent](API-Reference-HUD.md) on the client NeoForge game bus. Use a distinct namespaced ID per visible rectangle. Each dispatch is valid for one frame. Reserve the scaled GUI rectangle using the same top-left origin and visibility conditions as your renderer.

For a 120 × 14 overlay at (8, 8), call `event.reserve(id, 8, 8, 120, 14)`. The event clips to the screen and drops empty rectangles. It does not draw the overlay. Draw separately and stop reserving when hidden. Never retain the event or sink. See `ClientTools.reserve` and `ClientTools.draw` in the [example](API-Example-Source.md).

## Add a desktop command or a file handler

Register `PcDesktopMenuEvent` listeners on the client game bus. `add(label, action)` contributes an entry to the current menu opening. Recalculate labels and enabled behavior from current state. `addApp` supplies an app entry. Register the actual content factory separately on `PcAppRegistrationEvent`. Reuse your stable app ID across upgrades.

`PcAppServices.drive()` accesses shared user files. `appData()` scopes your settings to the app. Persist entry IDs because paths can change. `pick` opens a virtual file dialog for the active owner. A confirmed Save As yields a folder, a name and possibly a replacement ID. Write the contents from the acceptance callback. Cancellation must leave the file alone. Use [the PC reference](API-Reference-Pc.md) for all input, clipboard, file, window and drag callbacks.

## Choose a live event

| Event class | Delivery and recovery |
| --- | --- |
| `api.organization.events.OrganizationApiEvent` | Server game bus. Use `snapshot()` for the transition. Query `organizations().events(query)` after downtime and deduplicate by event ID. |
| `api.heist.HeistLifecycleEvent` | Server game bus. Observe the stage, crew and session ID. Query current sessions when initializing a display. |
| `api.pc.PcAppRegistrationEvent` | Client game bus when the signed-in desktop is created. Provide a factory per app. |
| `api.pc.PcDesktopMenuEvent` | Client game bus on menu opening. Entries are scoped to that opening. |
| `api.HudReservationsEvent` | Client game bus before HUD placement. Report visible bounds every frame. |

All package names above start with `net.austizz.ultimatebankingsystem.`. The similarly named `UbsOrganizationApiEvent` and `UbsHeistLifecycleEvent` are plain data holders. Subscribe to the actual NeoForge event classes listed here.
