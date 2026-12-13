# In-game PC apps

[All PC signatures](wiki/API-Reference-Pc.md) · [Test addon](wiki/API-Examples.md) · [Desktop menu and HUD](wiki/API-Extensions.md)

Register a client-side NeoForge app with `PcAppRegistrationEvent`. The ID is the app's permanent identity. Use your mod's namespace and keep the ID stable so installations and shortcuts survive upgrades.

```java
@EventBusSubscriber(modid = "example", value = Dist.CLIENT)
public final class ExamplePcApps {
    @SubscribeEvent
    static void register(PcAppRegistrationEvent event) {
        event.register(ResourceLocation.fromNamespaceAndPath("example", "counter"),
                Component.literal("Counter"), PcWindowOptions.DEFAULT, Counter::new);
    }

    private static final class Counter implements PcAppContent {
        private int x;
        private int y;
        private int count;

        @Override
        public void layout(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
        }

        @Override
        public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            graphics.drawString(Minecraft.getInstance().font, "Clicks " + count,
                    x + 10, y + 10, 0xFFF5F7FC, false);
        }

        @Override
        public boolean mouseClicked(double mouseX, double mouseY, int button) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                return false;
            }
            count++;
            return true;
        }
    }
}
```

The factory creates a content instance when the window opens. Keep your app state in that instance. Minimizing or resizing leaves it alive. Implement `closed()` to release resources or save data. The desktop calls `layout(...)` with the content area's position and dimensions in Minecraft GUI pixels. These coordinates also apply to mouse input. Implement `renderPreview(...)` to draw the thumbnail using the rectangle it receives. The same live instance can be visible behind or beside its thumbnail, so preview drawing should leave window state and focus alone.

The registration overload with an icon accepts a PNG resource such as `example:textures/gui/pc/counter.png`. Players can install or remove registered apps through Marketplace. Installations are local to the Minecraft profile and the app code comes from installed client mods.

