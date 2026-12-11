# Configure the economy and calendar

Open the generated common configuration for server policy. Check the transaction, withdrawal, loan, job and shop sections before changing an individual bank. A bank may also apply product or account limits.
 
**AccountTransactionLogLimit** sets the retained transaction count per account. The default is 10,000. Review the impact on older history before reducing it. Keep the world data and ledger history files together when copying a server.

Set **BankTimeZone** before the first calendar-enabled start. Confirm the world zone and next reset with `/ubs time`. Shop schedules use the server's schedule time and offer a client-local display. [Banking calendar](Banking-Calendar.md) · [Upgrade procedure](Migration-Guide.md).

## Core Limits

- `TransactionsPerMinute`
- `AccountTransactionLogLimit` (default `10000`, range `1..50000`)
- `DefaultATMWithdrawalLimit`
- `DailyWithdrawalLimit`
- `GlobalMaxSingleTransaction` (also caps handheld terminal max save value; default `50000`)
- `GlobalMaxDailyPlayerVolume`
- `GlobalMaxDailyBankVolume`
- `DailyWithdrawalLimitChecking`
- `DailyWithdrawalLimitSaving`
- `DailyWithdrawalLimitMoneyMarket`
- `DailyWithdrawalLimitCertificate`
- `PaymentTerminalFeedbackTicks` (legacy key, terminal feedback lock is currently fixed to 2 seconds)

## Scheduling

- `AutoSaveIntervalMinutes`
- `BankTimeZone` chooses the initial IANA time zone, such as `Europe/Amsterdam`. A blank value uses the host zone. Each world saves its choice when its banking data is created or upgraded.
- `LoanIntervalHours` and `LoanGraceHours` both default to 24 for new personal loans. A failed debit starts grace. One successful collection schedules the following installment from the collection time.
- `BankLicenseIntervalDays` defaults to 365 and `BankTaxIntervalDays` to 1. A previously saved renewal deadline is honored first.
- `JobRotationHours` defaults to 6. Job allowances reset at server midnight. `JobDailyCapMultiplier` defaults to 4 times the configured base caps.
- Savings accrue monthly and money-market accounts daily. The first period starts at account creation or upgrade and pays proportionally at the next boundary.
- The old tick settings remain readable for legacy terms and migration. `LoanWarningBeforeDueTicks` applies to legacy borrowings.

### Upgrading an existing world

Before opening a live world on the new version, keep a stopped-server world and configuration backup. UBS also copies existing bank data, job data and the common config, when present, into `<world>/ubs-migrations/calendar-v1/<backup ID>/` before opening the old bank save. Keep the full backup for downgrades, including matching mod versions.

Existing personal and bank loans retain their installment amounts and uptime deadlines. Existing certificates retain their original maturity rule. An existing recurring safe-box assignment keeps its remaining paid time. An elapsed legacy rental starts a new paid period at upgrade. An outage produces at most one rent or scheduled transfer when the server returns. Failed rent collection starts the assignment’s grace period.

Use `/ubs time` to see the calendar, zone and next reset. Operators can use `/ubs time report` to count accounts, legacy and calendar loans, unsettled legacy certificates and recurring rentals.

## Monetary Policy and Rates

- `ServerInterestRate`
- `FederalFundsRate`
- `MinFederalFundsRate`
- `MaxFederalFundsRate`
- `SavingsRateFloorMultiplier`
- `SavingsRateCeilingMultiplier`
- `MoneyMarketRateMultiplier`
- `AllowBankCustomInterestRate`
- `MinCustomBankInterestRate`
- `MaxCustomBankInterestRate`

## Bank Stability and Liquidity

- `BankMinReserveRatio`
- `BankReserveGraceTicks`
- `WithdrawalQueueExpiryTicks`

Customer transfers settle against available reserves. The former daily transfer quota and automatic transfer-volume lockdown settings are retained for configuration compatibility: `BankDailyLiquidityRatio`, `BankRunWindowTicks`, `BankRunThresholdRatio`, and `BankRunLockdownTicks`.

## Player Bank Creation Controls

- `PlayerBanksEnabled`
- `PlayerBanksRequireAdminApproval`
- `PlayerBanksMinBalance`
- `PlayerBanksMinPlaytimeHours`
- `PlayerBanksCreationFee`
- `PlayerBanksMaxPerPlayer`
- `PlayerBanksNameMaxLength`
- `PlayerBanksCreationCooldownHours`
- `BankCharterFee`
- `BankAnnualLicenseFee`

## Loan and Credit Controls

- `LoanAutoApproveThreshold`
- `LoanAutoApproveMinCredit`
- `LoanBaseInterestRate`
- `LoanMinInterestRate`
- `LoanMaxInterestRate`
- `LoanTermPayments`
- `CreditScoreDefault`
- `CreditScoreOnTimeBoost`
- `CreditScoreMissedPenalty`
- `CreditScoreDefaultPenalty`

## Pickpocket

- `PickpocketEnabled`
- `PickpocketDurationTicks`
- `PickpocketCooldownTicks`

## World Cash Economy

