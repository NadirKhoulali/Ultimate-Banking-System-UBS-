# UBS API · Shop

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiShopManagementSnapshot

`record net.austizz.ultimatebankingsystem.api.shop.ApiShopManagementSnapshot`

Point-in-time view of shop management data.

| Accessor | Meaning |
| --- | --- |
| `UUID shopId()` | UUID of the shop |
| `UUID ownerId()` | UUID of the owner |
| `String name()` | human-readable name of this entry |
| `String type()` | classification used to interpret this value |
| `String displayType()` | localized or readable shop category |
| `int level()` | current progression level |
| `long revenueDollars()` | revenue in dollars |
| `long nextLevelTargetDollars()` | next level target in dollars |
| `long usedClaimBlocks()` | number of blocks consumed by the shop's claims |
| `long claimCapacityBlocks()` | total claim allowance in blocks |
| `int claimRegions()` | registered bounds of this shop |
| `int stockroomRegions()` | registered storage areas |
| `boolean setupComplete()` | whether the shop meets its setup requirements |
| `boolean currentlyOpen()` | whether the shop is currently open for business |
| `int maxDisplayBlocks()` | display capacity at the current shop level |
| `int maxCashiers()` | cashier capacity at the current shop level |
| `int maxAssignedOrderPallets()` | order pallet capacity at the current shop level |
| `List<ApiShopParticipantSnapshot> participants()` | assigned players and their effective shop roles |

| Public signature | Contract |
| --- | --- |
| `ApiShopManagementSnapshot(UUID shopId, UUID ownerId, String name, String type, String displayType, int level, long revenueDollars, long nextLevelTargetDollars, long usedClaimBlocks, long claimCapacityBlocks, int claimRegions, int stockroomRegions, boolean setupComplete, boolean currentlyOpen, int maxDisplayBlocks, int maxCashiers, int maxAssignedOrderPallets, List<ApiShopParticipantSnapshot> participants)` | Creates the shop management snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiShopParticipantSnapshot

`record net.austizz.ultimatebankingsystem.api.shop.ApiShopParticipantSnapshot`

Point-in-time view of shop participant data.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `String role()` | role governing delegated access |
| `boolean canManage()` | whether this participant may manage the shop |
| `boolean canBuild()` | whether this participant may build in the shop |

| Public signature | Contract |
| --- | --- |
| `ApiShopParticipantSnapshot(UUID playerId, String role, boolean canManage, boolean canBuild)` | Creates the shop participant snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## UltimateShopManagementApi

`interface net.austizz.ultimatebankingsystem.api.shop.UltimateShopManagementApi`

Shop lookup, permissions and lifecycle. Use the supported role and type lists before submitting changes.

| Public signature | Contract |
| --- | --- |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiShopManagementSnapshot> getShops()` | Lists shop management snapshots across owners. |
| `Optional<ApiShopManagementSnapshot> getShop(UUID shopId)` | Looks up a shop management snapshot by UUID.<br>`shopId` — UUID of the shop<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiShopManagementSnapshot> findShop(String nameOrId)` | Resolves a shop name or UUID to a management snapshot.<br>`nameOrId` — display name or UUID string to resolve<br>Returns the matching value, or empty when unavailable. |
| `List<ApiShopManagementSnapshot> getOwnedShops(UUID playerId)` | Lists shops directly owned by the player.<br>`playerId` — Minecraft player UUID |
| `List<ApiShopManagementSnapshot> getAccessibleShops(UUID playerId)` | Lists shops accessible through ownership or participation.<br>`playerId` — Minecraft player UUID |
| `boolean shopExists(UUID shopId)` | Looks up the shop by UUID. Existence alone does not grant access.<br>`shopId` — UUID of the shop |
| `boolean playerOwnsShop(UUID playerId, UUID shopId)` | Checks direct ownership of the specified shop. Delegated access is separate.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean playerOwnsAnyShop(UUID playerId)` | Checks whether this player owns at least one shop.<br>`playerId` — Minecraft player UUID |
| `Optional<String> getPlayerRole(UUID playerId, UUID shopId)` | Reads this player's role in the specified shop.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop<br>Returns the matching value, or empty when unavailable. |
| `boolean playerCanManageShop(UUID playerId, UUID shopId)` | Checks the participant's management privileges.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean playerCanBuildInShop(UUID playerId, UUID shopId)` | Checks building rights independently of management rights.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean isShopSetupComplete(UUID shopId)` | Checks whether shop setup requirements have been met.<br>`shopId` — UUID of the shop |
| `boolean isShopCurrentlyOpen(UUID shopId)` | Evaluates whether the shop is open at the current server time.<br>`shopId` — UUID of the shop |
| `int getMaximumShopsPerOwner()` | Reads the configured per-owner shop cap. |
| `List<String> getSupportedShopTypes()` | Lists accepted shop type identifiers. Query before creating or reclassifying a shop. |
| `List<String> getSupportedParticipantRoles()` | Lists role identifiers accepted by participant management. |
| `ApiManagementResult createShop(UUID ownerId, String name, String type)` | Requests a shop for this owner. Check capacity, owner availability and the result before continuing.<br>`ownerId` — UUID of the owner<br>`name` — human-readable name of this entry<br>`type` — classification used to interpret this value<br>Returns success and an explanatory message. |
| `ApiManagementResult renameShop(UUID ownerId, UUID shopId, String newName)` | Requests a new display name while preserving the shop ID.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`newName` — proposed display name for the shop<br>Returns success and an explanatory message. |
| `ApiManagementResult setShopType(UUID ownerId, UUID shopId, String type)` | Requests a supported shop type for the existing shop.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`type` — classification used to interpret this value<br>Returns success and an explanatory message. |
| `ApiManagementResult setOpeningHours(UUID ownerId, UUID shopId, String schedule)` | Updates the shop schedule using UBS time ranges such as ALL&#124;09:00&#124;21:00.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`schedule` — opening-hours expression such as ALL&#124;09:00&#124;21:00<br>Returns success and an explanatory message. |
| `ApiManagementResult setParticipantRole(UUID ownerId, UUID shopId, UUID playerId, String role)` | Grants or changes a participant's shop role subject to owner authorization.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`playerId` — Minecraft player UUID<br>`role` — role governing delegated access<br>Returns success and an explanatory message. |
| `ApiManagementResult removeParticipant(UUID ownerId, UUID shopId, UUID playerId)` | Removes delegated shop access from the selected player.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult deleteShop(UUID ownerId, UUID shopId, String confirmationName)` | Requests permanent removal of this shop. Confirm the shop ID before submission.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`confirmationName` — current shop name supplied to confirm deletion<br>Returns success and an explanatory message. |