The API follows the Windows App SDK distinction between a window frame, its hosted content, and its lifecycle. The current UI uses Minecraft widgets and rendering. [Windows windowing overview](https://learn.microsoft.com/en-us/windows/apps/develop/ui/windowing-overview) · [Windows desktop app lifecycle](https://learn.microsoft.com/en-us/windows/apps/develop/launch/app-lifecycle)

## Notifications

Override `setNotificationPublisher` and retain the consumer to post alerts while the app instance is open.

```java
private Consumer<PcAppNotification> notifications = ignored -> {};

@Override
public void setNotificationPublisher(Consumer<PcAppNotification> publisher) {
    notifications = publisher;
}

private void onExported() {
    notifications.accept(new PcAppNotification("Export complete", "Your report is in Documents."));
}
```

Use a nonempty key scoped to the app to update an existing alert in place. Progress accepts percentages from 0 to 100 and the constants `NO_PROGRESS` and `INDETERMINATE`. An optional image refers to a file UUID on the PC drive. Buttons and inline replies invoke app callbacks on the client thread. History preserves the message, image reference, and progress across sessions. App callbacks are runtime-only. The desktop applies the user's banner, sound, history, and Do Not Disturb preferences to each delivery.

## System services API v1

Override `setServices(PcAppServices services)` and use the latest service instance on the Minecraft client thread. The app gets the same stable app ID between launches. `drive()` is the signed-in PC's shared drive. `appData()` is a separate persistent virtual drive for your app on that PC. Both return opaque UUIDs that survive renames and moves within their drive. File operations report failures as `IOException`. Store a UUID when you need to reopen a file, and ask the drive for its current name or path for display.

- **File dialogs.** Send a `PcFileDialog.Request` with a mode, optional starting folder, filename suggestion, file-type filters, and whether Open permits multiple selections. An empty filter extension list matches all files. The owner window must be active. Escape or Cancel does not call the accept callback. Use the optional cancellation callback if the app needs to update its state. Save As returns a parent and filename, plus an existing file ID only after the user confirms overwrite. The caller writes or creates the file inside the accept callback. Throw `IOException` there to show the failure in the dialog.
- **File handlers.** Call `event.registerFileHandler(appId, "txt", ".md")` alongside app registration and implement `openFile(UUID)` in the content instance. Read the file through `services.drive()`. Users can set a default in Settings or choose an app for one open from Files. Call `services.open(fileId)` to use the same routing as Files and Desktop Search.
- **Clipboard.** Read or set `PcClipboard.Text`, `PcClipboard.Image`, or `PcClipboard.Files` through `services.clipboard()`. Image bytes are copied on input and output. File clipboard items refer to files on the shared drive. A successful cut-and-paste in Files clears the item. Clipboard contents live in the current PC session.

The virtual drive API uses PC paths only. The app data store is separated by registered app identity. NeoForge governs the capabilities of the underlying mod. For design references and implementation dependencies, see [PC system services research](pc-system-services-research.md).

## Multiple windows

Register a factory that returns a fresh content instance on every call. The desktop may have multiple windows from the same factory. Keep documents, tab selection, and editor state in the content instance. App data, settings you store there, and the clipboard are shared between instances of the same app on the signed-in PC.

Use `services.openNewWindow()` to open another window of the same app. Override `windowTitle()` to supply that window's current document, folder, or session name. The desktop appends the app name and reuses the result for taskbar previews and window switching. `renderPreview(...)` receives the bounds for that particular window and should leave live state untouched. `focusChanged(...)` and `closed()` apply to the individual instance. A file dialog belongs to the active window that requested it.

[Windows 11 multi-window research](pc-multi-window-research.md)

## Drag and drop

Override the drag hooks on `PcAppContent`. The desktop starts a drag after a handled primary-button press moves past the drag threshold. `dragSource(pressX, pressY)` receives the original press position. Return an `Offer` to capture the pointer, or return `null` to keep ordinary mouse dragging and release behavior. After capture, the desktop consumes that gesture's ordinary drag and release callbacks. A source that already started another pointer interaction should end it when it returns an offer.

```java
import net.austizz.ultimatebankingsystem.api.pc.PcDragDrop;
import net.austizz.ultimatebankingsystem.api.pc.PcDragDrop.Effect;
import java.util.List;
import java.util.Set;
import java.util.UUID;

// Methods on your PcAppContent implementation.
// fileAt() is your own hit test. It returns a UUID from services.drive().
@Override
public PcDragDrop.Offer dragSource(double pressX, double pressY) {
    UUID id = fileAt(pressX, pressY);
    if (id == null) return null;
    var data = PcDragDrop.Data.of(PcDragDrop.FILES, new PcDragDrop.Files(List.of(id)));
    return new PcDragDrop.Offer(data, Set.of(Effect.COPY), Effect.COPY, "File");
}

private final PcDragDrop.Target inbox = new PcDragDrop.Target() {
    @Override
    public Set<Effect> dragOver(PcDragDrop.Event event) {
        return event.data().get(PcDragDrop.FILES).isPresent()
                ? Set.of(Effect.COPY) : Set.of();
    }

    @Override
    public boolean drop(PcDragDrop.Event event, Effect effect) {
        var files = event.data().get(PcDragDrop.FILES).orElseThrow();
        try {
            services.drive().transferFiles(files.ids(), inboxFolderId, false);
            return true;
        } catch (java.io.IOException error) {
            status = error.getMessage();
            return false;
        }
    }
};

@Override
public PcDragDrop.Target dropTarget(PcDragDrop.Event event) {
    return inboxBounds.contains(event.x(), event.y()) ? inbox : null;
}
```

- **Data.** `FILES` contains UUIDs on the signed-in PC's shared virtual drive. Use `services.drive()` to resolve them when the drop happens. `TEXT` contains a string. Use `new PcDragDrop.Format<>("yourmod:your_format", YourRecord.class)` for an agreed custom format. Both apps use the same ID and Java type. Use `data.with(format, value)` to offer another representation. Custom values must be immutable. Drag data is independent of the clipboard.
- **Targets.** Coordinates match `layout(...)` and mouse input. Return a stable target object per drop zone. The desktop calls `dragEnter`, then `dragOver` repeatedly, and `dragLeave` on exit, cancellation, or after the drop. Keep hover callbacks cheap and reserve writes for `drop`. The desktop checks the topmost visible window, can switch to a window when the user dwells over its taskbar preview, and checks the target and effect again on release.
- **Effects.** Ctrl requests Copy, Shift requests Move, and Ctrl+Shift requests Link. An explicitly requested effect must be accepted by both sides. Without a modifier the source's preferred effect wins when the target accepts it, otherwise the desktop tries Copy, Move, then Link. `Effect.NONE` means no drop. The desktop calls `dragCompleted` once for an active drag. A successful Move can transfer an existing UUID in the target, as Files does, or let the source remove an app-owned item after confirmed completion. Agree on one owner for that cleanup.
- **Files.** The built-in Files app moves items between locations on the shared drive by default. Ctrl copies. It accepts folders, tabs, sidebar locations and another Files window. Notes opens text files and can insert offered text. Photos opens supported image files. The PC routes these transfers between its own windows.

[Windows drag-and-drop research](pc-drag-and-drop-research.md) · [Microsoft drag-and-drop guide](https://learn.microsoft.com/en-us/windows/apps/develop/data/drag-and-drop)