- `ChestCashLootEnabled`
- `ChestCashLootChancePercent`
- `MobCashDropsEnabled`
- `MobCashDropsPlayerKillOnly`
- `MobCashDropHealthWeight`
- `MobCashDropAttackWeight`
- `MobCashDropArmorWeight`
- `MobCashDropVariancePercent`
- `MobCashDropMinCents`
- `MobCashDropMaxCents`
- `DeathCashDropEnabled`
- `DeathCashDropPercent`
- `DeathCashDropApplyWithKeepInventory`
- `DeathCashDropDespawnTicks`
- `DeathCashDropLabelRefreshTicks`

## Shop and Retail

- `OpenMarketHistoryLimit`
- `ClearingLedgerLimit`
- `ShopLevelingEnabled`
- `ShopLevelScaleClaimCapacity`
- `ShopLevelScaleStockroomCapacity`
- `ShopLevelScaleDisplayLimit`
- `ShopLevelScaleCashierLimit`
- `ShopLevelScaleDeliveryPalletLimit`
- `ShopStockroomBaseCapacityBlocks`
- `ShopStockroomCapacityPerLevelBlocks`
- `ShopStockroomMaxCapacityBlocks`
- `ShopDisplayBaseLimit`
- `ShopDisplayLimitPerLevel`
- `ShopDisplayMaxLimit`
- `ShopMaxCashierSpawnEggsPerShop`
- `ShopMaxAssignedOrderPalletsPerShop`
- `ShopMaxActiveCourierOrders`
- `ShopCashierLowBagThreshold`
- `ShopWebshopMaxActiveOrders`
- `ShopWebshopDefaultEtaSeconds`
- `ShopWebshopRetryDelaySeconds`
- `ShopWebshopMaxRetryAttempts`
- `ShopWebshopCancelFeePercent`
- `ShopWebshopExpediteSurchargePercent`
- `ShopWebshopExpediteEtaSeconds`
- `ShopTypeConversionFeeDollars`
- `ShopTypeConversionCooldownHours`
- `ShopFranchiseBrandOwnerUnlockLevel`
- `ShopFranchiseBaseLicenseCapacity`
- `ShopFranchiseLicenseCapacityPer10Levels`
- `ShopFranchiseMaxLicenseCapacity`
- `ShopFranchiseDefaultUpfrontFeeDollars`
- `ShopFranchiseDefaultRoyaltyPercent`
- `ShopFranchiseDefaultMarketingPercent`
- `ShopFranchiseNoncompliancePenaltyPercent`
- `ShopCorporateFirstExtraBranchLevel`
- `ShopCorporateBranchLevelStep`
- `ShopCorporateMaxBranches`
- `ShopCorporateOverheadPercent`

Webshop-related keys control active order limits, ETA/retry behavior, cancel fees, and expedite surcharges. Shop type/franchise/corporate keys control reclassification cost, franchise offer capacity/defaults, noncompliance penalties, and corporate branch scaling.

## Account Storage and CDs

- `SafeBoxSlotsChecking`
- `SafeBoxSlotsSaving`
- `SafeBoxSlotsMoneyMarket`
- `SafeBoxSlotsCertificate`
- `CDShortTermDays`, `CDMediumTermDays`, `CDLongTermDays` default to 3, 6 and 12 real days for new certificates. The old tick settings still determine interest on legacy certificates.
- `CDShortRate`
- `CDMediumRate`
- `CDLongRate`
- `CDEarlyPenaltyFactorShort`
- `CDEarlyPenaltyFactorMedium`
- `CDEarlyPenaltyFactorLong`

## Legacy Heist Keys

- `HeistDurationTicks`
- `HeistMinPlayers`
- `HeistSuccessChance`
- `HeistPayoutRatio`
- `HeistCooldownTicks`

These keys are retained for config compatibility. The physical UBS 2.0 heist loop uses its server-authoritative planning/session constants; integrations should read effective values through `UltimateHeistApi` rather than assume these legacy values control every phase.

## Smartphone

- `PhoneAccessMode`

Values:

- `OWNER_LOCKED`: the first owner is required to use the phone
- `OPEN_ACCESS`: the current holder may use it

## Claim Visibility

- `ClaimOutlinesShowAllPlayers` (default `false`)

When false, players see only claims owned by them. Collision checks still include every bank/shop owner and deny overlaps. When true, the tactical claim renderer can show nearby claims from other owners.

## Display

- `CurrencySymbol`
- `CurrencyName`
- `HudEnabledByDefault`
- `HudCorner` (`TOP_LEFT`, `TOP_RIGHT`, `MIDDLE_LEFT`, `MIDDLE_RIGHT`, `BOTTOM_LEFT`, or `BOTTOM_RIGHT`)
- `HudTextColor` (packed RGB amount/accent color)

The balance HUD identifies the monitored bank and account type, condenses to an amount-only card on small GUI
dimensions, and briefly marks credits or debits when a synchronized balance changes. Top-right cards automatically
move below active UBS notifications instead of overlapping them.

Players can override the default persistently with
`/account hud move <top-right|top-left|middle-right|middle-left|bottom-right|bottom-left>`. This changes only the
balance HUD; notification and alert placement is unaffected.
