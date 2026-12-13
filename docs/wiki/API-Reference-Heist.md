# UBS API · Heist

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiHeistDrillSnapshot

`record net.austizz.ultimatebankingsystem.api.heist.ApiHeistDrillSnapshot`

Point-in-time view of heist drill data.

| Accessor | Meaning |
| --- | --- |
| `String targetType()` | classification of the session objective |
| `UUID ownerId()` | UUID of the owner |
| `ApiBlockPosition position()` | dimension and block coordinates |
| `long finishesAtTick()` | server tick at which the timer expires |
| `int jamsRemaining()` | remaining interruption count for this session objective |
| `boolean jammed()` | whether progress is currently interrupted |
| `boolean completed()` | whether the task has finished |

| Public signature | Contract |
| --- | --- |
| `ApiHeistDrillSnapshot(String targetType, UUID ownerId, ApiBlockPosition position, long finishesAtTick, int jamsRemaining, boolean jammed, boolean completed)` | Creates the heist drill snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiHeistHackSnapshot

`record net.austizz.ultimatebankingsystem.api.heist.ApiHeistHackSnapshot`

Point-in-time view of heist hack data.

| Accessor | Meaning |
| --- | --- |
| `ApiBlockPosition position()` | dimension and block coordinates |
| `long finishesAtTick()` | server tick at which the timer expires |
| `long pausedUntilTick()` | server tick at which the pause ends |
| `boolean waitingForRestart()` | whether interaction is needed to resume progress |

| Public signature | Contract |
| --- | --- |
| `ApiHeistHackSnapshot(ApiBlockPosition position, long finishesAtTick, long pausedUntilTick, boolean waitingForRestart)` | Creates the heist hack snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiHeistMemberSnapshot

`record net.austizz.ultimatebankingsystem.api.heist.ApiHeistMemberSnapshot`

Point-in-time view of heist member data.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `String name()` | human-readable name of this entry |
| `boolean accepted()` | whether the invitation was accepted |
| `boolean ready()` | whether the crew member has confirmed readiness |
| `boolean active()` | whether this entry is currently active |
| `boolean dead()` | whether the member has died in this session |
| `boolean online()` | whether the player is connected |
| `long scoreCents()` | score in cents |
| `Set<UUID> bagIds()` | tracked bag identifiers for this member |

| Public signature | Contract |
| --- | --- |
| `ApiHeistMemberSnapshot(UUID playerId, String name, boolean accepted, boolean ready, boolean active, boolean dead, boolean online, long scoreCents, Set<UUID> bagIds)` | Creates the heist member snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiHeistSessionSnapshot

`record net.austizz.ultimatebankingsystem.api.heist.ApiHeistSessionSnapshot`

Point-in-time view of heist session data.

| Accessor | Meaning |
| --- | --- |
| `UUID sessionId()` | identifier of the current session |
| `UUID leaderId()` | UUID of the crew leader |
| `UUID bankId()` | UUID of the issuing bank |
| `String bankName()` | display name of the bank at snapshot time |
| `String premiseId()` | identifier scoped to the selected bank |
| `ApiBlockBounds premiseBounds()` | inclusive bounds of the selected bank premise |
| `ApiBlockPosition exit()` | designated exit position |
| `float exitYaw()` | facing at the exit in degrees |
| `String phase()` | current stage of the session |
| `long createdAtMillis()` | created at in in thousandthsseconds |
| `long countdownEndsAtTick()` | scheduled end of the countdown in server ticks |
| `long startedAtMillis()` | started at in in thousandthsseconds |
| `long startedAtTick()` | server tick when the session began |
| `long deadlineTick()` | final server tick allowed for this session |
| `long extractionStartedTick()` | server tick when the extraction phase began |
| `long totalLootCents()` | total loot in cents |
| `boolean lootArmed()` | whether the session has activated its loot phase |
| `boolean alarmed()` | whether an alarm has been raised |
| `String alarmReason()` | server-reported cause of the alarm |
| `List<ApiHeistMemberSnapshot> members()` | participants and their current state |
| `List<ApiHeistDrillSnapshot> drills()` | point-in-time drill progress |
| `List<ApiHeistHackSnapshot> hacks()` | point-in-time terminal progress |
| `int completedComputerHacks()` | completed terminal objectives in this session |
| `Set<String> breachedTargets()` | targets already marked complete by the server |
| `Set<UUID> cancelVotes()` | cancellation votes recorded for this run |

