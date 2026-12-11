# Windows drag and drop

## Source, target, and payload

- Windows UI elements opt into dragging and receiving drops separately. A source constructs a data package when the drag begins. A target checks the formats and its own drop rules as the pointer moves, then reads the accepted data when the user releases it. The same contract works within a list or app and between different apps or windows. Folder rows can be separate targets from the surrounding list. [Microsoft drag and drop guide](https://learn.microsoft.com/en-us/windows/apps/develop/data/drag-and-drop)
- A package can expose several formats at once, so a target can choose the representation it understands. Windows defines shared formats for text, storage items, bitmaps and other common data, and allows applications to publish custom formats. Storage items include files and folders and can be offered as a list. [Microsoft DataPackage reference](https://learn.microsoft.com/en-us/uwp/api/windows.applicationmodel.datatransfer.datapackage) · [Microsoft custom formats](https://learn.microsoft.com/en-us/uwp/api/windows.applicationmodel.datatransfer.datapackage.setdata)

## Lifecycle and feedback

- The drag manager resolves the window under the pointer and dispatches enter, over and leave as the pointer moves between targets. It reevaluates the effect when relevant keyboard state changes, even if the pointer stays in place. Button release attempts the current drop, while cancellation clears the current hover. The target reports the performed effect to the source. [Microsoft DoDragDrop](https://learn.microsoft.com/en-us/windows/win32/api/ole2/nf-ole2-dodragdrop)
- The source advertises its allowed operations and can express a preferred default. The target accepts an available operation based on the formats, position and modifiers, or rejects the drop. Windows uses the negotiated effect for pointer feedback and lets targets customize the caption and drag graphic. The source receives completion on success or cancellation, so source cleanup for a move can follow the confirmed result. [Microsoft allowed operations](https://learn.microsoft.com/en-us/uwp/api/windows.applicationmodel.datatransfer.dragdrop.core.coredragoperation.allowedoperations) · [Microsoft drag and drop guide](https://learn.microsoft.com/en-us/windows/apps/develop/data/drag-and-drop)
- Keep hover work cheap. Format checks belong in hover, while data processing and writes belong in the drop handler. Resolve the target again on release so an outdated position or effect cannot authorize a drop. [Microsoft Shell data object](https://learn.microsoft.com/en-us/windows/win32/shell/dataobject) · [Microsoft IDropTarget Drop](https://learn.microsoft.com/en-us/windows/win32/api/oleidl/nf-oleidl-idroptarget-drop)

## File Explorer conventions

- Explorer uses **Ctrl** for copy, **Shift** for move, and **Ctrl+Shift** for a shortcut. With no modifiers, moving within the same drive defaults to move, while dropping on a different drive defaults to copy. These defaults apply to the file shell. Apps may choose their own valid default, such as copying an image into a document. [Microsoft's Raymond Chen on file drag effects](https://devblogs.microsoft.com/oldnewthing/20041112-00/?p=37323) · [Microsoft Shell Clipboard Formats](https://learn.microsoft.com/en-us/windows/win32/shell/clipboard)

## In-game API implications

- Route the active drag through the desktop, with one active source. Hit-test the topmost visible window before checking whether its content accepts the drop. Resolve target regions in that window's own coordinates. This allows two windows of the same app to participate as independently as two different apps.
- Treat PC file items as references to the virtual drive. The supported surface is the in-game desktop and its apps. Third-party apps can share custom data through an agreed format identifier and schema.
- Verify accepted and rejected effects, modifier changes without pointer motion, drop routing when windows overlap, and cleanup when the source or target disappears. Use different source and destination folders in Files, plus an app target that consumes a file without moving it. Confirm successful moves preserve the data and rejected or cancelled drops leave the source intact.
