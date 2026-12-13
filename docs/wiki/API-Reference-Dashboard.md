# UBS API · Dashboard

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## DashboardActionDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardActionDefinition`

Action metadata interpreted by a dashboard consumer. A confirmation prompt does not replace authorization.

| Public signature | Contract |
| --- | --- |
| `static DashboardActionDefinition.Builder builder(String id, String label)` | Starts a builder for `DashboardActionDefinition`. Call build after configuring optional values.<br>`id` — stable identifier for this entry<br>`label` — caption shown by the host<br>Returns the builder for further configuration. |
| `String id()` | Returns the stable identifier for this entry. |
| `String label()` | Returns the caption shown by the host. |
| `String method()` | Returns the request method expected by the handler. |
| `String endpoint()` | Returns the destination of the submitted action. |
| `String confirm()` | Returns the confirm. |
| `boolean refreshPage()` | Reports whether the host should refresh the page after the action. |
| `Map<String,Object> options()` | Returns the renderer-specific options. |

## DashboardActionDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardActionDefinition.Builder`

Fluent configuration for `DashboardActionDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardActionDefinition.Builder method(String value)` | Sets request method expected by the handler and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardActionDefinition.Builder endpoint(String value)` | Sets the endpoint and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardActionDefinition.Builder confirm(String value)` | Sets confirm and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardActionDefinition.Builder refreshPage(boolean value)` | Configures refresh after a successful action and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardActionDefinition.Builder option(String key, Object value)` | Stores a named configuration value. Returns this builder.<br>`key` — lookup key within the current scope<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardActionDefinition build()` | Creates the configured `DashboardActionDefinition` value. |

## DashboardActionHandler

`interface net.austizz.ultimatebankingsystem.api.dashboard.DashboardActionHandler`

Handles an authenticated widget action. Schedule ledger changes through the logical server.

| Public signature | Contract |
| --- | --- |
| `DashboardResponse handle(DashboardRequestContext context, JsonObject body) throws Exception` | Processes an action for this widget. Validate the actor and payload before changing server state.<br>`context` — request and caller information for this invocation<br>`body` — content displayed below the title<br>Throws `Exception` — if the host callback cannot complete the request |

## DashboardRequestContext

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardRequestContext`

Host-supplied route and session data. The host must authenticate the caller before dispatch.

| Public signature | Contract |
| --- | --- |
| `DashboardRequestContext(MinecraftServer server, String sessionId, String remoteAddress, String modId, String panelId, String widgetId, String method, String routePath, Map<String,List<String>> queryParameters)` | Creates the dashboard request context for this dispatch.<br>`server` — current logical Minecraft server<br>`sessionId` — identifier of the current session<br>`remoteAddress` — caller address supplied by the host<br>`modId` — namespace of the contributing mod<br>`panelId` — panel key within the dashboard<br>`widgetId` — widget key within its panel<br>`method` — request method expected by the handler<br>`routePath` — path of the requested widget route<br>`queryParameters` — parameter names mapped to their supplied values |
| `MinecraftServer server()` | Returns the current logical Minecraft server. |
| `String sessionId()` | Returns the identifier of the current session. |
| `String remoteAddress()` | Returns the remote address. |
| `String modId()` | Returns the namespace of the contributing mod. |
| `String panelId()` | Returns the panel key within the dashboard. |
| `String widgetId()` | Returns the widget key within its panel. |
| `String method()` | Returns the request method expected by the handler. |
| `String routePath()` | Returns the route path. |
| `Map<String,List<String>> queryParameters()` | Returns the parameter names mapped to their supplied values. |
| `String firstQueryValue(String key)` | Reads the first supplied value for the named route query parameter.<br>`key` — lookup key within the current scope |