| Public signature | Contract |
| --- | --- |
| `ApiHeistSessionSnapshot(UUID sessionId, UUID leaderId, UUID bankId, String bankName, String premiseId, ApiBlockBounds premiseBounds, ApiBlockPosition exit, float exitYaw, String phase, long createdAtMillis, long countdownEndsAtTick, long startedAtMillis, long startedAtTick, long deadlineTick, long extractionStartedTick, long totalLootCents, boolean lootArmed, boolean alarmed, String alarmReason, List<ApiHeistMemberSnapshot> members, List<ApiHeistDrillSnapshot> drills, List<ApiHeistHackSnapshot> hacks, int completedComputerHacks, Set<String> breachedTargets, Set<UUID> cancelVotes)` | Creates the heist session snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiHeistTargetSnapshot

`record net.austizz.ultimatebankingsystem.api.heist.ApiHeistTargetSnapshot`

Point-in-time view of heist target data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `String bankName()` | display name of the bank at snapshot time |
| `String premiseId()` | identifier scoped to the selected bank |
| `ApiBlockBounds bounds()` | inclusive limits of the claimed region |
| `ApiBlockPosition exit()` | designated exit position |
| `float exitYaw()` | facing at the exit in degrees |
| `ApiBlockPosition ownerPc()` | position of the registered owner computer |
| `ApiBlockPosition vaultDoor()` | position of the registered vault door |
| `boolean eligible()` | whether this target currently meets the requirements |
| `List<String> blockers()` | unmet eligibility requirements |
| `int physicalLootSources()` | number of physical inventory sources reported by the target |
| `long bankCooldownRemainingMillis()` | bank cooldown remaining in in thousandthsseconds |

| Public signature | Contract |
| --- | --- |
| `ApiHeistTargetSnapshot(UUID bankId, String bankName, String premiseId, ApiBlockBounds bounds, ApiBlockPosition exit, float exitYaw, ApiBlockPosition ownerPc, ApiBlockPosition vaultDoor, boolean eligible, List<String> blockers, int physicalLootSources, long bankCooldownRemainingMillis)` | Creates the heist target snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## HeistDoorAdapter

`interface net.austizz.ultimatebankingsystem.api.heist.HeistDoorAdapter`

Adapter for opening and restoring third-party doors during a UBS heist.

| Public signature | Contract |
| --- | --- |
| `boolean matches(BlockState state)` | Checks whether this block state is supported by a registered door integration.<br>`state` — current Minecraft block state |
| `boolean setBreached(ServerLevel level, BlockPos pos, BlockState state, boolean breached)` | Returns true when the adapter handled the requested breached state.<br>`level` — server world containing the block<br>`pos` — block coordinates within the level<br>`state` — current Minecraft block state<br>`breached` — requested in-game door state |

## HeistDoorAdapterRegistry

`class net.austizz.ultimatebankingsystem.api.heist.HeistDoorAdapterRegistry`

Shared collection of custom door callbacks.

| Public signature | Contract |
| --- | --- |
| `static void register(HeistDoorAdapter adapter)` | Adds a provider to the shared registry. Register once during integration setup.<br>`adapter` — compatibility handler instance |
| `static void unregister(HeistDoorAdapter adapter)` | Removes the previously registered instance and reports whether it was present.<br>`adapter` — compatibility handler instance |
| `static List<HeistDoorAdapter> adapters()` | Lists currently registered door adapters without exposing the backing collection. |
| `static boolean matches(BlockState state)` | Checks whether this block state is supported by a registered door integration.<br>`state` — current Minecraft block state |
| `static boolean setBreached(ServerLevel level, BlockPos pos, BlockState state, boolean breached)` | Applies the requested in-game door state and reports whether it was handled.<br>`level` — server world containing the block<br>`pos` — block coordinates within the level<br>`state` — current Minecraft block state<br>`breached` — requested in-game door state |

## HeistLifecycleEvent

`class net.austizz.ultimatebankingsystem.api.heist.HeistLifecycleEvent`

