# Remote JSON recipes for `remote-m3`

The UI builder's JSON export lane (`RemoteDocumentJsonExporter` → `remotecompose-json` → `.rc`)
runs on a plain JVM, where `androidx.wear.compose.remote:remote-material3` cannot run: the library
is Android-only. A component of this catalog therefore reaches that lane only through a
**recipe**: authoring JSON that restates what the real component writes.

The recipes are this catalog's, not the builder's. They are declared in
[`remote-catalog/ui-builder.policy.json`](../remote-catalog/ui-builder.policy.json) as
`remoteJson`. compose-ai-tools publishes that block as `statusSemantics.remoteJson`, and the builder
reads it from the design's catalog. The engine and the format are compose-ui-builder's
([`docs/design/REMOTE_JSON_RECIPES.md`](https://github.com/yschimke/compose-ui-builder/blob/main/docs/design/REMOTE_JSON_RECIPES.md)).
A component, property, style, slot or event with no recipe is refused with its path, never
dropped or approximated.

## What has a recipe

| Component | Reads | Notes |
| --- | --- | --- |
| `remote-m3/remote-text` | `text` (literal or string state), `style` (`titleLarge`, `titleMedium`, `bodyLarge`, `bodyMedium`, `labelMedium`), `maxLines` | Colour, line count and overflow come from the enclosing slot, as `LocalContentColor` and the label's text configuration do. Other type roles are refused until captured. |
| `remote-m3/remote-card` | `content`, `click` | |
| `remote-m3/remote-switch-button` | `checked` (literal or bool state), `label`, `checkedChange` | Reading design state writes the change back, as the Kotlin export does. `icon` and `secondaryLabel` content is refused. |

The switch's colours follow `checked` through `colorTween`, the `compose-preview-state-v1`
operation added in compose-ai-tools 2.111.0 for this (`ColorExpression tween(from, to, fraction)`,
as the component writes it).

## Evidence

[`evidence/remote-json-recipes/`](evidence/remote-json-recipes/) holds the native documents the
recipes were read from. They were captured with `captureSingleRemoteDocument` under Robolectric
(`M3CaptureTest.kt.txt`), with the default `RemoteMaterialTheme`, on `remote-material3`
1.0.0-alpha17 and `compose-remote` 1.0.0-alpha25, the versions this repository pins. Values were
read operation by operation:

- each type role's size, weight, letter spacing, line height and font axes;
- the card's and the switch's container, padding and minimum height;
- the switch's canvas;
- the theme colours, with their `USER:WearM3.*` names.

Both documents were then played by compose-ai-tools' JVM player (`rc-render-jvm`) at density 1 and
compared pixel by pixel ([`renders/`](evidence/remote-json-recipes/renders/): native above, recipe
below).

| Document | Differing pixels (> 8/255) | Where |
| --- | --- | --- |
| Card with three styled texts and a switch (`capture-card`) | 273 of 192,000 | The rounded corners of the card and the switch, and the edge of the thumb. Every text pixel is equal. |
| Switch bound to `HA:light.kitchen.is_on`, on | 178 of 192,000 | Corners and the thumb edge |
| Switch, off | 164 of 192,000 | Corners |

`RemoteJsonRecipeProofTest` exports the fixtures with this policy's own book, compiles them with the
released compiler, and compares their text, colours and drawing with the native captures.

## Known gaps

Each recipe lists its own under `gaps`. In summary:

- **The containers.** The recipe draws them as a clipped background, where the components draw a
  round rect with `drawWithContent`; AndroidX's authoring JSON writes an empty `drawWithContent`.
  The shape is the same, and the corners anti-alias differently.
- **The switch's semantics.** There is no merged `SWITCH` semantics: the authoring JSON's
  `semantics` modifier has no role or merge mode.
- **The card's click.** The card's own no-op click is written only when the design binds `click`.
- **The theme.** Only the default (dark) `RemoteMaterialTheme` colours are covered.
- **The font family.** The captures recorded the text font family as `default`, under the default
  theme. This sheet's stickers record `google:Roboto Flex` (`RemoteTypographyIrCaptureTest`).
  Whether the recipe's text should name this sheet's family is open; it restates the capture until
  that is decided.
- **The captures themselves.** They are committed files, not taken here. Capturing them in this
  module's Robolectric tests, beside the stickers, would let a library bump re-prove the recipes.