## DashboardResponse

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardResponse`

Status and body for the calling adapter. Creating this value sends no network traffic.

| Public signature | Contract |
| --- | --- |
| `static DashboardResponse ok(Object payload)` | Builds a successful response with status 200.<br>`payload` — response body returned to the host |
| `static DashboardResponse badRequest(String message)` | Reports invalid request input with status 400.<br>`message` — human-readable message for display |
| `static DashboardResponse notFound(String message)` | Reports a missing route or resource with status 404.<br>`message` — human-readable message for display |
| `static DashboardResponse methodNotAllowed(String message)` | Reports an unsupported request method with status 405.<br>`message` — human-readable message for display |
| `static DashboardResponse serverError(String message)` | Reports a handler failure with status 500. Avoid exposing internal exception text.<br>`message` — human-readable message for display |
| `int statusCode()` | Returns the response status for the consuming adapter. |
| `Object payload()` | Returns the body for the calling adapter. |

## DashboardComponentDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardComponentDefinition`

Node in a page tree. Keep IDs unique across the page, including nested children.

| Public signature | Contract |
| --- | --- |
| `static DashboardComponentDefinition.Builder builder(String id, String type)` | Starts a builder for `DashboardComponentDefinition`. Call build after configuring optional values.<br>`id` — stable identifier for this entry<br>`type` — classification used to interpret this value<br>Returns the builder for further configuration. |
| `String id()` | Returns the stable identifier for this entry. |
| `String type()` | Returns the classification used to interpret this value. |
| `String title()` | Returns the heading shown to the user. |
| `String subtitle()` | Returns the subtitle. |
| `String dataPath()` | Returns the selector into the supplied page data. |
| `String width()` | Returns the horizontal extent. |
| `int order()` | Returns the display priority for sorting. |
| `Map<String,Object> options()` | Returns the renderer-specific options. |
| `List<DashboardComponentDefinition> children()` | Returns the children. |
| `List<DashboardActionDefinition> actions()` | Returns the commands exposed by this component. |

## DashboardComponentDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardComponentDefinition.Builder`

Fluent configuration for `DashboardComponentDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardComponentDefinition.Builder title(String value)` | Sets heading shown to the user and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder subtitle(String value)` | Sets subtitle and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder dataPath(String value)` | Sets selector into the supplied page data and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder width(String value)` | Sets horizontal extent and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder order(int value)` | Sets display priority for sorting and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder option(String key, Object value)` | Stores a named configuration value. Returns this builder.<br>`key` — lookup key within the current scope<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder child(DashboardComponentDefinition value)` | Appends a child in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition.Builder action(DashboardActionDefinition value)` | Appends a action in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardComponentDefinition build()` | Creates the configured `DashboardComponentDefinition` value. |

