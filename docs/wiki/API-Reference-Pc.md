# UBS API · Pc

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## PcAppContent

`interface net.austizz.ultimatebankingsystem.api.pc.PcAppContent`

Client-thread content for one open PC window. The desktop owns the frame. Layout and input use Minecraft GUI coordinates. Preview rendering receives its own rectangle and must leave the live layout and focus untouched.

| Public signature | Contract |
| --- | --- |
| `void layout(int x, int y, int width, int height)` | Records the live content rectangle in scaled GUI pixels. Recalculate hit targets after resizing.<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`width` — horizontal extent<br>`height` — vertical extent |
| `void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick)` | Draws this window's content using the latest layout and current pointer position.<br>`graphics` — Minecraft GUI rendering context<br>`mouseX` — horizontal pointer position in GUI pixels<br>`mouseY` — vertical pointer position in GUI pixels<br>`partialTick` — interpolation fraction for this frame |
| `default void renderPreview(GuiGraphics graphics, int x, int y, int width, int height)` | Draws the taskbar thumbnail in its own rectangle without changing live bounds or focus.<br>`graphics` — Minecraft GUI rendering context<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`width` — horizontal extent<br>`height` — vertical extent |
| `default String windowTitle()` | Optional document, folder, or session title for the frame and taskbar preview. |
| `default void focusChanged(boolean focused)` | Updates focus state. Release transient input capture on focus loss.<br>`focused` — whether this window now receives input |
| `default void closed()` | Releases resources for a closed window. Minimizing keeps the instance alive. |
| `default void setServices(PcAppServices services)` | Called after construction and whenever the app returns to a new desktop screen.<br>`services` — desktop services bound to the current app instance |
| `default void openFile(UUID id) throws IOException` | Called for file extensions registered through PcAppRegistrationEvent.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `default void setNotificationPublisher(Consumer<PcAppNotification> publisher)` | The publisher is scoped to this app and is called on the client thread.<br>`publisher` — notification sink scoped to this application |
| `default boolean mouseClicked(double x, double y, int button)` | Handles a button press in GUI coordinates. Return true to consume it.<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`button` — mouse button index |
| `default boolean mouseReleased(double x, double y, int button)` | Handles the end of a mouse press. Return true to consume it.<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`button` — mouse button index |
| `default boolean mouseDragged(double x, double y, int button, double dx, double dy)` | Handles pointer movement during a held button gesture. Return true to consume it.<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`button` — mouse button index<br>`dx` — horizontal change since the preceding input<br>`dy` — vertical change since the preceding input |
| `default PcDragDrop.Offer dragSource(double pressX, double pressY)` | Called at the drag threshold with the original primary-button press coordinates. Null keeps normal pointer input.<br>`pressX` — horizontal position of the original pointer press<br>`pressY` — vertical position of the original pointer press |
| `default PcDragDrop.Target dropTarget(PcDragDrop.Event event)` | Resolve an eligible drop zone at the pointer, or return null.<br>`event` — current drag and pointer state |
| `default void dragCompleted(PcDragDrop.Effect effect)` | Called once after a started drag, with NONE for a rejected or cancelled drop.<br>`effect` — negotiated drag outcome, including NONE on cancellation |
| `default boolean capturesContentEdge(double localX, double localY)` | An app control at the content edge takes priority over desktop resize and swipe gestures.<br>`localX` — horizontal coordinate relative to the window content<br>`localY` — vertical coordinate relative to the window content |
| `default boolean mouseScrolled(double x, double y, double dx, double dy)` | Handles horizontal and vertical scroll deltas at the pointer. Return true to consume them.<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`dx` — horizontal change since the preceding input<br>`dy` — vertical change since the preceding input |
| `default boolean keyPressed(int key, int scanCode, int modifiers)` | Handles a key press with GLFW modifiers. Return true to consume it.<br>`key` — GLFW key identifier<br>`scanCode` — platform keyboard scan code<br>`modifiers` — GLFW modifier mask |
| `default boolean keyReleased(int key, int scanCode, int modifiers)` | Handles key release and clears any matching held-key state.<br>`key` — GLFW key identifier<br>`scanCode` — platform keyboard scan code<br>`modifiers` — GLFW modifier mask |
| `default boolean charTyped(char character, int modifiers)` | Handles a typed character for focused text input. Return true to consume it.<br>`character` — typed character supplied by Minecraft<br>`modifiers` — GLFW modifier mask |