## UltimateShopManagementApiImpl

`class net.austizz.ultimatebankingsystem.api.shop.UltimateShopManagementApiImpl`

UBS implementation of `UltimateShopManagementApi`. Obtain the shared service from UltimateBankingApiProvider.

| Public signature | Contract |
| --- | --- |
| `UltimateShopManagementApiImpl()` | Constructs a service instance. Use the shared provider in addons. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiShopManagementSnapshot> getShops()` | Lists shop management snapshots across owners. |
| `Optional<ApiShopManagementSnapshot> getShop(UUID shopId)` | Looks up a shop management snapshot by UUID.<br>`shopId` — UUID of the shop<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiShopManagementSnapshot> findShop(String nameOrId)` | Resolves a shop name or UUID to a management snapshot.<br>`nameOrId` — display name or UUID string to resolve<br>Returns the matching value, or empty when unavailable. |
| `List<ApiShopManagementSnapshot> getOwnedShops(UUID playerId)` | Lists shops directly owned by the player.<br>`playerId` — Minecraft player UUID |
| `List<ApiShopManagementSnapshot> getAccessibleShops(UUID playerId)` | Lists shops accessible through ownership or participation.<br>`playerId` — Minecraft player UUID |
| `boolean shopExists(UUID shopId)` | Looks up the shop by UUID. Existence alone does not grant access.<br>`shopId` — UUID of the shop |
| `boolean playerOwnsShop(UUID playerId, UUID shopId)` | Checks direct ownership of the specified shop. Delegated access is separate.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean playerOwnsAnyShop(UUID playerId)` | Checks whether this player owns at least one shop.<br>`playerId` — Minecraft player UUID |
| `Optional<String> getPlayerRole(UUID playerId, UUID shopId)` | Reads this player's role in the specified shop.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop<br>Returns the matching value, or empty when unavailable. |
| `boolean playerCanManageShop(UUID playerId, UUID shopId)` | Checks the participant's management privileges.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean playerCanBuildInShop(UUID playerId, UUID shopId)` | Checks building rights independently of management rights.<br>`playerId` — Minecraft player UUID<br>`shopId` — UUID of the shop |
| `boolean isShopSetupComplete(UUID shopId)` | Checks whether shop setup requirements have been met.<br>`shopId` — UUID of the shop |
| `boolean isShopCurrentlyOpen(UUID shopId)` | Evaluates whether the shop is open at the current server time.<br>`shopId` — UUID of the shop |
| `int getMaximumShopsPerOwner()` | Reads the configured per-owner shop cap. |
| `List<String> getSupportedShopTypes()` | Lists accepted shop type identifiers. Query before creating or reclassifying a shop. |
| `List<String> getSupportedParticipantRoles()` | Lists role identifiers accepted by participant management. |
| `ApiManagementResult createShop(UUID ownerId, String name, String type)` | Requests a shop for this owner. Check capacity, owner availability and the result before continuing.<br>`ownerId` — UUID of the owner<br>`name` — human-readable name of this entry<br>`type` — classification used to interpret this value<br>Returns success and an explanatory message. |
| `ApiManagementResult renameShop(UUID ownerId, UUID shopId, String newName)` | Requests a new display name while preserving the shop ID.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`newName` — proposed display name for the shop<br>Returns success and an explanatory message. |
| `ApiManagementResult setShopType(UUID ownerId, UUID shopId, String type)` | Requests a supported shop type for the existing shop.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`type` — classification used to interpret this value<br>Returns success and an explanatory message. |
| `ApiManagementResult setOpeningHours(UUID ownerId, UUID shopId, String schedule)` | Updates the shop schedule using UBS time ranges such as ALL&#124;09:00&#124;21:00.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`schedule` — opening-hours expression such as ALL&#124;09:00&#124;21:00<br>Returns success and an explanatory message. |
| `ApiManagementResult setParticipantRole(UUID ownerId, UUID shopId, UUID playerId, String role)` | Grants or changes a participant's shop role subject to owner authorization.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`playerId` — Minecraft player UUID<br>`role` — role governing delegated access<br>Returns success and an explanatory message. |
| `ApiManagementResult removeParticipant(UUID ownerId, UUID shopId, UUID playerId)` | Removes delegated shop access from the selected player.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult deleteShop(UUID ownerId, UUID shopId, String confirmationName)` | Requests permanent removal of this shop. Confirm the shop ID before submission.<br>`ownerId` — UUID of the owner<br>`shopId` — UUID of the shop<br>`confirmationName` — current shop name supplied to confirm deletion<br>Returns success and an explanatory message. |
