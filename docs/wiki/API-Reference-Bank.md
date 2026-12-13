# UBS API · Bank

[Developer index](API-Index.md) · [Examples](API-Examples.md) · [Integration guide](Developer-API.md)

Generated from the public Java declarations. Signatures use short type names. Record components are listed in constructor order. Each component has a public accessor of the same name.

## ApiBankEmployeeSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiBankEmployeeSnapshot`

Point-in-time view of bank employee data.

| Accessor | Meaning |
| --- | --- |
| `UUID playerId()` | Minecraft player UUID |
| `String name()` | human-readable name of this entry |
| `String role()` | role governing delegated access |
| `BigDecimal salary()` | employee compensation in dollars |
| `boolean online()` | whether the player is connected |
| `boolean safeAccess()` | whether the employee has protected safe access |

| Public signature | Contract |
| --- | --- |
| `ApiBankEmployeeSnapshot(UUID playerId, String name, String role, BigDecimal salary, boolean online, boolean safeAccess)` | Creates the bank employee snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBankManagementSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiBankManagementSnapshot`

Point-in-time view of bank management data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `String name()` | human-readable name of this entry |
| `UUID ownerId()` | UUID of the owner |
| `boolean centralBank()` | whether this bank is the server's central institution |
| `String status()` | current lifecycle or operation state |
| `int accountCount()` | number of accounts in this snapshot's scope |
| `BigDecimal totalDeposits()` | aggregate customer deposits in dollars |
| `BigDecimal reserve()` | reported bank reserves in dollars |
| `BigDecimal minimumRequiredReserve()` | required reserve in dollars at snapshot time |
| `BigDecimal reserveRatio()` | actual reserves divided by deposits, or one if deposits are nonpositive |
| `BigDecimal outstandingLoans()` | outstanding loan balance in dollars |
| `BigDecimal maxLendableAmount()` | lending capacity reported by the bank in dollars |
| `double interestRate()` | bank's configured interest rate |
| `int premiseCount()` | number of premises registered with the bank |
| `int safeAreaCount()` | number of claimed safe areas |
| `int vaultCount()` | total vaults including incomplete setups |
| `int readyVaultCount()` | number of vaults that meet setup requirements |
| `int employeeCount()` | number of registered employees |
| `int tellerCount()` | number of teller records |
| `boolean underAttack()` | whether a heist is currently active at the bank |

| Public signature | Contract |
| --- | --- |
| `ApiBankManagementSnapshot(UUID bankId, String name, UUID ownerId, boolean centralBank, String status, int accountCount, BigDecimal totalDeposits, BigDecimal reserve, BigDecimal minimumRequiredReserve, BigDecimal reserveRatio, BigDecimal outstandingLoans, BigDecimal maxLendableAmount, double interestRate, int premiseCount, int safeAreaCount, int vaultCount, int readyVaultCount, int employeeCount, int tellerCount, boolean underAttack)` | Creates the bank management snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBankPremiseSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiBankPremiseSnapshot`

Point-in-time view of bank premise data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `String premiseId()` | identifier scoped to the selected bank |
| `String mode()` | selected operating mode |
| `ApiBlockBounds bounds()` | inclusive limits of the claimed region |
| `ApiBlockPosition exit()` | designated exit position |
| `float exitYaw()` | facing at the exit in degrees |
| `int safeAreaCount()` | number of claimed safe areas |
| `int vaultCount()` | total vaults including incomplete setups |
| `int readyVaultCount()` | number of vaults that meet setup requirements |

| Public signature | Contract |
| --- | --- |
| `ApiBankPremiseSnapshot(UUID bankId, String premiseId, String mode, ApiBlockBounds bounds, ApiBlockPosition exit, float exitYaw, int safeAreaCount, int vaultCount, int readyVaultCount)` | Creates the bank premise snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBankStaffingSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiBankStaffingSnapshot`

Point-in-time view of bank staffing data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `List<ApiBankEmployeeSnapshot> employees()` | staff and their current access state |
| `List<ApiBankTellerSnapshot> tellers()` | registered teller entities |

| Public signature | Contract |
| --- | --- |
| `ApiBankStaffingSnapshot(UUID bankId, List<ApiBankEmployeeSnapshot> employees, List<ApiBankTellerSnapshot> tellers)` | Creates the bank staffing snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiBankTellerSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiBankTellerSnapshot`