## DashboardComponents

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardComponents`

Component identifiers and builder shortcuts for declarative pages.

- `String STACK = stack` — Renderer identifier for stack content.
- `String PANEL = panel` — Renderer identifier for panel content.
- `String TWO_COLUMN = two-column` — Renderer identifier for two column content.
- `String KPI_GROUP = kpi-group` — Renderer identifier for kpi group content.
- `String KPI_CARD = kpi-card` — Renderer identifier for kpi card content.
- `String ALERT_LIST = alert-list` — Renderer identifier for alert list content.
- `String TABLE = table` — Renderer identifier for table content.
- `String KEY_VALUE = key-value` — Renderer identifier for key value content.
- `String LINE_CHART = line-chart` — Renderer identifier for line chart content.
- `String BAR_CHART = bar-chart` — Renderer identifier for bar chart content.
- `String STATUS_CHART = status-chart` — Renderer identifier for status chart content.
- `String SHOP_TYPE_CHART = shop-type-chart` — Renderer identifier for shop type chart content.
- `String HEALTH_METERS = health-meters` — Renderer identifier for health meters content.
- `String ITEM_CARD_LIST = item-card-list` — Renderer identifier for item card list content.
- `String CARD_CAROUSEL = card-carousel` — Renderer identifier for card carousel content.
- `String ROADMAP = roadmap` — Renderer identifier for roadmap content.
- `String ACTION_FORM = action-form` — Renderer identifier for action form content.
- `String ACTION_BUTTONS = action-buttons` — Renderer identifier for action buttons content.
- `String COMMAND_RUNNER = command-runner` — Renderer identifier for command runner content.
- `String OUTPUT = output` — Renderer identifier for output content.
- `String IFRAME = iframe` — Renderer identifier for iframe content.

| Public signature | Contract |
| --- | --- |
| `static DashboardComponentDefinition.Builder stack(String id)` | Starts a vertical group of child components.<br>`id` — stable identifier for this entry<br>Returns the builder for further configuration. |
| `static DashboardComponentDefinition.Builder panel(String id, String title)` | Starts a titled dashboard panel component.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>Returns the builder for further configuration. |
| `static DashboardComponentDefinition.Builder twoColumn(String id)` | Starts a side-by-side component group for two columns.<br>`id` — stable identifier for this entry<br>Returns the builder for further configuration. |
| `static DashboardComponentDefinition.Builder kpiGroup(String id, String dataPath, List<?> cards)` | Starts a container for key figures.<br>`id` — stable identifier for this entry<br>`dataPath` — selector into the supplied page data<br>`cards` — key figures to include in the group<br>Returns the builder for further configuration. |
| `static DashboardComponentDefinition.Builder table(String id, String title, String dataPath, List<?> columns)` | Starts a tabular component bound to the supplied data.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>`dataPath` — selector into the supplied page data<br>`columns` — ordered definitions for the table<br>Returns the builder for further configuration. |
| `static DashboardComponentDefinition.Builder chartPanel(String id, String title, String type, String dataPath)` | Starts a panel for rendering the requested chart type and data.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>`type` — classification used to interpret this value<br>`dataPath` — selector into the supplied page data<br>Returns the builder for further configuration. |

## DashboardDataProvider

`interface net.austizz.ultimatebankingsystem.api.dashboard.DashboardDataProvider`

Reads data for a widget from a host-provided request context.

| Public signature | Contract |
| --- | --- |
| `Object provide(DashboardRequestContext context) throws Exception` | Computes the widget payload for this request. Filter data to the authorized viewer.<br>`context` — request and caller information for this invocation<br>Throws `Exception` — if the host callback cannot complete the request |

## DashboardDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardDefinition`

Root descriptor containing panels, pages and presentation defaults for one mod.

| Public signature | Contract |
| --- | --- |
| `static DashboardDefinition.Builder builder(String modId, String title)` | Starts a builder for `DashboardDefinition`. Call build after configuring optional values.<br>`modId` — namespace of the contributing mod<br>`title` — heading shown to the user<br>Returns the builder for further configuration. |
| `String modId()` | Returns the namespace of the contributing mod. |
| `String title()` | Returns the heading shown to the user. |
| `String subtitle()` | Returns the subtitle. |
| `String icon()` | Returns the optional texture location including the PNG extension. |
| `int order()` | Returns the display priority for sorting. |
| `Class<?> resourceAnchor()` | Returns the class used to resolve bundled resources. |
| `String resourceRoot()` | Returns the classpath root for bundled dashboard resources. |
| `List<DashboardPanelDefinition> panels()` | Returns the panels. |
| `List<DashboardPageDefinition> pages()` | Returns the pages. |
| `DashboardLayoutDefaults defaults()` | Returns the defaults. |

## DashboardDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardDefinition.Builder`

Fluent configuration for `DashboardDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardDefinition.Builder subtitle(String value)` | Sets subtitle and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder icon(String value)` | Sets optional texture location including the PNG extension and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder order(int value)` | Sets display priority for sorting and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder resourceRoot(Class<?> anchor, String root)` | Sets classpath root for bundled dashboard resources and returns this builder.<br>`anchor` — class whose classpath contains the resources<br>`root` — base path for bundled assets<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder panel(DashboardPanelDefinition value)` | Appends a panel in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder page(DashboardPageDefinition value)` | Appends a page in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition.Builder defaults(DashboardLayoutDefaults value)` | Sets defaults and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardDefinition build()` | Creates the configured `DashboardDefinition` value. |

## DashboardPanelDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardPanelDefinition`