## PcAppServices

`interface net.austizz.ultimatebankingsystem.api.pc.PcAppServices`

Services scoped to the signed-in PC and the app's registered identity.

- `int API_VERSION = 1` — Version of the PC services contract, independent of the mod version.

| Public signature | Contract |
| --- | --- |
| `PcDrive drive()` | Opens the user's shared virtual drive for this signed-in PC. |
| `PcDrive appData()` | Opens the app-scoped storage view. Store private preferences here. |
| `PcClipboard clipboard()` | Accesses the clipboard for this PC session. |
| `default void pick(PcFileDialog.Request request, PcFileDialog.Accepted accepted)` | Opens a file picker for the active owner window. The acceptance callback runs only after confirmation.<br>`request` — validated input for this call<br>`accepted` — callback receiving a confirmed file selection |
| `void pick(PcFileDialog.Request request, PcFileDialog.Accepted accepted, Runnable cancelled)` | Opens a file picker for the active owner window. The acceptance callback runs only after confirmation.<br>`request` — validated input for this call<br>`accepted` — callback receiving a confirmed file selection<br>`cancelled` — callback invoked when the picker is dismissed |
| `default void openNewWindow()` | Opens another top-level window of this app and gives it its own content instance. |
| `void open(UUID file) throws IOException` | Asks the desktop to open the specified virtual file using a registered handler.<br>`file` — stable ID on the virtual drive<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |

## PcAppNotification

`record net.austizz.ultimatebankingsystem.api.pc.PcAppNotification`

A notification sent by an in-game PC app. Use the same nonempty key to update a running operation.

| Accessor | Meaning |
| --- | --- |
| `String key()` | stable replacement key for this app |
| `String title()` | heading shown with the notification |
| `String body()` | content displayed below the title |
| `int progress()` | percentage from 0 to 100, -1 to hide or -2 for indeterminate |
| `UUID image()` | optional notification illustration |
| `PcAppNotification.Delivery delivery()` | presentation policy for this notification |
| `List<PcAppNotification.Action> actions()` | user actions shown with the notification |
| `PcAppNotification.Reply reply()` | optional inline text response |

- `int NO_PROGRESS = -1` — Hides the notification progress indicator.
- `int INDETERMINATE = -2` — Shows activity without a known percentage.

| Public signature | Contract |
| --- | --- |
| `PcAppNotification(String key, String title, String body, int progress, UUID image, PcAppNotification.Delivery delivery, List<PcAppNotification.Action> actions, PcAppNotification.Reply reply)` | Creates the PC app notification from the supplied values. |
| `PcAppNotification(String title, String body)` | Creates a normal text notification with no progress indicator or actions. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcAppNotification.Delivery

`enum net.austizz.ultimatebankingsystem.api.pc.PcAppNotification.Delivery`

Controls how the desktop presents an app notification.

- `NORMAL` — Use the standard presentation.
- `REMINDER` — Reminder delivery.
- `ALARM` — Alarm delivery.
- `CALL` — Call delivery.

| Public signature | Contract |
| --- | --- |
| `static PcAppNotification.Delivery[] values()` | Returns the constants in declaration order. |
| `static PcAppNotification.Delivery valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## PcAppNotification.Action

`record net.austizz.ultimatebankingsystem.api.pc.PcAppNotification.Action`

A button and its client-thread callback.

| Accessor | Meaning |
| --- | --- |
| `String title()` | heading shown with the notification |
| `Runnable run()` | callback invoked when selected |

| Public signature | Contract |
| --- | --- |
| `Action(String title, Runnable run)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcAppNotification.Reply