Point-in-time view of bank teller data.

| Accessor | Meaning |
| --- | --- |
| `UUID entityId()` | Minecraft entity UUID of the teller |
| `String name()` | human-readable name of this entry |
| `int variant()` | teller appearance identifier |
| `ApiBlockPosition position()` | dimension and block coordinates |
| `boolean active()` | whether this entry is currently active |
| `boolean bound()` | whether this teller is associated with its bank |

| Public signature | Contract |
| --- | --- |
| `ApiBankTellerSnapshot(UUID entityId, String name, int variant, ApiBlockPosition position, boolean active, boolean bound)` | Creates the bank teller snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## ApiSafeDepositSetupSnapshot

`record net.austizz.ultimatebankingsystem.api.bank.ApiSafeDepositSetupSnapshot`

Point-in-time view of safe deposit setup data.

| Accessor | Meaning |
| --- | --- |
| `UUID bankId()` | UUID of the issuing bank |
| `int schemaVersion()` | version of the setup snapshot format |
| `boolean enabled()` | whether setup requirements are satisfied |
| `int premiseCount()` | number of premises registered with the bank |
| `int safeAreaCount()` | number of claimed safe areas |
| `int vaultCount()` | total vaults including incomplete setups |
| `int readyVaultCount()` | number of vaults that meet setup requirements |
| `List<String> missingRequirements()` | blockers preventing vault readiness |
| `List<ApiBankPremiseSnapshot> premises()` | setup details grouped by premise |

| Public signature | Contract |
| --- | --- |
| `ApiSafeDepositSetupSnapshot(UUID bankId, int schemaVersion, boolean enabled, int premiseCount, int safeAreaCount, int vaultCount, int readyVaultCount, List<String> missingRequirements, List<ApiBankPremiseSnapshot> premises)` | Creates the safe deposit setup snapshot from the supplied values. |
| `String toString()` | Formats a diagnostic representation. May include private data. |
| `int hashCode()` | Computes the hash from the record components. |
| `boolean equals(Object o)` | Tests equality by record type and component values. |

## UltimateBankManagementApi

`interface net.austizz.ultimatebankingsystem.api.bank.UltimateBankManagementApi`

Bank ownership, staffing and vault management. A read does not grant permission to mutate.

| Public signature | Contract |
| --- | --- |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiBankManagementSnapshot> getBanks()` | Lists bank management summaries including staffing and vault counts. |
| `Optional<ApiBankManagementSnapshot> getBank(UUID bankId)` | Looks up a detailed management snapshot by bank UUID.<br>`bankId` — UUID of the issuing bank<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiBankManagementSnapshot> findBank(String nameOrId)` | Resolves a bank name or UUID to a management snapshot.<br>`nameOrId` — display name or UUID string to resolve<br>Returns the matching value, or empty when unavailable. |
| `List<ApiBankManagementSnapshot> getOwnedBanks(UUID playerId)` | Lists banks owned by the player.<br>`playerId` — Minecraft player UUID |
| `List<ApiBankManagementSnapshot> getAccessibleBanks(UUID playerId)` | Lists banks the player can access, including delegated access.<br>`playerId` — Minecraft player UUID |
| `boolean playerOwnsBank(UUID playerId, UUID bankId)` | Checks direct ownership of the specified bank. Delegated access is separate.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerOwnsAnyBank(UUID playerId)` | Checks whether this player owns at least one bank.<br>`playerId` — Minecraft player UUID |
| `boolean playerCanAccessBank(UUID playerId, UUID bankId)` | Checks the player's bank access independently of ownership.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerCanManageSafeArea(UUID playerId, UUID bankId)` | Checks authorization to manage safe-area claims.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerCanAccessProtectedSafeArea(UUID playerId, UUID bankId)` | Checks permission to enter protected safe areas.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean isBankUnderAttack(UUID bankId)` | Tests whether the bank is currently targeted by an active heist.<br>`bankId` — UUID of the issuing bank |
| `ApiBankStaffingSnapshot getStaffing(UUID bankId)` | Reads employees, safe permissions and registered tellers for a bank.<br>`bankId` — UUID of the issuing bank |
| `ApiSafeDepositSetupSnapshot getSafeDepositSetup(UUID bankId)` | Reads vault readiness by premise. Present missing requirements before offering rentals.<br>`bankId` — UUID of the issuing bank |
| `ApiManagementResult setEmployeeSafeAccess(UUID actorId, UUID bankId, UUID employeeId, boolean allowed)` | Changes an employee's safe permission after validating the acting player.<br>`actorId` — UUID of the authenticated player making the change<br>`bankId` — UUID of the issuing bank<br>`employeeId` — UUID of the employee receiving the permission change<br>`allowed` — whether the requested access is granted<br>Returns success and an explanatory message. |
| `ApiManagementResult setInterestRate(UUID actorId, UUID bankId, double annualPercent)` | Requests a change to the annual bank interest percentage. Inspect the management result for permission or range failures.<br>`actorId` — UUID of the authenticated player making the change<br>`bankId` — UUID of the issuing bank<br>`annualPercent` — annual percentage in percentage points<br>Returns success and an explanatory message. |