Named dashboard section with its own widget namespace.

| Public signature | Contract |
| --- | --- |
| `static DashboardPanelDefinition.Builder builder(String id, String title)` | Starts a builder for `DashboardPanelDefinition`. Call build after configuring optional values.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>Returns the builder for further configuration. |
| `String id()` | Returns the stable identifier for this entry. |
| `String title()` | Returns the heading shown to the user. |
| `String subtitle()` | Returns the subtitle. |
| `int order()` | Returns the display priority for sorting. |
| `String nativeRoute()` | Returns the native route. |
| `List<DashboardWidgetDefinition> widgets()` | Returns the widgets. |

## DashboardPanelDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardPanelDefinition.Builder`

Fluent configuration for `DashboardPanelDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardPanelDefinition.Builder subtitle(String value)` | Sets subtitle and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPanelDefinition.Builder order(int value)` | Sets display priority for sorting and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPanelDefinition.Builder nativeRoute(String value)` | Sets native route and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPanelDefinition.Builder widget(DashboardWidgetDefinition value)` | Appends a widget in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPanelDefinition build()` | Creates the configured `DashboardPanelDefinition` value. |

## DashboardPageDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardPageDefinition`

Routable page containing an ordered tree of components.

| Public signature | Contract |
| --- | --- |
| `static DashboardPageDefinition.Builder builder(String id, String title)` | Starts a builder for `DashboardPageDefinition`. Call build after configuring optional values.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>Returns the builder for further configuration. |
| `String id()` | Returns the stable identifier for this entry. |
| `String title()` | Returns the heading shown to the user. |
| `String subtitle()` | Returns the subtitle. |
| `String routePattern()` | Returns the pattern matched against the requested page path. |
| `String dataUrl()` | Returns the data url. |
| `int order()` | Returns the display priority for sorting. |
| `List<DashboardComponentDefinition> components()` | Returns the components. |

## DashboardPageDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardPageDefinition.Builder`

Fluent configuration for `DashboardPageDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardPageDefinition.Builder subtitle(String value)` | Sets subtitle and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPageDefinition.Builder routePattern(String value)` | Sets pattern matched against the requested page path and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPageDefinition.Builder dataUrl(String value)` | Sets data url and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPageDefinition.Builder order(int value)` | Sets display priority for sorting and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPageDefinition.Builder component(DashboardComponentDefinition value)` | Appends a component in declaration order. Returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardPageDefinition build()` | Creates the configured `DashboardPageDefinition` value. |

## DashboardLayoutDefaults

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardLayoutDefaults`

Shared layout options applied by a compatible dashboard renderer.

| Public signature | Contract |
| --- | --- |
| `static DashboardLayoutDefaults.Builder builder()` | Starts a builder for `DashboardLayoutDefaults`. Call build after configuring optional values.<br>Returns the builder for further configuration. |
| `static DashboardLayoutDefaults ubs()` | Creates the built-in dashboard layout defaults. |
| `Map<String,Object> values()` | Returns the values. |

## DashboardLayoutDefaults.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardLayoutDefaults.Builder`

Fluent configuration for `DashboardLayoutDefaults`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardLayoutDefaults.Builder value(String key, Object value)` | Stores a named configuration value. Returns this builder.<br>`key` — lookup key within the current scope<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardLayoutDefaults build()` | Creates the configured `DashboardLayoutDefaults` value. |