`record net.austizz.ultimatebankingsystem.api.pc.PcAppNotification.Reply`

Text entry prompt and the callback that receives a submitted answer.

| Accessor | Meaning |
| --- | --- |
| `String hint()` | placeholder for the reply field |
| `Consumer<String> submit()` | callback receiving the entered reply |

| Public signature | Contract |
| --- | --- |
| `Reply(String hint, Consumer<String> submit)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDragDrop

`class net.austizz.ultimatebankingsystem.api.pc.PcDragDrop`

Data and callbacks for a client-thread drag within one signed-in PC desktop.

- `PcDragDrop.Format<PcDragDrop.Files> FILES` — Drag representation for shared virtual drive entries.
- `PcDragDrop.Format<String> TEXT` — Drag representation for plain text.

## PcDragDrop.Effect

`enum net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Effect`

Negotiated outcome of a drag gesture. NONE indicates no accepted drop.

- `NONE` — No drop was accepted.
- `COPY` — Create a copy at the destination.
- `MOVE` — Relocate the selected data after acceptance.
- `LINK` — Create a reference to the source.

| Public signature | Contract |
| --- | --- |
| `static PcDragDrop.Effect[] values()` | Returns the constants in declaration order. |
| `static PcDragDrop.Effect valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## PcDragDrop.Format&lt;T&gt;

`record net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Format`

Namespaced drag format with a runtime type token.

| Accessor | Meaning |
| --- | --- |
| `String id()` | stable identifier for this entry |
| `Class<T> type()` | classification used to interpret this value |

| Public signature | Contract |
| --- | --- |
| `Format(String id, Class<T> type)` | Creates the format from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDragDrop.Files

`record net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Files`

UUIDs on the signed-in PC's shared drive.

| Accessor | Meaning |
| --- | --- |
| `List<UUID> ids()` | stable IDs of the selected entries |

| Public signature | Contract |
| --- | --- |
| `Files(List<UUID> ids)` | Creates the files from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDragDrop.Data

`class net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Data`

A snapshot of the offered formats. Custom values must themselves be immutable.

| Public signature | Contract |
| --- | --- |
| `static <T> PcDragDrop.Data of(PcDragDrop.Format<T> format, T value)` | Creates a drag payload containing one typed format.<br>`<T>` — payload type of the drag format<br>`format` — namespaced data representation and runtime type<br>`value` — new setting or payload supplied by the caller |
| `<T> PcDragDrop.Data with(PcDragDrop.Format<T> format, T value)` | Adds or replaces a typed representation and returns the resulting drag data.<br>`<T>` — payload type of the drag format<br>`format` — namespaced data representation and runtime type<br>`value` — new setting or payload supplied by the caller |
| `Set<PcDragDrop.Format<?>> formats()` | Lists formats advertised by this drag offer. |
| `<T> Optional<T> get(PcDragDrop.Format<T> format)` | Retrieves the value matching the format and its runtime type, if present.<br>`<T>` — payload type of the drag format<br>`format` — namespaced data representation and runtime type<br>Returns the matching value, or empty when unavailable. |

## PcDragDrop.Offer

`record net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Offer`

Data, allowed operations and the source's preferred operation.

| Accessor | Meaning |
| --- | --- |
| `PcDragDrop.Data data()` | typed data offered by the drag source |
| `Set<PcDragDrop.Effect> allowed()` | effects permitted by the source |
| `PcDragDrop.Effect preferred()` | effect requested by the source |
| `String label()` | caption shown by the host |

| Public signature | Contract |
| --- | --- |
| `Offer(PcDragDrop.Data data, Set<PcDragDrop.Effect> allowed, PcDragDrop.Effect preferred, String label)` | Creates the offer from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDragDrop.Event

`record net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Event`

Position in Minecraft GUI coordinates and the requested modifier effect, or NONE for the default.