## UltimateBankManagementApiImpl

`class net.austizz.ultimatebankingsystem.api.bank.UltimateBankManagementApiImpl`

UBS implementation of `UltimateBankManagementApi`. Obtain the shared service from UltimateBankingApiProvider.

| Public signature | Contract |
| --- | --- |
| `UltimateBankManagementApiImpl()` | Constructs a service instance. Use the shared provider in addons. |
| `boolean isAvailable()` | Checks whether the module can reach the current server data. Recheck after a world change. |
| `List<ApiBankManagementSnapshot> getBanks()` | Lists bank management summaries including staffing and vault counts. |
| `Optional<ApiBankManagementSnapshot> getBank(UUID bankId)` | Looks up a detailed management snapshot by bank UUID.<br>`bankId` — UUID of the issuing bank<br>Returns the matching value, or empty when unavailable. |
| `Optional<ApiBankManagementSnapshot> findBank(String nameOrId)` | Resolves a bank name or UUID to a management snapshot.<br>`nameOrId` — display name or UUID string to resolve<br>Returns the matching value, or empty when unavailable. |
| `List<ApiBankManagementSnapshot> getOwnedBanks(UUID playerId)` | Lists banks owned by the player.<br>`playerId` — Minecraft player UUID |
| `List<ApiBankManagementSnapshot> getAccessibleBanks(UUID playerId)` | Lists banks the player can access, including delegated access.<br>`playerId` — Minecraft player UUID |
| `boolean playerOwnsBank(UUID playerId, UUID bankId)` | Checks direct ownership of the specified bank. Delegated access is separate.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerOwnsAnyBank(UUID playerId)` | Checks whether this player owns at least one bank.<br>`playerId` — Minecraft player UUID |
| `boolean playerCanAccessBank(UUID playerId, UUID bankId)` | Checks the player's bank access independently of ownership.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerCanManageSafeArea(UUID playerId, UUID bankId)` | Checks authorization to manage safe-area claims.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean playerCanAccessProtectedSafeArea(UUID playerId, UUID bankId)` | Checks permission to enter protected safe areas.<br>`playerId` — Minecraft player UUID<br>`bankId` — UUID of the issuing bank |
| `boolean isBankUnderAttack(UUID bankId)` | Tests whether the bank is currently targeted by an active heist.<br>`bankId` — UUID of the issuing bank |
| `ApiBankStaffingSnapshot getStaffing(UUID bankId)` | Reads employees, safe permissions and registered tellers for a bank.<br>`bankId` — UUID of the issuing bank |
| `ApiSafeDepositSetupSnapshot getSafeDepositSetup(UUID bankId)` | Reads vault readiness by premise. Present missing requirements before offering rentals.<br>`bankId` — UUID of the issuing bank |
| `ApiManagementResult setEmployeeSafeAccess(UUID actorId, UUID bankId, UUID employeeId, boolean allowed)` | Changes an employee's safe permission after validating the acting player.<br>`actorId` — UUID of the authenticated player making the change<br>`bankId` — UUID of the issuing bank<br>`employeeId` — UUID of the employee receiving the permission change<br>`allowed` — whether the requested access is granted<br>Returns success and an explanatory message. |
| `ApiManagementResult setInterestRate(UUID actorId, UUID bankId, double annualPercent)` | Requests a change to the annual bank interest percentage. Inspect the management result for permission or range failures.<br>`actorId` — UUID of the authenticated player making the change<br>`bankId` — UUID of the issuing bank<br>`annualPercent` — annual percentage in percentage points<br>Returns success and an explanatory message. |