## DashboardWidgetDefinition

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardWidgetDefinition`

Widget presentation and optional data, action and route callbacks.

| Public signature | Contract |
| --- | --- |
| `static DashboardWidgetDefinition.Builder builder(String id, String type)` | Starts a builder for `DashboardWidgetDefinition`. Call build after configuring optional values.<br>`id` — stable identifier for this entry<br>`type` — classification used to interpret this value<br>Returns the builder for further configuration. |
| `String id()` | Returns the stable identifier for this entry. |
| `String type()` | Returns the classification used to interpret this value. |
| `String title()` | Returns the heading shown to the user. |
| `String subtitle()` | Returns the subtitle. |
| `String width()` | Returns the horizontal extent. |
| `int order()` | Returns the display priority for sorting. |
| `String iframePath()` | Returns the embedded view path for a compatible host. |
| `Map<String,Object> options()` | Returns the renderer-specific options. |
| `DashboardDataProvider dataProvider()` | Returns the callback supplying widget data. |
| `DashboardActionHandler actionHandler()` | Returns the callback handling submitted actions. |
| `DashboardRouteHandler routeHandler()` | Returns the callback handling custom requests. |

## DashboardWidgetDefinition.Builder

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardWidgetDefinition.Builder`

Fluent configuration for `DashboardWidgetDefinition`. Call build to obtain the value.

| Public signature | Contract |
| --- | --- |
| `DashboardWidgetDefinition.Builder title(String value)` | Sets heading shown to the user and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder subtitle(String value)` | Sets subtitle and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder width(String value)` | Sets horizontal extent and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder order(int value)` | Sets display priority for sorting and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder iframePath(String value)` | Sets embedded view path for a compatible host and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder option(String key, Object value)` | Stores a named configuration value. Returns this builder.<br>`key` — lookup key within the current scope<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder dataProvider(DashboardDataProvider value)` | Sets callback supplying widget data and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder actionHandler(DashboardActionHandler value)` | Sets callback handling submitted actions and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition.Builder routeHandler(DashboardRouteHandler value)` | Sets callback handling custom requests and returns this builder.<br>`value` — new setting or payload supplied by the caller<br>Returns the builder for further configuration. |
| `DashboardWidgetDefinition build()` | Creates the configured `DashboardWidgetDefinition` value. |

## DashboardRouteHandler

`interface net.austizz.ultimatebankingsystem.api.dashboard.DashboardRouteHandler`

Handles a custom widget route at the host's request.

| Public signature | Contract |
| --- | --- |
| `DashboardResponse handle(DashboardRequestContext context, String routePath, JsonObject body) throws Exception` | Handles the widget's custom route and returns a status and response payload.<br>`context` — request and caller information for this invocation<br>`routePath` — path of the requested widget route<br>`body` — content displayed below the title<br>Throws `Exception` — if the host callback cannot complete the request |

## DashboardRegistrationResult

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardRegistrationResult`

Registration outcome. Read the message for replacement or validation details.

| Public signature | Contract |
| --- | --- |
| `static DashboardRegistrationResult ok(DashboardDefinition dashboard, boolean replaced)` | Builds a successful result without invoking the underlying operation.<br>`dashboard` — definition supplied for registration<br>`replaced` — whether the mod already had a registered definition |
| `static DashboardRegistrationResult fail(String message)` | Builds an unsuccessful result carrying a diagnostic for the caller.<br>`message` — human-readable message for display |
| `boolean success()` | Reports whether registration succeeded. |
| `String message()` | Returns the human-readable message for display. |
| `DashboardDefinition dashboard()` | Returns the definition supplied for registration. |

## DashboardRegistry

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardRegistry`

In-memory definitions indexed by normalized mod ID. Use the provider's shared instance for discovery by other mods.