| Accessor | Meaning |
| --- | --- |
| `PcDragDrop.Data data()` | typed data offered by the drag source |
| `Set<PcDragDrop.Effect> allowed()` | effects permitted by the source |
| `double x()` | horizontal coordinate |
| `double y()` | vertical coordinate |
| `PcDragDrop.Effect requested()` | effect selected for this gesture |
| `boolean sameWindow()` | whether the drag started in this window |

| Public signature | Contract |
| --- | --- |
| `Event(PcDragDrop.Data data, Set<PcDragDrop.Effect> allowed, double x, double y, PcDragDrop.Effect requested, boolean sameWindow)` | Creates the event from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDragDrop.Target

`interface net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Target`

Return the same target instance for as long as the pointer is over the same drop zone.

| Public signature | Contract |
| --- | --- |
| `default void dragEnter(PcDragDrop.Event event)` | Signals that a drag has entered this target. Initialize hover feedback here.<br>`event` — current drag and pointer state |
| `Set<PcDragDrop.Effect> dragOver(PcDragDrop.Event event)` | Repeated query. Return the effects currently supported at this position.<br>`event` — current drag and pointer state |
| `boolean drop(PcDragDrop.Event event, PcDragDrop.Effect effect)` | Commit the negotiated effect and return true on success.<br>`event` — current drag and pointer state<br>`effect` — negotiated drag outcome, including NONE on cancellation |
| `default void dragLeave()` | Clears hover state on exit, cancellation, or after a drop. |

## PcDrive

`interface net.austizz.ultimatebankingsystem.api.pc.PcDrive`

A PC drive view. Item IDs survive moves and renames. Use on the client thread.

| Public signature | Contract |
| --- | --- |
| `UUID root()` | Returns the root folder ID of the current drive view. |
| `PcDrive.Item get(UUID id) throws IOException` | Reads metadata for a virtual drive entry by stable ID.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `List<PcDrive.Item> list(UUID folder) throws IOException` | Lists the direct children of the specified virtual folder.<br>`folder` — target virtual folder ID<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `PcDrive.Item resolve(UUID folder, String virtualPath) throws IOException` | Resolves a virtual path from a folder within the drive view.<br>`folder` — target virtual folder ID<br>`virtualPath` — path relative to the selected virtual folder<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `String path(UUID id) throws IOException` | Computes the current virtual path for an entry. Use its ID for durable references.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `byte[] read(UUID id) throws IOException` | Reads the stored bytes of a virtual file.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `String readText(UUID id) throws IOException` | Decodes a text file from the virtual drive.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `UUID createFolder(UUID parent, String name) throws IOException` | Creates a named child folder and returns its stable ID.<br>`parent` — parent folder ID<br>`name` — human-readable name of this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `UUID create(UUID parent, String name, byte[] bytes) throws IOException` | Creates a binary file in the specified virtual folder and returns its ID.<br>`parent` — parent folder ID<br>`name` — human-readable name of this entry<br>`bytes` — encoded file or image contents<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `UUID createText(UUID parent, String name, String text) throws IOException` | Creates a text file and returns its stable ID.<br>`parent` — parent folder ID<br>`name` — human-readable name of this entry<br>`text` — supplied plain text content<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `void write(UUID id, byte[] bytes) throws IOException` | Replaces an existing file's contents with the supplied bytes.<br>`id` — stable identifier for this entry<br>`bytes` — encoded file or image contents<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `void writeText(UUID id, String text) throws IOException` | Replaces an existing virtual file's text.<br>`id` — stable identifier for this entry<br>`text` — supplied plain text content<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `void rename(UUID id, String name) throws IOException` | Changes the entry name while keeping its ID.<br>`id` — stable identifier for this entry<br>`name` — human-readable name of this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `void move(UUID id, UUID folder) throws IOException` | Relocates an entry into the target folder without changing its ID.<br>`id` — stable identifier for this entry<br>`folder` — target virtual folder ID<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `default void transferFiles(List<UUID> ids, UUID folder, boolean move) throws IOException` | Copy or move a batch on this drive. The entire batch succeeds or the drive stays unchanged.<br>`ids` — stable IDs of the selected entries<br>`folder` — target virtual folder ID<br>`move` — true to move the entries or false to copy them<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |
| `void recycle(UUID id) throws IOException` | Sends a drive entry to the virtual recycle bin.<br>`id` — stable identifier for this entry<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |

## PcDrive.Item

`record net.austizz.ultimatebankingsystem.api.pc.PcDrive.Item`

Metadata for a virtual drive entry. The ID survives a move or rename.

| Accessor | Meaning |
| --- | --- |
| `UUID id()` | stable identifier for this entry |
| `UUID parent()` | parent folder ID |
| `String name()` | human-readable name of this entry |
| `boolean folder()` | whether the entry is a directory |
| `boolean binary()` | whether the entry contains binary content |
| `int bytes()` | file length in bytes |

| Public signature | Contract |
| --- | --- |
| `Item(UUID id, UUID parent, String name, boolean folder, boolean binary, int bytes)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcClipboard

`interface net.austizz.ultimatebankingsystem.api.pc.PcClipboard`

One current clipboard item shared by apps on the signed-in PC.

| Public signature | Contract |
| --- | --- |
| `PcClipboard.Item get()` | Reads the clipboard contents for the current desktop session. |
| `void set(PcClipboard.Item item)` | Replaces the session clipboard contents.<br>`item` — item stack used as the sample key |
| `default void clear()` | Empties the current PC session clipboard. |

## PcClipboard.Item

`interface net.austizz.ultimatebankingsystem.api.pc.PcClipboard.Item`

One clipboard representation, either text, encoded image data or virtual file IDs.

## PcClipboard.Text

`record net.austizz.ultimatebankingsystem.api.pc.PcClipboard.Text`

Plain text shared between apps on the signed-in desktop.

| Accessor | Meaning |
| --- | --- |
| `String text()` | supplied plain text content |

| Public signature | Contract |
| --- | --- |
| `Text(String text)` | Creates the text from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcClipboard.Image

`record net.austizz.ultimatebankingsystem.api.pc.PcClipboard.Image`

Named image with defensive byte-array copies.

| Accessor | Meaning |
| --- | --- |
| `String name()` | human-readable name of this entry |
| `byte[] bytes()` | encoded image data copied on input and output. Returns a defensive copy of the image bytes. |

| Public signature | Contract |
| --- | --- |
| `Image(String name, byte[] bytes)` | Creates the image from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcClipboard.Files

`record net.austizz.ultimatebankingsystem.api.pc.PcClipboard.Files`

Stable drive IDs for a copy or cut within this PC session.

| Accessor | Meaning |
| --- | --- |
| `List<UUID> ids()` | stable IDs of the selected entries |
| `boolean cut()` | whether a successful paste should move the selected entries |

| Public signature | Contract |
| --- | --- |
| `Files(List<UUID> ids, boolean cut)` | Creates the files from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcFileDialog

`class net.austizz.ultimatebankingsystem.api.pc.PcFileDialog`

Requests and results for the shared in-game file dialogs.

## PcFileDialog.Mode

`enum net.austizz.ultimatebankingsystem.api.pc.PcFileDialog.Mode`

Controls whether the picker opens an existing entry, selects a folder or requests a save destination.

- `OPEN` — Select existing virtual files for reading.
- `SAVE` — Return a destination for an application-owned write.
- `FOLDER` — Select a virtual directory.

| Public signature | Contract |
| --- | --- |
| `static PcFileDialog.Mode[] values()` | Returns the constants in declaration order. |
| `static PcFileDialog.Mode valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## PcFileDialog.Filter

`record net.austizz.ultimatebankingsystem.api.pc.PcFileDialog.Filter`

Display label and accepted extensions. An empty extension list accepts all files.

| Accessor | Meaning |
| --- | --- |
| `String label()` | caption shown by the host |
| `List<String> extensions()` | literal file extensions used for filtering |