Live NeoForge event emitted for a session lifecycle transition.

| Public signature | Contract |
| --- | --- |
| `HeistLifecycleEvent(HeistLifecycleEvent.Stage stage, UUID sessionId, UUID bankId, String premiseId, Set<UUID> crew, String detail)` | Creates the heist lifecycle event for this dispatch.<br>`stage` — transition that caused this event<br>`sessionId` — identifier of the current session<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>`crew` — participating player UUIDs<br>`detail` — secondary text describing this event |
| `HeistLifecycleEvent.Stage stage()` | Returns the transition that caused this event. |
| `UUID sessionId()` | Returns the identifier of the current session. |
| `UUID bankId()` | Returns the UUID of the issuing bank. |
| `String premiseId()` | Returns the identifier scoped to the selected bank. |
| `Set<UUID> crew()` | Returns the participating player UUIDs. |
| `String detail()` | Returns the secondary text describing this event. |

## HeistLifecycleEvent.Stage

`enum net.austizz.ultimatebankingsystem.api.heist.HeistLifecycleEvent.Stage`

Session transitions reported by lifecycle callbacks.

- `STARTED` — Started session transition.
- `ALARMED` — Alarmed session transition.
- `SUCCEEDED` — Succeeded session transition.
- `FAILED` — Failed session transition.

