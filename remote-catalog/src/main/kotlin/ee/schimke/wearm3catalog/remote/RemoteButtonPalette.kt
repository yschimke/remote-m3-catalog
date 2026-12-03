@file:Suppress("RestrictedApiAndroidX")

package ee.schimke.wearm3catalog.remote

import androidx.compose.remote.creation.compose.state.RemoteColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.remote.material3.RemoteButtonColors
import androidx.wear.compose.remote.material3.RemoteButtonDefaults
import androidx.wear.compose.remote.material3.RemoteMaterialTheme

// THE BUTTON PALETTE — the kit's four emphases, named by the library.
//
// `remote-material3` 1.0.0-alpha10 published only the generic `buttonColors()`, so this sheet used
// to
// transcribe three theme-role pairs through it. Since then (shipped by alpha17) the library has
// grown `filledTonalButtonColors()`, `filledVariantButtonColors()` and
// `outlinedButtonColors()` — the same three `RemoteIconButtonDefaults` grew for the icon-button
// family, which this sheet has been calling since `RemoteIconButtonPalette.kt` split. The plain
// button family was simply never moved across with it.
//
// THE ENABLED COLOURS ARE UNCHANGED. `filled` is `primary` / `onPrimary`, `filledVariant` is
// `primaryContainer` / `onPrimaryContainer`, `tonal` is `surfaceContainer` / `onSurface`,
// `outlined` is transparent over `onSurface` — the pairs the old transcription named. So every
// `Icon=No, Disabled=No` base cell renders as it did, and a difference in one of them would be a
// regression rather than the point.
//
// THE OTHER SIX COLOURS ARE THE POINT, and they are what the transcription could not reach:
//
//   * `disabledContainerColor` / `disabledContentColor`. Written out through
//     `buttonColors(containerColor = …, contentColor = …)` these stay at the FILLED style's
//     defaults, so the disabled cell of every non-filled style was the disabled filled button to
//     the byte. `RemoteRenderTest.knownDuplicate` recorded that for `CompactRemoteButton` as
//     though it were a fact about the library; it was a fact about the call site.
//   * `secondaryContentColor`. Every `Icon=Yes` cell in the kit's `Button` set draws
//     `Secondary label` under the primary one, and the generic factory colours it for a `primary`
//     container. On the outlined style — no container at all — that put a dark subtitle on
//     transparency, which is what
//     [#323](https://github.com/yschimke/wear-m3-catalog/issues/323) reported and what these
//     factories fix.
//
// So the `disabled` and `icon*` cells of `Button/Tonal`, `/FilledVariant`, `/Outlined` and
// `Button/Compact` draw from the library's factories, which move them towards their kit nodes.

/** The kit's `Filled` emphasis, and the library's own default. */
@Composable
internal fun remoteFilledButtonColors(): RemoteButtonColors = RemoteButtonDefaults.buttonColors()

/** The kit's `Filled Variant` emphasis — the higher-chroma container pair. */
@Composable
internal fun remoteFilledVariantButtonColors(): RemoteButtonColors =
  RemoteButtonDefaults.filledVariantButtonColors()

/** The kit's `Tonal` emphasis: the muted surface container. */
@Composable
internal fun remoteTonalButtonColors(): RemoteButtonColors =
  // The library's factory draws this emphasis's icon in `onSurface`; Wear's
  // `FilledTonalButtonTokens.IconColor` is `primary`
  // ([#673](https://github.com/yschimke/wear-m3-catalog/issues/673)).
  RemoteButtonDefaults.filledTonalButtonColors()
    .copy(iconColor = RemoteMaterialTheme.colorScheme.primary)

/**
 * The kit's `Child (No background)` column — a label on whatever is behind it.
 *
 * The ONE function this file does not delegate, and deliberately hand-written: the library grew
 * `filledTonalButtonColors`, `filledVariantButtonColors` and `outlinedButtonColors` and no child
 * factory, so there is nothing to call. Wear builds `childButtonColors()` from exactly these four,
 * which is what makes the transcription safe.
 */
@Composable
internal fun remoteChildButtonColors(): RemoteButtonColors =
  RemoteButtonDefaults.buttonColors(
    containerColor = RemoteColor(Color.Transparent),
    contentColor = RemoteMaterialTheme.colorScheme.onSurface,
    secondaryContentColor = RemoteMaterialTheme.colorScheme.onSurfaceVariant,
    iconColor = RemoteMaterialTheme.colorScheme.primary,
  )

/**
 * The kit's `Outlined` emphasis — no container, and the border is drawn by the call site rather
 * than by the colours (see [KitOutlinedBorderWidth]).
 */
@Composable
internal fun remoteOutlinedButtonColors(): RemoteButtonColors =
  // `primary` icon, as Wear's `OutlinedButtonTokens.IconColor`; the factory's is `onSurface`
  // ([#673](https://github.com/yschimke/wear-m3-catalog/issues/673)).
  RemoteButtonDefaults.outlinedButtonColors()
    .copy(iconColor = RemoteMaterialTheme.colorScheme.primary)