| Public signature | Contract |
| --- | --- |
| `Filter(String label, List<String> extensions)` | Creates the filter from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcFileDialog.Request

`record net.austizz.ultimatebankingsystem.api.pc.PcFileDialog.Request`

Desktop picker settings for opening, saving or choosing a folder.

| Accessor | Meaning |
| --- | --- |
| `PcFileDialog.Mode mode()` | selected operating mode |
| `UUID initialFolder()` | initial virtual folder ID |
| `String suggestedName()` | initial file name proposed in the dialog |
| `List<PcFileDialog.Filter> filters()` | available file type restrictions |
| `boolean multiple()` | whether more than one item can be selected |

| Public signature | Contract |
| --- | --- |
| `Request(PcFileDialog.Mode mode, UUID initialFolder, String suggestedName, List<PcFileDialog.Filter> filters, boolean multiple)` | Creates the request from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcFileDialog.Selection

`record net.austizz.ultimatebankingsystem.api.pc.PcFileDialog.Selection`

Open and Folder return item IDs. Save returns a destination and performs no write.

| Accessor | Meaning |
| --- | --- |
| `List<UUID> items()` | entries confirmed by the user |
| `UUID folder()` | target virtual folder ID |
| `String name()` | human-readable name of this entry |
| `UUID replace()` | ID of the existing entry confirmed for replacement, if any |

| Public signature | Contract |
| --- | --- |
| `Selection(List<UUID> items, UUID folder, String name, UUID replace)` | Creates the selection from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcFileDialog.Accepted

`interface net.austizz.ultimatebankingsystem.api.pc.PcFileDialog.Accepted`

Handles the confirmed selection, including application-owned writes for Save As.

| Public signature | Contract |
| --- | --- |
| `void accept(PcFileDialog.Selection result) throws IOException` | Throw IOException to keep the dialog open and show the error.<br>`result` — confirmed file picker selection<br>Throws `java.io.IOException` — if the virtual file operation fails or is unsupported |

## PcAppRegistrationEvent

`class net.austizz.ultimatebankingsystem.api.pc.PcAppRegistrationEvent`

Posted on the client game event bus when a signed-in PC desktop is created.

| Public signature | Contract |
| --- | --- |
| `PcAppRegistrationEvent(GlobalPos computer)` | Creates the PC app registration event for this dispatch.<br>`computer` — dimension and block position of the PC |
| `GlobalPos computer()` | Identifies this PC by dimension and block position. |
| `void register(ResourceLocation id, Component title, PcWindowOptions options, Supplier<? extends PcAppContent> factory)` | The factory creates a separate content instance each time a new window opens.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>`options` — window sizing and behavior settings<br>`factory` — supplier of a fresh content instance per window |
| `void register(ResourceLocation id, Component title, ResourceLocation icon, PcWindowOptions options, Supplier<? extends PcAppContent> factory)` | The optional icon is a full PNG texture resource, including its textures/ prefix and .png suffix.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>`icon` — optional texture location including the PNG extension<br>`options` — window sizing and behavior settings<br>`factory` — supplier of a fresh content instance per window |
| `void registerFileHandler(ResourceLocation app, String... extensions)` | Register literal extensions such as "txt" or ".png" for this app.<br>`app` — registered application ID that accepts these files<br>`extensions` — literal file extensions used for filtering |
| `Map<ResourceLocation,Set<String>> fileHandlers()` | Lists extension associations grouped by app identifier. |
| `List<PcAppRegistrationEvent.App> apps()` | Lists apps contributed to this event in registration order. |

## PcAppRegistrationEvent.App

`record net.austizz.ultimatebankingsystem.api.pc.PcAppRegistrationEvent.App`

App metadata and factory for new windows.

| Accessor | Meaning |
| --- | --- |
| `ResourceLocation id()` | stable identifier for this entry |
| `Component title()` | heading shown to the user |
| `ResourceLocation icon()` | optional texture location including the PNG extension |
| `PcWindowOptions options()` | window sizing and behavior settings |
| `Supplier<? extends PcAppContent> factory()` | supplier of a fresh content instance per window |