| Public signature | Contract |
| --- | --- |
| `static HeistLifecycleEvent.Stage[] values()` | Returns the constants in declaration order. |
| `static HeistLifecycleEvent.Stage valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## HeistLootValueProvider

`interface net.austizz.ultimatebankingsystem.api.heist.HeistLootValueProvider`

Optional stack valuation callback. Return an empty OptionalLong for unsupported items.

| Public signature | Contract |
| --- | --- |
| `OptionalLong valueCents(MinecraftServer server, ItemStack stack)` | Quotes a stack's value in cents. Decline unsupported stacks so other providers can handle them.<br>`server` — current logical Minecraft server<br>`stack` — item stack presented for valuation |

## HeistLootValueRegistry

`class net.austizz.ultimatebankingsystem.api.heist.HeistLootValueRegistry`

Server-side registry for custom item valuation.

| Public signature | Contract |
| --- | --- |
| `static void register(HeistLootValueProvider provider)` | Adds a provider to the shared registry. Register once during integration setup.<br>`provider` — valuation callback instance |
| `static boolean unregister(HeistLootValueProvider provider)` | Removes the previously registered instance and reports whether it was present.<br>`provider` — valuation callback instance |
| `static List<HeistLootValueProvider> providers()` | Lists custom loot valuation callbacks in registry order. |

## UbsHeistLifecycleEvent

`class net.austizz.ultimatebankingsystem.api.heist.UbsHeistLifecycleEvent`

Notification of a heist lifecycle transition.

| Public signature | Contract |
| --- | --- |
| `UbsHeistLifecycleEvent(UbsHeistLifecycleEvent.Stage stage, UUID sessionId, UUID bankId, String premiseId, Set<UUID> crew, String detail)` | Creates the ubs heist lifecycle event for this dispatch.<br>`stage` — transition that caused this event<br>`sessionId` — identifier of the current session<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>`crew` — participating player UUIDs<br>`detail` — secondary text describing this event |
| `UbsHeistLifecycleEvent.Stage stage()` | Returns the transition that caused this event. |
| `UUID sessionId()` | Returns the identifier of the current session. |
| `UUID bankId()` | Returns the UUID of the issuing bank. |
| `String premiseId()` | Returns the identifier scoped to the selected bank. |
| `Set<UUID> crew()` | Returns the participating player UUIDs. |
| `String detail()` | Returns the secondary text describing this event. |

## UbsHeistLifecycleEvent.Stage

`enum net.austizz.ultimatebankingsystem.api.heist.UbsHeistLifecycleEvent.Stage`

Session transitions reported by lifecycle callbacks.

- `STARTED` — Started session transition.
- `ALARMED` — Alarmed session transition.
- `SUCCEEDED` — Succeeded session transition.
- `FAILED` — Failed session transition.

| Public signature | Contract |
| --- | --- |
| `static UbsHeistLifecycleEvent.Stage[] values()` | Returns the constants in declaration order. |
| `static UbsHeistLifecycleEvent.Stage valueOf(String name)` | Looks up the exact constant name. Unknown names throw IllegalArgumentException. |

## UltimateHeistApi

`interface net.austizz.ultimatebankingsystem.api.heist.UltimateHeistApi`

Server-side session lifecycle. Live target scans and changes must run on the server thread.

| Public signature | Contract |
| --- | --- |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiHeistSessionSnapshot> getSessions()` | Lists planning and active session snapshots. |
| `List<ApiHeistSessionSnapshot> getActiveSessions()` | Lists sessions currently in progress. |
| `Optional<ApiHeistSessionSnapshot> getSession(UUID sessionId)` | Looks up one session by its stable ID.<br>`sessionId` — identifier of the current session<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiHeistSessionSnapshot> getPlayerSession(UUID playerId)` | Finds the session associated with a player.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |
| `List<ApiHeistTargetSnapshot> getTargets()` | Scans eligible world locations on the logical server thread. Off-thread calls return an empty list. |
| `Optional<ApiHeistTargetSnapshot> getTarget(UUID bankId, String premiseId)` | Reads the current eligibility and blockers of one bank premise.<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>Returns the matching value, or empty when unavailable. |
| `boolean isPlayerInHeist(UUID playerId)` | Checks membership including planning sessions.<br>`playerId` — Minecraft player UUID |
| `boolean isPlayerInActiveHeist(UUID playerId)` | Checks whether the player is in an active run.<br>`playerId` — Minecraft player UUID |
| `boolean isBankUnderAttack(UUID bankId)` | Tests whether the bank is currently targeted by an active heist.<br>`bankId` — UUID of the issuing bank |
| `long getPlayerCooldownRemainingMillis(UUID playerId)` | Reads remaining player cooldown in milliseconds.<br>`playerId` — Minecraft player UUID |
| `long getBankCooldownRemainingMillis(UUID bankId)` | Reads remaining target bank cooldown in milliseconds.<br>`bankId` — UUID of the issuing bank |
| `long getVictimProtectionRemainingMillis(UUID playerId)` | Reads remaining player protection time in milliseconds.<br>`playerId` — Minecraft player UUID |
| `int getMaximumCrewSize()` | Reads the configured crew size cap. |
| `long getCountdownDurationTicks()` | Reads the countdown length in server ticks. |
| `long getHeistDurationTicks()` | Reads the run time allowance in server ticks. |
| `ApiManagementResult createPlanningSession(UUID playerId)` | Requests a new planning session led by this player.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult invite(UUID leaderId, String playerName)` | Invites a named player to the leader's session.<br>`leaderId` — UUID of the crew leader<br>`playerName` — current name of the player to invite<br>Returns success and an explanatory message. |
| `ApiManagementResult respondToInvite(UUID playerId, boolean accepted)` | Accepts or declines this player's pending invitation.<br>`playerId` — Minecraft player UUID<br>`accepted` — whether the invitation was accepted<br>Returns success and an explanatory message. |
| `ApiManagementResult leave(UUID playerId)` | Requests that the player leave the current session.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult selectTarget(UUID leaderId, UUID bankId, String premiseId)` | Selects a bank and premise for the leader's session subject to live eligibility.<br>`leaderId` — UUID of the crew leader<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>Returns success and an explanatory message. |
| `ApiManagementResult setReady(UUID playerId, boolean ready)` | Updates the member's readiness before the countdown.<br>`playerId` — Minecraft player UUID<br>`ready` — whether the crew member has confirmed readiness<br>Returns success and an explanatory message. |
| `ApiManagementResult startCountdown(UUID leaderId)` | Asks to begin the countdown after crew and target checks.<br>`leaderId` — UUID of the crew leader<br>Returns success and an explanatory message. |
| `ApiManagementResult cancelCountdown(UUID leaderId)` | Requests a return to planning before the run starts.<br>`leaderId` — UUID of the crew leader<br>Returns success and an explanatory message. |
| `ApiManagementResult abandon(UUID playerId)` | Submits the player's request to abandon a run.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |

## UltimateHeistApiImpl

`class net.austizz.ultimatebankingsystem.api.heist.UltimateHeistApiImpl`

UBS implementation of `UltimateHeistApi`. Obtain the shared service from UltimateBankingApiProvider.

| Public signature | Contract |
| --- | --- |
| `UltimateHeistApiImpl()` | Constructs a service instance. Use the shared provider in addons. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiHeistSessionSnapshot> getSessions()` | Lists planning and active session snapshots. |
| `List<ApiHeistSessionSnapshot> getActiveSessions()` | Lists sessions currently in progress. |
| `Optional<ApiHeistSessionSnapshot> getSession(UUID sessionId)` | Looks up one session by its stable ID.<br>`sessionId` — identifier of the current session<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiHeistSessionSnapshot> getPlayerSession(UUID playerId)` | Finds the session associated with a player.<br>`playerId` — Minecraft player UUID<br>Returns the matching value, or empty when unavailable. |
| `List<ApiHeistTargetSnapshot> getTargets()` | Scans eligible world locations on the logical server thread. Off-thread calls return an empty list. |
| `Optional<ApiHeistTargetSnapshot> getTarget(UUID bankId, String premiseId)` | Reads the current eligibility and blockers of one bank premise.<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>Returns the matching value, or empty when unavailable. |
| `boolean isPlayerInHeist(UUID playerId)` | Checks membership including planning sessions.<br>`playerId` — Minecraft player UUID |
| `boolean isPlayerInActiveHeist(UUID playerId)` | Checks whether the player is in an active run.<br>`playerId` — Minecraft player UUID |
| `boolean isBankUnderAttack(UUID bankId)` | Tests whether the bank is currently targeted by an active heist.<br>`bankId` — UUID of the issuing bank |
| `long getPlayerCooldownRemainingMillis(UUID playerId)` | Reads remaining player cooldown in milliseconds.<br>`playerId` — Minecraft player UUID |
| `long getBankCooldownRemainingMillis(UUID bankId)` | Reads remaining target bank cooldown in milliseconds.<br>`bankId` — UUID of the issuing bank |
| `long getVictimProtectionRemainingMillis(UUID playerId)` | Reads remaining player protection time in milliseconds.<br>`playerId` — Minecraft player UUID |
| `int getMaximumCrewSize()` | Reads the configured crew size cap. |
| `long getCountdownDurationTicks()` | Reads the countdown length in server ticks. |
| `long getHeistDurationTicks()` | Reads the run time allowance in server ticks. |
| `ApiManagementResult createPlanningSession(UUID playerId)` | Requests a new planning session led by this player.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult invite(UUID leaderId, String playerName)` | Invites a named player to the leader's session.<br>`leaderId` — UUID of the crew leader<br>`playerName` — current name of the player to invite<br>Returns success and an explanatory message. |
| `ApiManagementResult respondToInvite(UUID playerId, boolean accepted)` | Accepts or declines this player's pending invitation.<br>`playerId` — Minecraft player UUID<br>`accepted` — whether the invitation was accepted<br>Returns success and an explanatory message. |
| `ApiManagementResult leave(UUID playerId)` | Requests that the player leave the current session.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
| `ApiManagementResult selectTarget(UUID leaderId, UUID bankId, String premiseId)` | Selects a bank and premise for the leader's session subject to live eligibility.<br>`leaderId` — UUID of the crew leader<br>`bankId` — UUID of the issuing bank<br>`premiseId` — identifier scoped to the selected bank<br>Returns success and an explanatory message. |
| `ApiManagementResult setReady(UUID playerId, boolean ready)` | Updates the member's readiness before the countdown.<br>`playerId` — Minecraft player UUID<br>`ready` — whether the crew member has confirmed readiness<br>Returns success and an explanatory message. |
| `ApiManagementResult startCountdown(UUID leaderId)` | Asks to begin the countdown after crew and target checks.<br>`leaderId` — UUID of the crew leader<br>Returns success and an explanatory message. |
| `ApiManagementResult cancelCountdown(UUID leaderId)` | Requests a return to planning before the run starts.<br>`leaderId` — UUID of the crew leader<br>Returns success and an explanatory message. |
| `ApiManagementResult abandon(UUID playerId)` | Submits the player's request to abandon a run.<br>`playerId` — Minecraft player UUID<br>Returns success and an explanatory message. |
