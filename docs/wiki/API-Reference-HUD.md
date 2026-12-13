# UBS API · HUD

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## HudReservationsEvent

`class net.austizz.ultimatebankingsystem.api.HudReservationsEvent`

Client game-bus event fired just before UBS places its HUD. Custom renderers can report visible rectangles, including widgets drawn via raw graphics APIs or outside named layers. Coordinates are scaled GUI pixels, relative to the top left. Report each visible widget every frame using a distinct namespaced ID. The sink is valid only during dispatch.

| Public signature | Contract |
| --- | --- |
| `HudReservationsEvent(int width, int height, boolean screenOpen, HudReservationsEvent.Sink sink)` | Creates the HUD reservations event for this dispatch.<br>`width` — horizontal extent<br>`height` — vertical extent<br>`screenOpen` — whether a Minecraft screen is open<br>`sink` — frame-local reservation receiver |
| `int width()` | Returns the horizontal extent. |
| `int height()` | Returns the vertical extent. |
| `boolean screenOpen()` | Reports whether a GUI screen is currently open during HUD placement. |
| `void reserve(ResourceLocation id, int x, int y, int w, int h)` | Reports the visible part of one HUD rectangle for this frame. Off-screen portions are clipped.<br>`id` — stable identifier for this entry<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`w` — width in scaled GUI pixels<br>`h` — height in scaled GUI pixels |

## HudReservationsEvent.Sink

`interface net.austizz.ultimatebankingsystem.api.HudReservationsEvent.Sink`

Receives clipped HUD rectangles during this frame's event only.

| Public signature | Contract |
| --- | --- |
| `void reserve(ResourceLocation id, int x, int y, int width, int height)` | Reports the visible part of one HUD rectangle for this frame. Off-screen portions are clipped.<br>`id` — stable identifier for this entry<br>`x` — horizontal coordinate<br>`y` — vertical coordinate<br>`width` — horizontal extent<br>`height` — vertical extent |
