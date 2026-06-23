# NetworkManagementApp — Codebase Guide

## Origin
Built via vibe-coding with Claude from the spec document:
**`C:\Users\Rajat.Agarwal\Truminds\POCs\WebTOMobilePOC\WithoutFigma\Document\Mobile_Native_Application_Android_Flow_Spec_v2.md`**

This spec is the **single source of truth** for all design decisions. It is self-contained — every color token resolves to a primitive hex value in §2.0, no external DLS lookup needed. Always cross-reference the spec before changing design tokens, colors, or component behavior.

## What it is
A **Network Management Android app** (POC) by Truminds. It's a "Web to Mobile" proof-of-concept demonstrating a network monitoring dashboard on mobile, built entirely with Jetpack Compose.

---

## Module Architecture (Multi-module Gradle)

```
:app                   — MainActivity, entry point
:designsystem          — Design tokens (colors, typography, spacing, shapes, elevation, icons)
:components            — Reusable UI components (atoms → molecules → organisms)
:feature-home          — Home screen + ViewModel
:feature-venue         — Venue screen + ViewModel
:feature-notifications — Notifications screen + ViewModel
:navigation            — NavGraph + route constants
```

---

## Design System (`:designsystem`)

Custom token layer **independent of Material 3** — uses a `CompositionLocal` (`LocalAppColors`) because M3's `ColorScheme` has no slots for semantic roles like `severityCritical`, `statusOnline`, chart colors, etc.

| File | Purpose |
|---|---|
| `AppColors.kt` | Semantic color roles: `primary`, `surface`, `background`, `textHeading`, `textBody`, `textSecondary`, `textMuted`, `borderDivider`, `severityCritical/Major/Minor`, `statusOnline/Offline/Issues` |
| `AppTypography.kt` | Type scale: `titleMd`, `bodyMd`, `labelLg`, etc. Accessed via `AppType.*` |
| `AppSpacing.kt` | Spacing scale `s1`–`s6` (e.g. `s4` = 16dp) |
| `AppShapes.kt` | Corner radii (`md`, etc.) |
| `AppElevation.kt` | Elevation levels (`level1`, etc.) |
| `AppLayout.kt` | Layout constants: `topBarHeight = 72dp`, `bottomNavHeight = 64dp`, `touchTargetMin` |
| `AppTheme.kt` | Entry point — wraps `MaterialTheme` + provides `LocalAppColors`. Access colors via `AppTheme.colors.*` |
| `IconTokens.kt` | Centralized icon references (all `ImageVector` icons in one place) |

> **Rule:** Never use `MaterialTheme.colorScheme.*` for colors — always use `AppTheme.colors.*`.

---

## Component Library (`:components`) — Atomic Design

### Atoms
- `AppIcon` — wrapper around `Icon` with tint/size
- `Avatar` — circular initials avatar
- `UnreadDot` — 8dp red dot indicator
- `AppDivider` — styled `HorizontalDivider`

### Molecules
- `AppSearchBar` — search input with placeholder
- `FilterTabRow` / `FilterTabItem` — horizontal scrollable tab chips (supports optional leading icon)
- `StatusBadge` — factory composables: `SeverityCriticalBadge()`, `SeverityMajorBadge()`, `SeverityMinorBadge()`, `TicketResolvedBadge()`, `StatusOnlineBadge()`, `StatusIssuesBadge()`, `StatusOfflineBadge()`

### Organisms
- `AppTopBar` — slot-based top bar; use named factories in screen code:
  - `HomeTopBar` — logo icon + "Home" title + bell/avatar
  - `VenueTopBar` — "Venue" title + bell/avatar
  - `NotificationsTopBar` — back arrow + "Notifications" title + settings gear
- `AppBottomNav` — bottom navigation bar (5 tabs: Home/Venue/Infra/Network/More)
- `KpiCard` — metric card with label, value, badge icon slot, optional trend
- `AlarmEntryCard` — **single parameterized card** for all three alarm variants (Home/Notifications/Historical). Differs by `idPrefix`, `metadata` count, `showUnreadDot`
- `AppFab` — floating action button
- `VenueTreeRow` — `OrgSectionHeader`, `VenueRow` (expandable), `SubvenueRow`; `venueOrganisationBlock` is a `LazyListScope` extension

### Data Models (`:components/model`)
- `MetadataItem(icon, label)` — icon+label pair for alarm card metadata row
- `NavItem` — bottom nav item model
- `TrendData(percentage, isPositive)` — trend indicator for KPI cards
- `VenueTreeItem` / `OrganisationItem` / `VenueItem` / `SubvenueItem` / `VenueStatus`

---

## Feature Screens