| Public signature | Contract |
| --- | --- |
| `DashboardRegistry()` | Creates an empty DashboardRegistry instance. |
| `String getDashboardApiVersion()` | Reads the dashboard schema version independently of the UBS mod version. |
| `DashboardRegistrationResult registerDashboard(DashboardDefinition dashboard)` | Validates a definition and registers it under its normalized mod ID. A successful repeat replaces that mod's definition.<br>`dashboard` — definition supplied for registration |
| `Optional<DashboardDefinition> getDashboard(String modId)` | Looks up a registered definition using a normalized mod ID.<br>`modId` — namespace of the contributing mod<br>Returns the matching value, or empty when unavailable. |
| `List<DashboardDefinition> getRegisteredDashboards()` | Lists registered definitions ordered by display order then title. |
| `Optional<DashboardPanelDefinition> getPanel(String modId, String panelId)` | Finds a panel inside the registered mod's definition.<br>`modId` — namespace of the contributing mod<br>`panelId` — panel key within the dashboard<br>Returns the matching value, or empty when unavailable. |
| `Optional<DashboardWidgetDefinition> getWidget(String modId, String panelId, String widgetId)` | Looks up one widget within its mod and panel.<br>`modId` — namespace of the contributing mod<br>`panelId` — panel key within the dashboard<br>`widgetId` — widget key within its panel<br>Returns the matching value, or empty when unavailable. |
| `Optional<DashboardPageDefinition> getPage(String modId, String pageId)` | Looks up a page within the specified mod.<br>`modId` — namespace of the contributing mod<br>`pageId` — identifier scoped to the dashboard<br>Returns the matching value, or empty when unavailable. |
| `static boolean isValidId(String value)` | Tests dashboard identifier syntax and length.<br>`value` — new setting or payload supplied by the caller |
| `static String normalizeId(String value)` | Converts a dashboard key into its lookup form before comparison.<br>`value` — new setting or payload supplied by the caller |

## UltimateBankingDashboardApi

`interface net.austizz.ultimatebankingsystem.api.dashboard.UltimateBankingDashboardApi`

Shared registry of dashboard descriptions. A separate consumer must render them and dispatch callbacks.

| Public signature | Contract |
| --- | --- |
| `String getDashboardApiVersion()` | Reads the dashboard schema version independently of the UBS mod version. |
| `DashboardRegistrationResult registerDashboard(DashboardDefinition dashboard)` | Validates a definition and registers it under its normalized mod ID. A successful repeat replaces that mod's definition.<br>`dashboard` — definition supplied for registration |
| `Optional<DashboardDefinition> getDashboard(String modId)` | Looks up a registered definition using a normalized mod ID.<br>`modId` — namespace of the contributing mod<br>Returns the matching value, or empty when unavailable. |
| `List<DashboardDefinition> getRegisteredDashboards()` | Lists registered definitions ordered by display order then title. |

## DashboardWidgetType

`class net.austizz.ultimatebankingsystem.api.dashboard.DashboardWidgetType`

Built-in widget type identifiers for dashboard definitions.

- `String KPI_GRID = kpi-grid` — Renderer identifier for kpi grid content.
- `String ALERT_LIST = alert-list` — Renderer identifier for alert list content.
- `String TABLE = table` — Renderer identifier for table content.
- `String KEY_VALUE = key-value` — Renderer identifier for key value content.
- `String LINE_CHART = line-chart` — Renderer identifier for line chart content.
- `String BAR_CHART = bar-chart` — Renderer identifier for bar chart content.
- `String DONUT_CHART = donut-chart` — Renderer identifier for donut chart content.
- `String ACTION_FORM = action-form` — Renderer identifier for action form content.
- `String OUTPUT = output` — Renderer identifier for output content.
- `String IFRAME = iframe` — Renderer identifier for iframe content.

## UltimateBankingDashboardApiProvider

`class net.austizz.ultimatebankingsystem.api.dashboard.UltimateBankingDashboardApiProvider`

Entry point for dashboard metadata, separate from the finance provider.

| Public signature | Contract |
| --- | --- |
| `static UltimateBankingDashboardApi get()` | Opens the shared in-process dashboard definition API. No HTTP listener is started. |
| `static DashboardRegistry registry()` | Returns the shared registry with panel, page and widget lookup helpers. |
