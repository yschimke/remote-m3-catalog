@file:Suppress("RestrictedApiAndroidX")

package ee.schimke.wearm3catalog.remote

import androidx.compose.runtime.Composable
import androidx.wear.compose.remote.material3.RemoteIconButtonColors
import androidx.wear.compose.remote.material3.RemoteIconButtonDefaults
import androidx.wear.compose.remote.material3.RemoteMaterialTheme

// THE ICON-BUTTON PALETTE — the kit's four emphases, named by the library.
//
// `remote-material3` 1.0.0-alpha10 published only the generic `iconButtonColors()`, so this sheet
// used to transcribe four theme-role pairs through it. Since then (shipped by alpha17) the library
// has grown `filledIconButtonColors()`, `filledVariantIconButtonColors()`,
// `filledTonalIconButtonColors()` and `outlinedIconButtonColors()`, each backed by a
// `RemoteColorScheme.default*IconButtonColors` — so the emphasis is a name the library owns again
// and this sheet stops holding a private copy of it.
//
// THE ENABLED COLOURS ARE UNCHANGED. `filled` is `primary` / `onPrimary`, `filledVariant` is
// `primaryContainer` / `onPrimaryContainer`, `filledTonal` is `surfaceContainer` / `onSurface`,
// `outlined` is transparent over `onSurface` — the four pairs the old transcription named. So
// every base cell of `IconButton/Filled`, `/FilledVariant`, `/Tonal` and `/Outlined` renders as it
// did, and a difference in one of them would be a regression rather than the point.
//
// THE DISABLED COLOURS ARE THE POINT. The generic `iconButtonColors(containerColor = …)` declares
// `disabledContainerColor` as a hard `Transparent` default rather than deriving it, so the three
// contained styles drew NO disabled container at all — where the kit, Wear Compose Material 3, and
// these factories all draw `onSurface` at 12%. The `disabled` cells of the three contained icon
// buttons draw from these factories, which move them towards their kit nodes.

/** The kit's `Filled` emphasis: a `primary` container under a contrasting glyph. */
@Composable
internal fun remoteFilledIconButtonColors(): RemoteIconButtonColors =
  RemoteIconButtonDefaults.filledIconButtonColors()

/** The kit's `Filled Variant` emphasis — the higher-chroma container pair. */
@Composable
internal fun remoteFilledVariantIconButtonColors(): RemoteIconButtonColors =
  RemoteIconButtonDefaults.filledVariantIconButtonColors()

/** The kit's `Filled Tonal` emphasis: the muted surface container. */
@Composable
internal fun remoteFilledTonalIconButtonColors(): RemoteIconButtonColors =
  // `primary` glyph, as Wear's `FilledTonalIconButtonTokens`; the factory's is `onSurface`
  // ([#673](https://github.com/yschimke/wear-m3-catalog/issues/673)).
  RemoteIconButtonDefaults.filledTonalIconButtonColors()
    .copy(contentColor = RemoteMaterialTheme.colorScheme.primary)

/**
 * The kit's `Outlined` emphasis — no container, and the border is drawn by the call site rather
 * than by the colours (see [RemoteKitIconButton]'s `border` / `borderColor`).
 */
@Composable
internal fun remoteOutlinedIconButtonColors(): RemoteIconButtonColors =
  // `primary` glyph, as Wear's `OutlinedIconButtonTokens`; the factory's is `onSurface`
  // ([#673](https://github.com/yschimke/wear-m3-catalog/issues/673)).
  RemoteIconButtonDefaults.outlinedIconButtonColors()
    .copy(contentColor = RemoteMaterialTheme.colorScheme.primary)