### Home (`feature-home`)
**Layout:** `HomeTopBar` → scrollable `LazyColumn` (KPI row + Active Alarms section + Venues with Alarms section) → `AppBottomNav`

- **KPI row** — `LazyRow` of 4 `KpiCard`s with intentional horizontal overflow (4th card peeks)
- **Active Alarms section** — search bar + `FilterTabRow` (All/Critical/Major/Minor with live counts) + `AlarmEntryCard` list, all in a single bordered container
- **Venues with Active Alarms** — date range `FilterTabRow` + **placeholder `Box`** where the trend chart will go (Canvas implementation deferred)
- **Filtering** — computed as derived properties on `HomeUiState` (no ViewModel function needed)

**Key types:** `HomeSeverityFilter`, `DateRangeFilter`, `KpiIconRole`, `KpiItem`, `HomeAlarmEntry`, `HomeUiState`, `HomeViewModel`

---

### Venue (`feature-venue`)
**Layout:** `VenueTopBar` → `LazyColumn` (search + status filter + venue tree) → `AppBottomNav` + `AppFab` overlay

- **Status filter** — `FilterTabRow` with All/Issues/Online/Offline (last 3 have leading icons)
- **Venue tree** — 3-level hierarchy: Organisation (header) → Venue (expandable row) → Sub-venue (navigates to detail)
  - Expand/collapse is **inline accordion**, not push navigation — even though Figma shows chevrons suggesting push. Written spec wins.
  - Tree rendered as a **flat `LazyColumn`** via `venueOrganisationBlock` extension, not recursive composables
  - Animated expand/collapse via `AnimatedVisibility(expandVertically + fadeIn/fadeOut)`
  - `expandedVenueIds: Set<String>` lives in `VenueViewModel` as `StateFlow`
- **FAB** — floats above bottom nav with `AppLayout.bottomNavHeight + AppSpacing.s4` bottom padding

**Key types:** `VenueStatusFilter`, `VenueUiState`, `VenueViewModel`, `OrganisationItem`, `VenueItem`, `SubvenueItem`, `VenueStatus`

---

### Notifications (`feature-notifications`)
**Reached via:** bell icon (push navigation) — **NOT a bottom-nav tab**

**Layout:** `NotificationsTopBar` → `TabRow` (Actionables / Historical) → tab content

- **Actionables tab** — search bar + severity `FilterTabRow` with live counts + `AlarmEntryCard` list
- **Historical tab** — search bar only (no filter tabs — confirmed intentional) + resolved `AlarmEntryCard` list; `showUnreadDot` is always `false`

**Key types:** `NotificationsTab`, `SeverityFilter`, `NotificationEntry`, `NotificationsUiState`, `NotificationsViewModel`

---

## Navigation (`:navigation`)

```kotlin
object Routes {
    const val HOME          = "home"
    const val VENUE         = "venue"
    const val NOTIFICATIONS = "notifications"
    const val AFFECTED_ENTITY   = "affected_entity/{alarmId}"    // stub
    const val SUBVENUE_DETAIL   = "subvenue_detail/{subvenueId}" // stub
}
```

- Start destination: `Routes.HOME`
- Bottom-nav tab switching uses `popUpTo(HOME) { saveState = true }` + `launchSingleTop = true` + `restoreState = true`
- `Routes.AFFECTED_ENTITY` and `Routes.SUBVENUE_DETAIL` are **stub screens** — not yet designed

---

## Architectural Patterns

| Pattern | Detail |
|---|---|
| State management | `ViewModel` + `MutableStateFlow<UiState>` → `collectAsState()` in Composable |
| Data flow | Unidirectional: ViewModel emits state, screen renders, events go back to ViewModel |
| Slot-based composables | `AppTopBar`, `AlarmEntryCard`, `KpiCard` use `@Composable` lambda slots to avoid per-variant subclasses |
| No DI | No Hilt/Dagger — `viewModel()` factory used directly (POC simplicity) |
| No repository layer | All data is mock/hardcoded in ViewModels — replace with real repo calls in production |
| Flat lazy lists | Venue tree is a flat `LazyColumn` via `LazyListScope` extensions, not recursive composables |

---

## Spec Reference — Key Design Decisions

These are spec-level decisions that are easy to get wrong. The full spec (path above) is authoritative.

### Resolved token conflicts (spec §2.7 — do not revert to Figma originals)
| Token | **Use this** | Figma original | Why |
|---|---|---|---|
| `severityMajor` / `statusIssues` | `#B15A00` | `#f57c00` | Figma value fails WCAG AA (too light) |
| `severityMinor` | `#9F6405` | `#f9a825` | Same AA failure |
| `statusOffline` | `#707275` | `#9e9e9e` | `#9e9e9e` is only 2.4:1 contrast — clear failure |
| `statusOnline` / `ticketResolved` | `#338137` | `#388e3c` | Near-duplicate, DLS token wins |
| `borderDivider` | `#E1E3E6` | `#cbd5e0` | Near-duplicate, DLS token wins |

### Primitive color values (spec §2.0)
| Semantic role | Hex | AppColors field |
|---|---|---|
| primary | `#3669CF` | `primary` |
| primary pressed | `#2E5AB8` | — |
| background | `#F5F7FA` | `background` |
| surface | `#FFFFFF` | `surface` |
| textHeading | `#1A1C1E` | `textHeading` |
| textBody | `#2E3133` | `textBody` |
| textSecondary | `#5C5F62` | `textSecondary` |
| textMuted | `#707275` | `textMuted` |
| borderDivider | `#E1E3E6` | `borderDivider` |
| severityCritical | `#D32F2F` | `severityCritical` |
| severityMajor | `#B15A00` | `severityMajor` |
| severityMinor | `#9F6405` | `severityMinor` |
| statusOnline | `#338137` | `statusOnline` |
| statusOffline | `#707275` | `statusOffline` |
| statusIssues | `#B15A00` | `statusIssues` |
| ticketResolved | `#338137` | — |
| chart-1 | `#3669CF` | — |
| chart-2 | `#E69F00` | — |

### Typography (spec §2.1) — Font: Plus Jakarta Sans
| Token | Weight / Size / Line-height | `AppType.*` field |
|---|---|---|
| `--font-headline-sm` | SemiBold 600 · 24sp / 32sp | `headlineSm` |
| `--font-title-md` | SemiBold 600 · 16sp / 24sp | `titleMd` |
| `--font-title-lg` | SemiBold 600 · 22sp / 28sp | `titleLg` (KPI values — **not Bold**, see spec §2.1) |
| `--font-body-md` | Regular 400 · 14sp / 20sp | `bodyMd` |
| `--font-label-lg` | Medium 500 · 14sp / 20sp | `labelLg` |
| `--font-label-md` | Medium 500 · 12sp / 16sp | `labelMd` |

> KPI values must use **SemiBold (600)**, not Bold (700). Figma used Bold but the DLS explicitly bans it.

### Spacing (spec §2.6)
`s1`=4dp · `s2`=8dp · `s3`=12dp · `s4`=16dp · `s6`=24dp

### Layout constants (spec §2.6)
- Top bar height: **72dp** (Figma value kept — DLS says 64dp but no accessibility issue)
- Bottom nav height: **64dp** (Figma wins over DLS's 80dp — explicit product decision)
- FAB size: 56dp, corner radius: **`--radius-lg` = 16dp** (Handbook spec, not M3 default)
- FAB offset from edges: 16dp
- Touch target min: 48dp (bottom nav icons are 40dp — consciously deferred gap)

### Icon library (spec §2.8)
**Material Symbols Rounded** throughout. Fill 0 = default; Fill 1 = active bottom-nav item only.

### Conscious deviations / deferred items from spec (spec §6)
1. **Pinch-to-zoom chart** — interaction specified but Canvas chart not built (placeholder Box)
2. **Bottom-nav touch targets** — 40dp tap frame, below 48dp WCAG 2.5.8 minimum (deferred by product)
3. **Notifications navigation model** — unresolved in spec (§4.8); implemented as bell-icon push destination
4. **`AffectedEntity` screen** — undefined in spec, implemented as stub
5. **`SubvenueDetail` screen** — undefined in spec, implemented as stub
6. **Gesture accessibility** — pinch-zoom and tree-expand have no keyboard/screen-reader fallback (deferred)

### Spec sections to re-read for specific work
- Adding/changing a **color**: §2.0 (primitives) + §2.2–2.5 (semantic) + §2.7 (conflict method)
- Changing **component behavior**: §5 (component specs) + §4 (interaction spec)
- Adding a **new screen**: §3 + §6 (known gaps define what's next)
- Changing the **chart**: §3.1 item 9 + §4.3 (pinch-zoom) + §2.0 chart-1/chart-2 colors

---

## What's Not Yet Built (Known Gaps)

- **TrendChart** — placeholder `Box` in Home screen; Canvas implementation deferred
- **AffectedEntity screen** — stub destination (`Routes.AFFECTED_ENTITY`)
- **SubvenueDetail screen** — stub destination (`Routes.SUBVENUE_DETAIL`)
- **Infra / Network / More tabs** — bottom nav items exist but have no routes/screens
- **Notifications settings** — `onSettingsClick` is a no-op TODO
- **Real data layer** — no network calls, no database; all ViewModels use hardcoded mock data