| Public signature | Contract |
| --- | --- |
| `App(ResourceLocation id, Component title, ResourceLocation icon, PcWindowOptions options, Supplier<? extends PcAppContent> factory)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcWindowOptions

`record net.austizz.ultimatebankingsystem.api.pc.PcWindowOptions`

Outer window dimensions in Minecraft GUI pixels. An initial dimension of zero uses the desktop default. Tracking limits apply to normal windows. The desktop takes precedence when its work area is smaller than the requested minimum.

| Accessor | Meaning |
| --- | --- |
| `int initialWidth()` | initial outer width in GUI pixels, zero for desktop default |
| `int initialHeight()` | initial outer height in GUI pixels, zero for desktop default |
| `int minWidth()` | minimum outer width in GUI pixels, at least 120 |
| `int minHeight()` | minimum outer height in GUI pixels, at least 60 |
| `int maxWidth()` | maximum outer width in GUI pixels, at least the minimum width |
| `int maxHeight()` | maximum outer height in GUI pixels, at least the minimum height |
| `boolean resizable()` | whether the frame allows manual resizing |
| `boolean maximizable()` | whether the frame offers maximize |

- `PcWindowOptions DEFAULT` — Default desktop size and window controls.

| Public signature | Contract |
| --- | --- |
| `PcWindowOptions(int initialWidth, int initialHeight, int minWidth, int minHeight, int maxWidth, int maxHeight, boolean resizable, boolean maximizable)` | Creates the PC window options from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDesktopMenuEvent

`class net.austizz.ultimatebankingsystem.api.pc.PcDesktopMenuEvent`

Posted on the client NeoForge game event bus when a player opens the PC desktop context menu. Subscribe on Dist.CLIENT and register commands with `#add(Component, Runnable)`. Entries are scoped to this opening and actions run on the Minecraft client thread.

| Public signature | Contract |
| --- | --- |
| `PcDesktopMenuEvent(GlobalPos computer)` | Creates the PC desktop menu event for this dispatch.<br>`computer` — dimension and block position of the PC |
| `GlobalPos computer()` | Identifies this PC by dimension and block position. |
| `void add(Component label, Runnable action)` | Adds an action to this opening of the desktop context menu.<br>`label` — caption shown by the host<br>`action` — callback invoked when the command is selected |
| `List<PcDesktopMenuEvent.Entry> entries()` | Lists registered menu commands in insertion order. |
| `void addApp(ResourceLocation id, Component title, PcWindowOptions options)` | Adds a window launcher to this desktop menu. Use an ID in your mod's namespace. An already open window with the same ID is raised. Its options apply until closed.<br>`id` — stable identifier for this entry<br>`title` — heading shown to the user<br>`options` — window sizing and behavior settings |
| `List<PcDesktopMenuEvent.AppEntry> apps()` | Lists apps contributed to this event in registration order. |

## PcDesktopMenuEvent.Entry

`record net.austizz.ultimatebankingsystem.api.pc.PcDesktopMenuEvent.Entry`

Menu caption and callback valid for this opening of the desktop menu.

| Accessor | Meaning |
| --- | --- |
| `Component label()` | caption shown by the host |
| `Runnable action()` | callback invoked when the command is selected |

| Public signature | Contract |
| --- | --- |
| `Entry(Component label, Runnable action)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## PcDesktopMenuEvent.AppEntry

`record net.austizz.ultimatebankingsystem.api.pc.PcDesktopMenuEvent.AppEntry`

App shortcut with its registration ID, caption and window options.

| Accessor | Meaning |
| --- | --- |
| `ResourceLocation id()` | stable identifier for this entry |
| `Component title()` | heading shown to the user |
| `PcWindowOptions options()` | window sizing and behavior settings |

| Public signature | Contract |
| --- | --- |
| `AppEntry(ResourceLocation id, Component title, PcWindowOptions options)` | Constructs the record in the component order shown above. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |
