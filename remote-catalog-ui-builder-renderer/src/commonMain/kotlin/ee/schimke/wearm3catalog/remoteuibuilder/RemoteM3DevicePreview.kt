package ee.schimke.wearm3catalog.remoteuibuilder

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.WindowInfo
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.sp
import ee.schimke.composeai.rccreation.compose.capture.toRemoteImageVector
import ee.schimke.composeai.rccreation.compose.layout.RemoteAlignment
import ee.schimke.composeai.rccreation.compose.layout.RemoteAllStatesLayout
import ee.schimke.composeai.rccreation.compose.layout.RemoteArrangement
import ee.schimke.composeai.rccreation.compose.layout.RemoteBox
import ee.schimke.composeai.rccreation.compose.layout.RemoteCollapsibleColumn
import ee.schimke.composeai.rccreation.compose.layout.RemoteCollapsibleColumnScope
import ee.schimke.composeai.rccreation.compose.layout.RemoteCollapsibleRow
import ee.schimke.composeai.rccreation.compose.layout.RemoteCollapsibleRowScope
import ee.schimke.composeai.rccreation.compose.layout.RemoteColumn
import ee.schimke.composeai.rccreation.compose.layout.RemoteColumnScope
import ee.schimke.composeai.rccreation.compose.layout.RemoteComposable
import ee.schimke.composeai.rccreation.compose.layout.RemoteFitBox
import ee.schimke.composeai.rccreation.compose.layout.RemoteFlowRow
import ee.schimke.composeai.rccreation.compose.layout.RemoteImage
import ee.schimke.composeai.rccreation.compose.layout.RemoteRow
import ee.schimke.composeai.rccreation.compose.layout.RemoteRowScope
import ee.schimke.composeai.rccreation.compose.modifier.RemoteModifier
import ee.schimke.composeai.rccreation.compose.modifier.alpha
import ee.schimke.composeai.rccreation.compose.modifier.background
import ee.schimke.composeai.rccreation.compose.modifier.border
import ee.schimke.composeai.rccreation.compose.modifier.clickable
import ee.schimke.composeai.rccreation.compose.modifier.clip
import ee.schimke.composeai.rccreation.compose.modifier.combinedClickable
import ee.schimke.composeai.rccreation.compose.modifier.fillMaxHeight
import ee.schimke.composeai.rccreation.compose.modifier.fillMaxSize
import ee.schimke.composeai.rccreation.compose.modifier.fillMaxWidth
import ee.schimke.composeai.rccreation.compose.modifier.height
import ee.schimke.composeai.rccreation.compose.modifier.heightIn
import ee.schimke.composeai.rccreation.compose.modifier.horizontalScroll
import ee.schimke.composeai.rccreation.compose.modifier.offset
import ee.schimke.composeai.rccreation.compose.modifier.padding
import ee.schimke.composeai.rccreation.compose.modifier.rememberRemoteScrollState
import ee.schimke.composeai.rccreation.compose.modifier.rotate
import ee.schimke.composeai.rccreation.compose.modifier.scale
import ee.schimke.composeai.rccreation.compose.modifier.verticalScroll
import ee.schimke.composeai.rccreation.compose.modifier.width
import ee.schimke.composeai.rccreation.compose.modifier.widthIn
import ee.schimke.composeai.rccreation.compose.modifier.wrapContentSize
import ee.schimke.composeai.rccreation.compose.modifier.zIndex
import ee.schimke.composeai.rccreation.compose.painter.RemoteImageBitmapPainter
import ee.schimke.composeai.rccreation.compose.painter.RemotePainter
import ee.schimke.composeai.rccreation.compose.shaders.RemoteBrush
import ee.schimke.composeai.rccreation.compose.shaders.horizontalGradient
import ee.schimke.composeai.rccreation.compose.shaders.verticalGradient
import ee.schimke.composeai.rccreation.compose.shapes.RemoteRoundedCornerShape
import ee.schimke.composeai.rccreation.compose.state.MutableRemoteInt
import ee.schimke.composeai.rccreation.compose.state.RemoteBoolean
import ee.schimke.composeai.rccreation.compose.state.RemoteColor
import ee.schimke.composeai.rccreation.compose.state.RemoteConfiguration
import ee.schimke.composeai.rccreation.compose.state.RemoteDp
import ee.schimke.composeai.rccreation.compose.state.RemoteImageBitmap
import ee.schimke.composeai.rccreation.compose.state.RemoteInt
import ee.schimke.composeai.rccreation.compose.state.rb
import ee.schimke.composeai.rccreation.compose.state.rc
import ee.schimke.composeai.rccreation.compose.state.rdp
import ee.schimke.composeai.rccreation.compose.state.rf
import ee.schimke.composeai.rccreation.compose.state.ri
import ee.schimke.composeai.rccreation.compose.state.rs
import ee.schimke.composeai.rccreation.compose.state.toRemoteTextUnit
import ee.schimke.composeai.rccreation.compose.text.RemoteFontFamily
import ee.schimke.composeai.rccreation.compose.text.RemoteFontVariation
import ee.schimke.composeai.rccreation.compose.text.RemoteFontWeight
import ee.schimke.composeai.rccreation.compose.text.RemoteTextAlign
import ee.schimke.composeai.rccreation.compose.text.RemoteTextOverflow
import ee.schimke.composeai.rccreation.compose.text.RemoteTextStyle
import ee.schimke.composeai.rccreation.wear.material3.LocalRemoteContentColor
import ee.schimke.composeai.rccreation.wear.material3.RemoteAppCard
import ee.schimke.composeai.rccreation.wear.material3.RemoteButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteButtonGroup
import ee.schimke.composeai.rccreation.wear.material3.RemoteButtonGroupScope
import ee.schimke.composeai.rccreation.wear.material3.RemoteCard
import ee.schimke.composeai.rccreation.wear.material3.RemoteCheckboxButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteCircularProgressIndicator
import ee.schimke.composeai.rccreation.wear.material3.RemoteCompactButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteCurvedProgressIndicator
import ee.schimke.composeai.rccreation.wear.material3.RemoteEdgeButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteHorizontalPageIndicator
import ee.schimke.composeai.rccreation.wear.material3.RemoteIcon
import ee.schimke.composeai.rccreation.wear.material3.RemoteIconButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteIconButtonDefaults
import ee.schimke.composeai.rccreation.wear.material3.RemoteLinearProgressIndicator
import ee.schimke.composeai.rccreation.wear.material3.RemoteMaterialTheme
import ee.schimke.composeai.rccreation.wear.material3.RemoteOutlinedCard
import ee.schimke.composeai.rccreation.wear.material3.RemoteProgressIndicatorDefaults
import ee.schimke.composeai.rccreation.wear.material3.RemoteRadioButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteSlider
import ee.schimke.composeai.rccreation.wear.material3.RemoteSliderDefaults
import ee.schimke.composeai.rccreation.wear.material3.RemoteSplitCheckboxButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteSplitRadioButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteSplitSwitchButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteStepper
import ee.schimke.composeai.rccreation.wear.material3.RemoteSwitchButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteText
import ee.schimke.composeai.rccreation.wear.material3.RemoteTextButton
import ee.schimke.composeai.rccreation.wear.material3.RemoteTextButtonDefaults
import ee.schimke.composeai.rccreation.wear.material3.RemoteTimeText
import ee.schimke.composeai.rccreation.wear.material3.RemoteTitleCard
import ee.schimke.composeai.rccreation.wear.material3.RemoteVerticalPageIndicator
import ee.schimke.composeai.rccreation.wear.material3.rememberRemotePageIndicatorState
import ee.schimke.composeai.rcplayer.compose.RcPlayerTheme
import ee.schimke.composeai.uibuilder.export.FontSettings
import ee.schimke.composeai.uibuilder.export.REMOTE_LABEL_BUTTON_ID
import ee.schimke.composeai.uibuilder.export.RemoteModifierVocabulary
import ee.schimke.composeai.uibuilder.export.SHOW_BY_STATE
import ee.schimke.composeai.uibuilder.export.StateSelection
import ee.schimke.composeai.uibuilder.export.UiBuilderDocument
import ee.schimke.composeai.uibuilder.export.UiBuilderNode
import ee.schimke.composeai.uibuilder.export.UiDrawing
import ee.schimke.composeai.uibuilder.export.UiExpressions
import ee.schimke.composeai.uibuilder.export.UiRemoteTheme
import ee.schimke.composeai.uibuilder.export.UiTimeText
import ee.schimke.composeai.uibuilder.export.WearScreenTheme
import ee.schimke.composeai.uibuilder.export.WearWidgetScaffoldSize
import ee.schimke.composeai.uibuilder.export.stateSelection
import ee.schimke.composeai.uibuilder.renderer.sdk.CanvasRenderNode
import ee.schimke.composeai.uibuilder.renderer.sdk.CanvasRenderTree
import ee.schimke.composeai.uibuilder.renderer.sdk.googleMaterialIconImageVector
import kotlin.math.roundToInt
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.floatOrNull
import kotlinx.serialization.json.intOrNull

internal const val REMOTE_M3_DEVICE_PREVIEW_TEST_TAG = "remote-m3-device-preview"
internal const val REMOTE_M3_WIDGET_HOST_TEST_TAG = "remote-m3-widget-host"
internal const val REMOTE_M3_WIDGET_BACKGROUND_TEST_TAG = "remote-m3-widget-background"
internal const val REMOTE_M3_WIDGET_CONTENT_TEST_TAG = "remote-m3-widget-content"

/**
 * The round buttons' own circle, as a fixed radius: the default `RemoteCircleShape` is a 50% corner
 * that rc-player-compose 2.1.2 resolves from a component size it has not registered yet (it fails
 * the whole document). At the buttons' 52dp default this is the same circle.
 */
private val PLAYABLE_CIRCLE = RemoteRoundedCornerShape(26.rdp)

internal class CaptureWindowInfo(override val containerSize: IntSize) : WindowInfo {
  override val isWindowFocused: Boolean = true
}

/**
 * The window, theme and text role every remote document in the preview is recorded under, whichever
 * way it is recorded.
 */
@Composable
@RemoteComposable
internal fun RemotePreviewContent(
  widthDp: Float,
  heightDp: Float,
  density: Density,
  roleNames: Map<String, String>,
  textRole: String,
  content: @Composable @RemoteComposable () -> Unit,
) {
  // The recording runs outside any window; components that size to the screen (the stepper) read
  // the widget's own extent instead.
  val window =
    CaptureWindowInfo(
      IntSize((widthDp * density.density).roundToInt(), (heightDp * density.density).roundToInt())
    )
  CompositionLocalProvider(LocalWindowInfo provides window) {
    RemoteMaterialTheme(typography = RemoteMaterialTheme.typography.withRoleNames(roleNames)) {
      CompositionLocalProvider(LocalThemeTextRole provides textRole, content = content)
    }
  }
}

/**
 * The design as remote content.
 *
 * The Browser Preview plays it as it is. An [authoring] surface tags each node with a component id
 * it can map back to the node, so the player's geometry becomes the editor's per-node bounds; hears
 * of every node drawn as a diagnostic rather than as itself; and drops scroll modifiers, so a
 * scrolling container plays as a plain one.
 */
internal class RemoteDocumentTree(
  private val document: UiBuilderDocument,
  private val authoring: AuthoringInspection? = null,
) {
  // Computed values stay expressions: the recorded document plays them, through [DocumentValues],
  // rather than drawing the value they have at the preview state.
  private val tree =
    CanvasRenderTree(
      document = document,
      state = document.initialState(),
      adapterIds = emptyMap(),
      adapterMappings = emptyMap(),
      evaluateExpressions = false,
    )

  private var documentValues: DocumentValues? = null

  /** The design's live state, remembered by whichever entry point is composing. */
  private val values: DocumentValues
    get() = checkNotNull(documentValues) { "values read outside Render" }

  @Composable
  @RemoteComposable
  fun Render(skipWidgetFrame: Boolean) {
    documentValues = rememberDocumentValues(document)
    document.roots.forEach { id ->
      tree.root(id)?.let { root ->
        if (skipWidgetFrame && root.node.widgetSize() != null) {
          root.slot("content").forEach { RenderNode(it) }
        } else {
          RenderNode(root)
        }
      }
    }
  }

  @Composable
  @RemoteComposable
  fun RenderRootSlot(slotName: String) {
    documentValues = rememberDocumentValues(document)
    // Stacked in one full-frame box, the way the host layers a widget's background: each layer is
    // a brush over the whole frame, so it fills it without authoring any size of its own (the
    // export refuses a background node that carries one).
    RemoteBox(modifier = RemoteModifier.fillMaxSize()) {
      document.roots.singleOrNull()?.let(tree::root)?.slot(slotName)?.forEach {
        RenderNode(it, fillFrame = true)
      }
    }
  }

  /**
   * "Show by state" on a box, played as the `RemoteStateLayout` the export writes.
   *
   * Every branch is recorded — one per case, in case order, then the fallback — and the layout
   * starts on the branch the design's initial state selects. Recording them all, rather than only
   * the selected child, is what lets a `sharedElement` pair across branches the way it does in the
   * exported widget, and what stops the preview stacking every branch on top of the others.
   */
  @Composable
  @RemoteComposable
  private fun StateSwitch(entry: CanvasRenderNode, modifier: RemoteModifier) {
    val node = entry.node
    val children = entry.slot("children").associateBy { it.node.id }
    val selection = node.stateSelection()
    val branches: List<String?> =
      selection?.let { it.cases.keys.toList() + it.fallback } ?: listOf(null)
    val selected =
      selection?.selectedNode(document.initialState(), document.stateVariables)?.let {
        branches.indexOf(it)
      }
    val initial = remember { MutableRemoteInt(selected?.takeIf { it >= 0 } ?: branches.lastIndex) }
    // Follow the variable itself, so a click or toggle that sets it switches the branch.
    val current = selection?.let(::liveBranch) ?: initial
    RemoteBox(modifier = modifier, contentAlignment = node.boxAlignment()) {
      RemoteAllStatesLayout(current, branches.size) { branch ->
        RemoteBox { branches.getOrNull(branch)?.let(children::get)?.let { RenderNode(it) } }
      }
    }
  }

  /**
   * The selected branch as the export writes it: the index of the case the live state variable
   * equals, else the fallback's (`cases.size`). Int cases compare 16-bit halves, as the export
   * does, so `Int.MIN_VALUE` cannot overflow the player's equality. Null for a selector that is not
   * an int or boolean state read; those keep the branch their initial value picks.
   */
  private fun liveBranch(selection: StateSelection): RemoteInt? {
    if (selection.selector["type"] != JsonPrimitive("state")) return null
    val asInt = values.int(selection.selector)
    val asBool = if (asInt == null) values.bool(selection.selector) ?: return null else null
    var ordinal: RemoteInt = selection.cases.size.ri
    selection.cases.values.withIndex().reversed().forEach { (index, literal) ->
      val match: RemoteBoolean =
        if (asInt != null) {
          val value = literal.intOrNull ?: return null
          (asInt and 65535.ri)
            .isEqualTo((value and 65535).ri)
            .and((asInt shr 16.ri).isEqualTo((value shr 16).ri))
        } else {
          asBool!!.isEqualTo((literal.booleanOrNull ?: return null).rb)
        }
      ordinal = match.select(index.ri, ordinal)
    }
    return ordinal
  }

  /** A slot's children as a composable lambda, or null for an empty slot (an absent overload). */
  private fun CanvasRenderNode.slotContent(
    name: String
  ): (@Composable @RemoteComposable () -> Unit)? =
    slot(name)
      .takeIf { it.isNotEmpty() }
      ?.let { children -> { children.forEach { RenderNode(it) } } }

  /** [slotContent] for a slot whose lambda receives the row it is laid out in. */
  private fun CanvasRenderNode.rowSlotContent(
    name: String
  ): (@Composable @RemoteComposable RemoteRowScope.() -> Unit)? =
    slot(name)
      .takeIf { it.isNotEmpty() }
      ?.let { children -> { children.forEach { RenderNode(it, row = this) } } }

  /**
   * The body a `design/component-instance` places: the component's root, entered with the
   * placement's arguments, each one that binds an argument of the enclosing scope resolved against
   * it. Null for a missing or unknown component.
   */
  private fun CanvasRenderNode.placedComponent(): CanvasRenderNode? {
    val placement = node.component ?: return null
    val key = (placement["componentKey"] as? JsonPrimitive)?.contentOrNull ?: return null
    val root =
      ((document.components[key] as? JsonObject)?.get("root") as? JsonPrimitive)
        ?.contentOrNull
        ?.takeIf(document.nodes::containsKey) ?: return null
    val declared = placement["arguments"] as? JsonObject ?: JsonObject(emptyMap())
    val arguments =
      JsonObject(
        declared.mapValues { (_, value) ->
          val binding = value as? JsonObject ?: return@mapValues value
          if ((binding["type"] as? JsonPrimitive)?.contentOrNull != "binding")
            return@mapValues value
          val name = (binding["value"] as? JsonPrimitive)?.contentOrNull ?: return@mapValues value
          bindingArguments[name] ?: value
        }
      )
    return placementChild(root, arguments)
  }

  /** `enabled`, which may read Boolean state or be computed. */
  private fun UiBuilderNode.enabled(): RemoteBoolean =
    values.bool(properties["enabled"]) ?: boolean("enabled", true).rb

  @Composable
  @RemoteComposable
  private fun DrawCanvas(entry: CanvasRenderNode, modifier: RemoteModifier) {
    DeviceDrawCanvas(entry, modifier, values) { it.remoteColor() }
  }

  /**
   * The picture a button's or card's `containerImageKey` names, as the export's
   * `RemoteImageBitmapPainter(…)`; null, for the plain container, when there is no key or the
   * editor has not inlined that asset's bytes.
   */
  @Composable
  private fun containerImagePainter(node: UiBuilderNode): RemotePainter? {
    val bytes = document.embeddedAssetBytes(node.string("containerImageKey"))
    val bitmap = remember(bytes) { bytes?.let(::decodeDesignAssetBitmap) }
    return remember(bitmap) { bitmap?.let { RemoteImageBitmapPainter(RemoteImageBitmap(it)) } }
  }

  /**
   * One node, entered from the container it sits in.
   *
   * [row] and [column] are that container's scope, because `weight` is a member of it rather than a
   * plain modifier — exactly as in the Kotlin this design exports to.
   */
  @Composable
  @RemoteComposable
  private fun RenderNode(
    entry: CanvasRenderNode,
    row: RemoteRowScope? = null,
    column: RemoteColumnScope? = null,
    collapsibleColumn: RemoteCollapsibleColumnScope? = null,
    collapsibleRow: RemoteCollapsibleRowScope? = null,
    buttonGroup: RemoteButtonGroupScope? = null,
    fillFrame: Boolean = false,
  ) {
    val node = entry.node
    val modifier =
      node
        .remoteModifier(
          values,
          row,
          column,
          collapsibleColumn,
          collapsibleRow,
          buttonGroup,
          unrolled = authoring != null,
        )
        .let { authoring?.ids?.component(it, entry.path) ?: it }
        .let { if (fillFrame) it.fillMaxSize() else it }
        .let { base ->
          // A layout's own click, long press and double tap, as the export writes them.
          val long = values.hasAction(node, "longClick")
          val double = values.hasAction(node, "doubleClick")
          when {
            node.componentId.startsWith("remote-m3/") -> base
            long || double ->
              base.combinedClickable(
                onClick = values.action(node, "click"),
                onLongClick = values.action(node, "longClick"),
                onDoubleClick = values.action(node, "doubleClick"),
              )
            values.hasAction(node, "click") -> base.clickable(values.action(node, "click"))
            else -> base
          }
        }
    if (node.componentId == "layout/box" && SHOW_BY_STATE in node.properties) {
      StateSwitch(entry, modifier)
      return
    }
    when (node.componentId) {
      "remote-m3/widget-container-small",
      "remote-m3/widget-container-large" -> entry.slot("content").forEach { RenderNode(it) }
      "layout/box" -> {
        val children = entry.slot("children")
        RemoteBox(
          modifier = modifier,
          contentAlignment =
            children.sharedAlignment("align")?.boxAlignment() ?: node.boxAlignment(),
        ) {
          children.forEach { RenderNode(it) }
        }
      }
      // A placed design component: its body, entered with the placement's arguments, in a box
      // that is the placement's own node.
      "design/component-instance" -> {
        val body = entry.placedComponent()
        if (body == null) {
          authoring?.ReportUndrawn(node)
          RemoteText(
            text = "Unsupported: ${node.componentId}".rs,
            modifier = modifier,
            color = Color.Red.rc,
            fontSize = 10.sp.toRemoteTextUnit(),
          )
        } else {
          RemoteBox(modifier = modifier) { RenderNode(body) }
        }
      }
      // A repeat: its template once per row of `data`, each copy with that row's arguments.
      "layout/for-each" -> {
        val template = node.slots["template"].orEmpty().firstOrNull()
        RemoteColumn(
          modifier = modifier,
          verticalArrangement =
            RemoteArrangement.spacedBy((node.number("verticalSpacingDp") ?: 0f).rdp),
        ) {
          if (template != null) {
            node.forEachRows().forEachIndexed { index, row ->
              entry.occurrenceChild(template, index, row)?.let { RenderNode(it, column = this) }
            }
          }
        }
      }
      "layout/column" -> {
        val children = entry.slot("children")
        RemoteColumn(
          modifier = modifier,
          verticalArrangement = node.verticalArrangement(),
          horizontalAlignment =
            children.sharedAlignment("alignHorizontal")?.horizontal() ?: node.horizontalAlignment(),
        ) {
          children.forEach { RenderNode(it, column = this) }
        }
      }
      "layout/row" -> {
        val children = entry.slot("children")
        RemoteRow(
          modifier = modifier,
          horizontalArrangement = node.horizontalArrangement(),
          verticalAlignment =
            children.sharedAlignment("alignVertical")?.vertical() ?: node.verticalAlignment(),
        ) {
          children.forEach { RenderNode(it, row = this) }
        }
      }
      // Remote Compose's own layouts. The CMP writer records all four; only the fit box is in the
      // Glance Wear widget profile, so a widget using the other three plays here and fails on
      // Native / Live, which is the authoritative lane.
      "layout/flow-row" ->
        RemoteFlowRow(
          modifier = modifier,
          horizontalArrangement = node.horizontalArrangement(),
          verticalArrangement = node.verticalArrangement(),
          maxItemsInEachRow = node.integer("maxItemsInEachRow")?.takeIf { it > 0 } ?: Int.MAX_VALUE,
        ) {
          entry.slot("children").forEach { RenderNode(it) }
        }
      "layout/collapsible-column" -> {
        val children = entry.slot("children")
        RemoteCollapsibleColumn(
          modifier = modifier,
          verticalArrangement = node.verticalArrangement(),
          horizontalAlignment =
            children.sharedAlignment("alignHorizontal")?.horizontal() ?: node.horizontalAlignment(),
        ) {
          children.forEach { RenderNode(it, collapsibleColumn = this) }
        }
      }
      "layout/collapsible-row" -> {
        val children = entry.slot("children")
        RemoteCollapsibleRow(
          modifier = modifier,
          horizontalArrangement = node.horizontalArrangement(),
          verticalAlignment =
            children.sharedAlignment("alignVertical")?.vertical() ?: node.verticalAlignment(),
        ) {
          children.forEach { RenderNode(it, collapsibleRow = this) }
        }
      }
      "layout/fit-box" ->
        RemoteFitBox(
          modifier = modifier,
          // rc-creation 4.11 folds the two axes into one `contentAlignment`.
          contentAlignment =
            when (node.string("verticalArrangement")) {
              "top" ->
                when (node.string("horizontalAlignment")) {
                  "start" -> RemoteAlignment.TopStart
                  "end" -> RemoteAlignment.TopEnd
                  else -> RemoteAlignment.TopCenter
                }
              "bottom" ->
                when (node.string("horizontalAlignment")) {
                  "start" -> RemoteAlignment.BottomStart
                  "end" -> RemoteAlignment.BottomEnd
                  else -> RemoteAlignment.BottomCenter
                }
              else ->
                when (node.string("horizontalAlignment")) {
                  "start" -> RemoteAlignment.CenterStart
                  "end" -> RemoteAlignment.CenterEnd
                  else -> RemoteAlignment.Center
                }
            },
        ) {
          entry.slot("children").forEach { RenderNode(it) }
        }
      "m3/text",
      "remote-m3/remote-text" ->
        RemoteText(
          text = values.string(node.properties["text"]) ?: node.string("text").rs,
          modifier = modifier,
          color = values.color(node.properties["color"]) ?: node.remoteColor("color"),
          fontSize =
            node.number("fontSize")?.sp?.toRemoteTextUnit()
              ?: node.number("fontSizeSp")?.sp?.toRemoteTextUnit(),
          fontWeight = node.fontWeight(),
          fontFamily = node.remoteFontFamily(),
          textAlign = node.textAlign(),
          overflow = node.textOverflow(),
          maxLines = node.integer("maxLines") ?: Int.MAX_VALUE,
          style = node.textStyle().withSpacing(node).withFontFeatures(node),
          fontVariationSettings = node.fontVariationSettings(),
        )
      "remote-m3/remote-button" -> {
        val containerPainter = containerImagePainter(node)
        if (containerPainter == null) {
          RemoteButton(
            onClick = values.action(node, "click"),
            modifier = modifier,
            enabled = node.enabled(),
          ) {
            entry.slot("content").forEach { RenderNode(it) }
          }
        } else {
          RemoteButton(
            onClick = values.action(node, "click"),
            containerPainter = containerPainter,
            modifier = modifier,
            enabled = node.enabled(),
          ) {
            entry.slot("content").forEach { RenderNode(it) }
          }
        }
      }
      // The icon the published catalog maps onto the canvas's `wear-m3/icon`: its `imageVector` is
      // that adapter's `iconKey`, with the same `addCircle` default, so both surfaces draw the same
      // glyph. Without this branch the pane drew the red "Unsupported" text, which a round button
      // then wrapped a few letters to a line.
      "remote-m3/remote-icon" -> {
        val vector = googleMaterialIconImageVector(node.remoteIconKey())
        if (vector == null) {
          RemoteText(text = "?".rs, modifier = modifier)
        } else {
          RemoteIcon(
            imageVector = vector.toRemoteImageVector(),
            // A state, binding or computed description resolves through the document (a binding
            // carries its key in `value`, so the wrapper's type decides, not `value`); a literal
            // goes through `string` so an empty one is no description.
            contentDescription =
              if (node.isDynamic("contentDescription")) {
                values.string(node.properties["contentDescription"])
              } else {
                node.string("contentDescription").ifEmpty { null }?.rs
              },
            modifier = modifier,
            tint = node.remoteColor("tint") ?: LocalRemoteContentColor.current,
          )
        }
      }
      "remote-m3/remote-card" -> {
        val containerPainter = containerImagePainter(node)
        if (containerPainter == null) {
          RemoteCard(
            onClick = values.action(node, "click"),
            modifier = modifier,
            enabled = node.enabled(),
          ) {
            entry.slot("content").forEach { RenderNode(it) }
          }
        } else {
          RemoteCard(
            onClick = values.action(node, "click"),
            containerPainter = containerPainter,
            modifier = modifier,
            enabled = node.enabled(),
          ) {
            entry.slot("content").forEach { RenderNode(it) }
          }
        }
      }
      "remote-m3/remote-circular-progress-indicator" ->
        RemoteCircularProgressIndicator(
          progress = values.float(node.properties["progress"]) ?: 0f.rf,
          modifier = modifier,
          // The library's own defaults, as the exported call leaves them: from the top.
          startAngle =
            values.float(node.properties["startAngle"])
              ?: RemoteProgressIndicatorDefaults.StartAngle,
          endAngle =
            values.float(node.properties["endAngle"])
              ?: values.float(node.properties["startAngle"])
              ?: RemoteProgressIndicatorDefaults.StartAngle,
          strokeWidth = node.circularStrokeWidth(),
        )
      "remote-m3/remote-linear-progress-indicator" ->
        RemoteLinearProgressIndicator(
          progress = values.float(node.properties["progress"]) ?: 0f.rf,
          modifier = modifier,
          enabled = node.enabled(),
        )
      "remote-m3/remote-curved-progress-indicator" ->
        RemoteCurvedProgressIndicator(
          progress = values.float(node.properties["progress"]) ?: 0f.rf,
          modifier = modifier,
          enabled = node.enabled(),
        )
      "remote-m3/remote-horizontal-page-indicator",
      "remote-m3/remote-vertical-page-indicator" -> {
        val state =
          rememberRemotePageIndicatorState(
            pageCount = node.integer("pageCount")?.coerceAtLeast(1) ?: 4,
            selectedPage = values.int(node.properties["selectedPage"]) ?: 0.ri,
          )
        if (node.componentId.endsWith("vertical-page-indicator"))
          RemoteVerticalPageIndicator(state = state, modifier = modifier)
        else RemoteHorizontalPageIndicator(state = state, modifier = modifier)
      }
      "remote-m3/remote-compact-button" ->
        RemoteCompactButton(
          onClick = values.action(node, "click"),
          modifier = modifier,
          icon = entry.slotContent("icon"),
          enabled = node.enabled(),
          label = entry.rowSlotContent("label"),
        )
      "remote-m3/remote-icon-button" ->
        RemoteIconButton(
          onClick = values.action(node, "click"),
          modifier = modifier,
          enabled = node.enabled(),
          shapes = RemoteIconButtonDefaults.shapes(PLAYABLE_CIRCLE),
        ) {
          entry.slot("content").forEach { RenderNode(it) }
        }
      "remote-m3/remote-text-button" ->
        RemoteTextButton(
          onClick = values.action(node, "click"),
          modifier = modifier,
          enabled = node.enabled(),
          shapes = RemoteTextButtonDefaults.shapes(PLAYABLE_CIRCLE),
        ) {
          entry.slot("content").forEach { RenderNode(it) }
        }
      "remote-m3/remote-outlined-card" ->
        RemoteOutlinedCard(
          onClick = values.action(node, "click"),
          modifier = modifier,
          enabled = node.enabled(),
        ) {
          entry.slot("content").forEach { RenderNode(it) }
        }
      "remote-m3/remote-title-card" ->
        RemoteTitleCard(
          onClick = values.action(node, "click"),
          title = { entry.slot("title").forEach { RenderNode(it) } },
          modifier = modifier,
          enabled = node.enabled(),
          time = entry.slotContent("time"),
          subtitle = entry.slotContent("subtitle"),
          content = entry.slotContent("content"),
        )
      "remote-m3/remote-app-card" ->
        RemoteAppCard(
          onClick = values.action(node, "click"),
          appName = { entry.slot("appName").forEach { RenderNode(it) } },
          title = { entry.slot("title").forEach { RenderNode(it) } },
          modifier = modifier,
          enabled = node.enabled(),
          appImage = entry.slotContent("appImage"),
          time = entry.slotContent("time"),
        ) {
          entry.slot("content").forEach { RenderNode(it) }
        }
      "remote-m3/remote-button-group" ->
        RemoteButtonGroup(modifier = modifier) {
          entry.slot("content").forEach { RenderNode(it, buttonGroup = this) }
        }
      "remote-m3/remote-checkbox-button" ->
        RemoteCheckboxButton(
          checked = values.bool(node.properties["checked"]) ?: false.rb,
          onCheckedChange = values.action(node, "checkedChange"),
          modifier = modifier,
          enabled = node.enabled(),
          icon = entry.slotContent("icon"),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-switch-button" ->
        RemoteSwitchButton(
          checked = values.bool(node.properties["checked"]) ?: false.rb,
          onCheckedChange = values.action(node, "checkedChange"),
          modifier = modifier,
          enabled = node.enabled(),
          icon = entry.slotContent("icon"),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-radio-button" ->
        RemoteRadioButton(
          selected = values.bool(node.properties["selected"]) ?: false.rb,
          onSelect = values.action(node, "select"),
          modifier = modifier,
          enabled = node.enabled(),
          icon = entry.slotContent("icon"),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-split-checkbox-button" ->
        RemoteSplitCheckboxButton(
          checked = values.bool(node.properties["checked"]) ?: false.rb,
          onCheckedChange = values.action(node, "checkedChange"),
          toggleContentDescription = null,
          onContainerClick = values.action(node, "containerClick"),
          modifier = modifier,
          enabled = node.enabled(),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-split-switch-button" ->
        RemoteSplitSwitchButton(
          checked = values.bool(node.properties["checked"]) ?: false.rb,
          onCheckedChange = values.action(node, "checkedChange"),
          toggleContentDescription = null,
          onContainerClick = values.action(node, "containerClick"),
          modifier = modifier,
          enabled = node.enabled(),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-split-radio-button" ->
        RemoteSplitRadioButton(
          selected = values.bool(node.properties["selected"]) ?: false.rb,
          onSelectionClick = values.action(node, "selectionClick"),
          selectionContentDescription = null,
          onContainerClick = values.action(node, "containerClick"),
          modifier = modifier,
          enabled = node.enabled(),
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          label = entry.rowSlotContent("label") ?: {},
        )
      "remote-m3/remote-edge-button" ->
        RemoteEdgeButton(
          onClick = values.action(node, "click"),
          modifier = modifier,
          enabled = node.enabled(),
        ) {
          entry.slot("content").forEach { RenderNode(it, row = this) }
        }
      "remote-m3/remote-slider" -> {
        val steps = node.integer("steps") ?: 0
        RemoteSlider(
          value = values.float(node.properties["value"]) ?: 0f.rf,
          steps = steps,
          modifier = modifier,
          decreaseAction = values.action(node, "decreaseAction"),
          increaseAction = values.action(node, "increaseAction"),
          enabled = node.enabled(),
          // The component's own default when the design does not say.
          segmented = node.boolean("segmented", steps <= RemoteSliderDefaults.MaxSegmentSteps),
        )
      }
      REMOTE_LABEL_BUTTON_ID ->
        RemoteButton(
          onClick = values.action(node, "click"),
          modifier = modifier,
          secondaryLabel = entry.rowSlotContent("secondaryLabel"),
          icon = entry.slotContent("icon"),
          enabled = node.enabled(),
          containerPainter = containerImagePainter(node),
          // No `border`: the creation fork's button takes one `RemoteBorderStroke`, width and
          // colour together, and a design's `borderColor` names no width. The vendored port took
          // the colour alone and, with no width, drew no border either.
          label = entry.rowSlotContent("label") ?: {},
        )
      // The overridden roles over the enclosing scheme, as the export's `colorScheme.copy(…)`.
      UiRemoteTheme.ID -> {
        val base = RemoteMaterialTheme.colorScheme
        fun role(role: String): RemoteColor? {
          val authored = node.properties[WearScreenTheme.property(role)] ?: return null
          return values.color(authored)
            ?: ((authored as? JsonObject)?.get("value") as? JsonPrimitive)?.contentOrNull?.let {
              base.role(it)
            }
        }
        RemoteMaterialTheme(
          colorScheme =
            base.copy(
              primary = role("primary") ?: base.primary,
              onPrimary = role("onPrimary") ?: base.onPrimary,
              primaryContainer = role("primaryContainer") ?: base.primaryContainer,
              onPrimaryContainer = role("onPrimaryContainer") ?: base.onPrimaryContainer,
              secondary = role("secondary") ?: base.secondary,
              onSecondary = role("onSecondary") ?: base.onSecondary,
              secondaryContainer = role("secondaryContainer") ?: base.secondaryContainer,
              onSecondaryContainer = role("onSecondaryContainer") ?: base.onSecondaryContainer,
              tertiary = role("tertiary") ?: base.tertiary,
              onTertiary = role("onTertiary") ?: base.onTertiary,
              tertiaryContainer = role("tertiaryContainer") ?: base.tertiaryContainer,
              onTertiaryContainer = role("onTertiaryContainer") ?: base.onTertiaryContainer,
              surfaceContainerLow = role("surfaceContainerLow") ?: base.surfaceContainerLow,
              surfaceContainer = role("surfaceContainer") ?: base.surfaceContainer,
              surfaceContainerHigh = role("surfaceContainerHigh") ?: base.surfaceContainerHigh,
              onSurface = role("onSurface") ?: base.onSurface,
              onSurfaceVariant = role("onSurfaceVariant") ?: base.onSurfaceVariant,
              outline = role("outline") ?: base.outline,
              outlineVariant = role("outlineVariant") ?: base.outlineVariant,
              background = role("background") ?: base.background,
              onBackground = role("onBackground") ?: base.onBackground,
              error = role("error") ?: base.error,
              onError = role("onError") ?: base.onError,
            )
        ) {
          entry.slot(UiRemoteTheme.SLOT).forEach { RenderNode(it) }
        }
      }
      // rc-players' `RemoteTimeText` curves its text with `drawTextOnCircle`, which the player's
      // own capture profile refuses ([playerWritesTextOnCircle]), failing the whole preview. Until
      // the two agree the time text holds its place empty rather than taking the design down.
      UiTimeText.ID ->
        if (!playerWritesTextOnCircle) RemoteBox(modifier = modifier) {}
        else
          RemoteTimeText(
            modifier = modifier,
            fontSize = node.number("textSizeSp")?.sp?.toRemoteTextUnit(),
            leadingText = values.string(node.properties["leadingText"]),
            trailingText = values.string(node.properties["trailingText"]),
            separator = values.string(node.properties["separator"]) ?: "·".rs,
            color = values.color(node.properties["color"]) ?: node.remoteColor("color"),
          )
      "remote-m3/remote-stepper" ->
        RemoteStepper(
          value = values.float(node.properties["value"]) ?: 0f.rf,
          steps = node.integer("steps") ?: 0,
          modifier = modifier,
          decreaseAction = values.action(node, "decreaseAction"),
          increaseAction = values.action(node, "increaseAction"),
          enabled = node.enabled(),
        ) {
          entry.slot("content").forEach { RenderNode(it) }
        }
      UiDrawing.CANVAS -> DrawCanvas(entry, modifier)
      "asset/image" -> {
        // The editor inlines the uploaded pictures it has fetched; until it has, a plain frame.
        val bytes = document.embeddedAssetBytes(node.assetKey())
        val bitmap = remember(bytes) { bytes?.let(::decodeDesignAssetBitmap) }
        if (bitmap == null) RemoteBox(modifier = modifier.background(Color(0x33808080).rc))
        else
          RemoteImage(
            bitmap = RemoteImageBitmap(bitmap),
            contentDescription = node.string("contentDescription").ifEmpty { null }?.rs,
            modifier = modifier,
            contentScale = node.assetContentScale(),
          )
      }
      "shape/linear-gradient" -> {
        val colors = listOfNotNull(node.remoteColor("startColor"), node.remoteColor("endColor"))
        val brush =
          if (node.string("direction") == "horizontal") RemoteBrush.horizontalGradient(colors)
          else RemoteBrush.verticalGradient(colors)
        // A draw layer declares no size modifiers: it fills whatever it is placed in.
        RemoteBox(modifier = modifier.fillMaxSize().background(brush))
      }
      else -> {
        authoring?.ReportUndrawn(node)
        RemoteText(
          text = "Unsupported: ${node.componentId}".rs,
          modifier = modifier,
          color = Color.Red.rc,
          fontSize = 10.sp.toRemoteTextUnit(),
        )
      }
    }
  }
}

/**
 * The alignment every child asks its container for with a [modifierType] modifier, when they agree.
 *
 * `RemoteBox`, `RemoteRow` and `RemoteColumn` align their content as a group, so a child's own
 * alignment becomes the container's argument, which is how the exported Kotlin writes it too.
 */
private fun List<CanvasRenderNode>.sharedAlignment(modifierType: String): String? = map { child ->
  child.node.modifiers
    .mapNotNull { it as? JsonObject }
    .firstOrNull { (it["type"] as? JsonPrimitive)?.contentOrNull == modifierType }
    ?.let { (it["alignment"] as? JsonPrimitive)?.contentOrNull }
}
  .distinct()
  .singleOrNull()

private fun String.horizontal(): RemoteAlignment.Horizontal =
  when (this) {
    "center" -> RemoteAlignment.CenterHorizontally
    "end" -> RemoteAlignment.End
    else -> RemoteAlignment.Start
  }

private fun String.vertical(): RemoteAlignment.Vertical =
  when (this) {
    "top" -> RemoteAlignment.Top
    "bottom" -> RemoteAlignment.Bottom
    else -> RemoteAlignment.CenterVertically
  }

private fun UiBuilderDocument.initialState(): Map<String, String?> =
  stateVariables.mapValues { (_, declaration) ->
    ((declaration as? JsonObject)?.get("initialValue") as? JsonPrimitive)?.contentOrNull
  }

internal fun UiBuilderNode.widgetSize(): WearWidgetScaffoldSize? =
  WearWidgetScaffoldSize.entries.firstOrNull { it.componentId == componentId }

internal fun UiBuilderDocument.playerTheme(): RcPlayerTheme =
  when ((environment["theme"] as? JsonPrimitive)?.contentOrNull) {
    "light" -> RcPlayerTheme.Light
    "dark" -> RcPlayerTheme.Dark
    else -> RcPlayerTheme.System
  }

private fun UiBuilderNode.value(name: String): JsonPrimitive? =
  ((properties[name] as? JsonObject)?.get("value") as? JsonPrimitive)

/** Whether [name] is a state read, a binding or a computed expression rather than a literal. */
private fun UiBuilderNode.isDynamic(name: String): Boolean {
  val wrapper = properties[name] as? JsonObject ?: return false
  val type = (wrapper["type"] as? JsonPrimitive)?.contentOrNull
  return type == "state" || type == "binding" || UiExpressions.isComputed(wrapper)
}

internal fun UiBuilderNode.string(name: String): String = value(name)?.contentOrNull.orEmpty()

/** A `layout/for-each`'s rows: each an object of the arguments its copy of the template binds. */
private fun UiBuilderNode.forEachRows(): List<JsonObject> {
  val data = properties["data"] as? JsonObject ?: return emptyList()
  if ((data["type"] as? JsonPrimitive)?.contentOrNull != "list") return emptyList()
  val values = data["values"] as? JsonArray ?: return emptyList()
  return values.mapNotNull { row ->
    val value = row as? JsonObject ?: return@mapNotNull null
    if ((value["type"] as? JsonPrimitive)?.contentOrNull != "object") return@mapNotNull null
    value["fields"] as? JsonObject
  }
}

private fun UiBuilderNode.number(name: String): Float? = value(name)?.floatOrNull

/**
 * The ring's authored width, or the screen-sized default the export writes when there is none:
 * `largeStrokeWidth` of the window, 8dp under 225dp wide and 12dp otherwise. The library's own
 * default is a flat 12dp, which reads as heavy on a widget-sized ring.
 */
internal fun UiBuilderNode.circularStrokeWidth(): RemoteDp =
  number("strokeWidth")?.rdp
    ?: RemoteProgressIndicatorDefaults.largeStrokeWidth(RemoteConfiguration.windowWidth)

private fun UiBuilderNode.integer(name: String): Int? = value(name)?.intOrNull

private fun UiBuilderNode.boolean(name: String, fallback: Boolean): Boolean =
  value(name)?.booleanOrNull ?: fallback

@Composable
private fun UiBuilderNode.remoteModifier(
  values: DocumentValues,
  row: RemoteRowScope? = null,
  column: RemoteColumnScope? = null,
  collapsibleColumn: RemoteCollapsibleColumnScope? = null,
  collapsibleRow: RemoteCollapsibleRowScope? = null,
  buttonGroup: RemoteButtonGroupScope? = null,
  unrolled: Boolean = false,
): RemoteModifier {
  var result: RemoteModifier = RemoteModifier
  modifiers.forEach { element ->
    val modifier = element as? JsonObject ?: return@forEach
    val type = (modifier["type"] as? JsonPrimitive)?.contentOrNull ?: return@forEach
    fun number(vararg names: String): Float? = names.firstNotNullOfOrNull {
      (modifier[it] as? JsonPrimitive)?.floatOrNull
    }
    // The shape a `clip` names, or a `background` draws in.
    fun shape(): RemoteRoundedCornerShape? =
      (modifier["shape"] as? JsonPrimitive)?.contentOrNull?.let {
        RemoteRoundedCornerShape(namedShapeRadiusDp(it).rdp)
      }
    result =
      when (type) {
        "fillMaxSize" -> result.fillMaxSize()
        "fillMaxWidth" -> result.fillMaxWidth()
        "fillMaxHeight" -> result.fillMaxHeight()
        "width" -> number("widthDp", "value")?.let { result.width(it.rdp) } ?: result
        "height" -> number("heightDp", "value")?.let { result.height(it.rdp) } ?: result
        "size" -> {
          val both = number("sizeDp", "value")
          val width = number("widthDp") ?: both
          val height = number("heightDp") ?: both
          var sized = result
          if (width != null) sized = sized.width(width.rdp)
          if (height != null) sized = sized.height(height.rdp)
          sized
        }
        "padding" -> {
          val all = number("allDp", "value")
          if (all != null) result.padding(all.rdp)
          else
            result.padding(
              start = (number("startDp", "horizontalDp") ?: 0f).rdp,
              top = (number("topDp", "verticalDp") ?: 0f).rdp,
              end = (number("endDp", "horizontalDp") ?: 0f).rdp,
              bottom = (number("bottomDp", "verticalDp") ?: 0f).rdp,
            )
        }
        // A member of the container's scope, as in the exported Kotlin; outside a row or column
        // it means nothing and is dropped rather than failing the preview.
        "weight" -> {
          val weight = number("weight", "value") ?: 1f
          row?.run { result.weight(weight.rf) }
            ?: column?.run { result.weight(weight.rf) }
            ?: collapsibleColumn?.run { result.weight(weight.rf) }
            ?: collapsibleRow?.run { result.weight(weight.rf) }
            ?: buttonGroup?.run { result.weight(weight.rf) }
            ?: result
        }
        // Members of the collapsible scopes, like `weight`; meaningless anywhere else.
        "collapsiblePriority" -> {
          val priority = number("priority") ?: 0f
          collapsibleColumn?.run { result.collapsiblePriority(priority) }
            ?: collapsibleRow?.run { result.collapsiblePriority(priority) }
            ?: result
        }
        // The export writes `animationSpec(Int, Boolean)` because the native lane's
        // alpha19 predates `sharedElement`; the creation fork this preview records with has both,
        // and they
        // lower to the same AnimationSpec operation with the same default motion.
        "sharedElement" -> result.sharedElementFrom(modifier)
        "animateEnterExit" -> result.animateEnterExitFrom(modifier)
        // Each may be computed, and then plays as the expression the export writes.
        "alpha" -> result.alpha(values.float(modifier["alpha"].wrapped()) ?: 1f.rf)
        "rotate" -> result.rotate(values.float(modifier["degrees"].wrapped()) ?: 0f.rf)
        "scale" ->
          result.scale(
            values.float(modifier["scaleX"].wrapped()) ?: 1f.rf,
            values.float(modifier["scaleY"].wrapped()) ?: 1f.rf,
          )
        "zIndex" -> result.zIndex(values.float(modifier["zIndex"].wrapped()) ?: 0f.rf)
        "offset" -> result.offset((number("xDp") ?: 0f).rdp, (number("yDp") ?: 0f).rdp)
        "widthIn" -> result.widthIn(number("minDp")?.rdp, number("maxDp")?.rdp)
        "heightIn" -> result.heightIn(number("minDp")?.rdp, number("maxDp")?.rdp)
        "wrapContentSize" -> result.wrapContentSize()
        "border" -> {
          val color = modifier["color"].modifierColor()?.remoteColor() ?: Color.Transparent.rc
          result.border(
            (number("widthDp") ?: 1f).rdp,
            color,
            shape() ?: RemoteRoundedCornerShape(0f.rdp),
          )
        }
        "clip" -> result.clip(shape() ?: RemoteRoundedCornerShape(0f.rdp))
        "background" -> {
          val color = modifier["color"].modifierColor()?.remoteColor()
          val clipped = shape()?.let { result.clip(it) } ?: result
          color?.let { clipped.background(it) } ?: clipped
        }
        // Read by the parent: a remote container aligns its content as a group (`sharedAlignment`).
        "align",
        "alignVertical",
        "alignHorizontal" -> result
        RemoteModifierVocabulary.TYPE -> result.remoteCall(modifier, values)
        // The device scrolls; an authoring surface drops the scroll.
        "verticalScroll" ->
          if (unrolled) result else result.verticalScroll(rememberRemoteScrollState())
        "horizontalScroll" ->
          if (unrolled) result else result.horizontalScroll(rememberRemoteScrollState())
        else -> error("Unsupported Remote Compose modifier '$type' on ${componentId}")
      }
  }
  return result
}

/**
 * The corner radius a stored shape names: a number of dp, or one of the size words.
 *
 * The words resolve to what the exported Kotlin writes for them (`RemoteContentEmitter`), because
 * that is the widget that ships; the authoring canvas uses the same table so switching between it
 * and a device preview never changes a component's geometry.
 */
internal fun namedShapeRadiusDp(declared: String?): Float =
  when (declared) {
    "large" -> 16f
    "medium" -> 12f
    "small" -> 8f
    else -> declared?.toFloatOrNull() ?: 0f
  }

/**
 * A modifier field — a bare number or a computed wrapper — as the wrapper [DocumentValues] reads.
 */
private fun kotlinx.serialization.json.JsonElement?.wrapped():
  kotlinx.serialization.json.JsonElement? =
  when (this) {
    is JsonPrimitive -> JsonObject(mapOf("type" to JsonPrimitive("float"), "value" to this))
    else -> this
  }

/** A modifier's colour, written either bare or as the `{"type":"color","value":…}` wrapper. */
private fun kotlinx.serialization.json.JsonElement?.modifierColor(): String? =
  when (this) {
    is JsonPrimitive -> contentOrNull
    is JsonObject -> (this["value"] as? JsonPrimitive)?.contentOrNull
    else -> null
  }

@Composable
private fun UiBuilderNode.remoteColor(name: String): RemoteColor? =
  value(name)?.contentOrNull?.remoteColor()

@Composable
private fun String.remoteColor(): RemoteColor? =
  parseColor()?.rc
    ?: when (this) {
      "background" -> RemoteMaterialTheme.colorScheme.background
      "surface" -> RemoteMaterialTheme.colorScheme.surfaceContainer
      "surfaceContainer" -> RemoteMaterialTheme.colorScheme.surfaceContainer
      "surfaceContainerLow" -> RemoteMaterialTheme.colorScheme.surfaceContainerLow
      "surfaceContainerHigh" -> RemoteMaterialTheme.colorScheme.surfaceContainerHigh
      "surfaceContainerHighest" -> RemoteMaterialTheme.colorScheme.surfaceContainerHigh
      "primary" -> RemoteMaterialTheme.colorScheme.primary
      "onPrimary" -> RemoteMaterialTheme.colorScheme.onPrimary
      "tertiary" -> RemoteMaterialTheme.colorScheme.tertiary
      "onTertiary" -> RemoteMaterialTheme.colorScheme.onTertiary
      "onSurface" -> RemoteMaterialTheme.colorScheme.onSurface
      "onSurfaceVariant" -> RemoteMaterialTheme.colorScheme.onSurfaceVariant
      "outlineVariant" -> RemoteMaterialTheme.colorScheme.outlineVariant
      "transparent" -> Color.Transparent.rc
      else -> null
    }

internal fun UiBuilderNode.color(name: String): Color? =
  value(name)?.contentOrNull?.let { word ->
    word.parseColor()
      ?: when (word) {
        "background" -> Color(0xFF1A1110)
        "surface" -> Color(0xFF1A1110)
        "surfaceContainer" -> Color(0xFF2A2220)
        "primary" -> Color(0xFFFFB4A8)
        "onPrimary" -> Color(0xFF561E18)
        "onSurface" -> Color(0xFFF1DFDB)
        "onSurfaceVariant" -> Color(0xFFD8C2BD)
        "tertiary" -> Color(0xFFE7C089)
        "onTertiary" -> Color(0xFF442B03)
        "transparent" -> Color.Transparent
        else -> null
      }
  }

private fun String.parseColor(): Color? = takeIf {
  it.startsWith("#")
}
  ?.removePrefix("#")
  ?.let { hex ->
    runCatching {
      when (hex.length) {
        6 -> (0xFF000000u or hex.toUInt(16)).toLong()
        8 -> hex.toUInt(16).toLong()
        else -> return null
      }
    }
      .getOrNull()
  }
  ?.let(::Color)

private fun UiBuilderNode.textAlign(): RemoteTextAlign? =
  when (string("textAlign").ifEmpty { string("alignment") }) {
    "center" -> RemoteTextAlign.Center
    "end" -> RemoteTextAlign.End
    "justify" -> RemoteTextAlign.Justify
    "start" -> RemoteTextAlign.Start
    else -> null
  }

/**
 * The role a widget container's `themeTextStyle` names, which a text with no `style` of its own is
 * set in. Empty keeps the theme's own, `bodyLarge`.
 */
private val LocalThemeTextRole = staticCompositionLocalOf { "" }

/**
 * The node's `style`, else its theme's default role, else `bodyLarge` — what `RemoteMaterialTheme`
 * provides, and so what the generated widget's unstyled `RemoteText` is set in on the device.
 */
@Composable
private fun UiBuilderNode.textStyle(): RemoteTextStyle =
  textRole(string("style"))
    ?: textRole(LocalThemeTextRole.current)
    ?: RemoteMaterialTheme.typography.bodyLarge

/** [role]'s style, with Material 3's headline roles as Wear's titles, or null for no Wear role. */
@Composable
private fun textRole(role: String): RemoteTextStyle? =
  when (role) {
    "arcLarge" -> RemoteMaterialTheme.typography.arcLarge
    "arcMedium" -> RemoteMaterialTheme.typography.arcMedium
    "arcSmall" -> RemoteMaterialTheme.typography.arcSmall
    "displayLarge" -> RemoteMaterialTheme.typography.displayLarge
    "displayMedium" -> RemoteMaterialTheme.typography.displayMedium
    "displaySmall" -> RemoteMaterialTheme.typography.displaySmall
    "headlineLarge",
    "titleLarge" -> RemoteMaterialTheme.typography.titleLarge
    "headlineMedium",
    "titleMedium" -> RemoteMaterialTheme.typography.titleMedium
    "headlineSmall",
    "titleSmall" -> RemoteMaterialTheme.typography.titleSmall
    "labelLarge" -> RemoteMaterialTheme.typography.labelLarge
    "labelMedium" -> RemoteMaterialTheme.typography.labelMedium
    "labelSmall" -> RemoteMaterialTheme.typography.labelSmall
    "bodyLarge" -> RemoteMaterialTheme.typography.bodyLarge
    "bodyMedium" -> RemoteMaterialTheme.typography.bodyMedium
    "bodySmall" -> RemoteMaterialTheme.typography.bodySmall
    "bodyExtraSmall" -> RemoteMaterialTheme.typography.bodyExtraSmall
    "numeralExtraLarge" -> RemoteMaterialTheme.typography.numeralExtraLarge
    "numeralLarge" -> RemoteMaterialTheme.typography.numeralLarge
    "numeralMedium" -> RemoteMaterialTheme.typography.numeralMedium
    "numeralSmall" -> RemoteMaterialTheme.typography.numeralSmall
    "numeralExtraSmall" -> RemoteMaterialTheme.typography.numeralExtraSmall
    else -> null
  }

private fun UiBuilderNode.boxAlignment(): RemoteAlignment =
  string("contentAlignment").boxAlignment()

private fun String.boxAlignment(): RemoteAlignment =
  when (this) {
    "center" -> RemoteAlignment.Center
    "topCenter" -> RemoteAlignment.TopCenter
    "topEnd" -> RemoteAlignment.TopEnd
    "centerStart" -> RemoteAlignment.CenterStart
    "centerEnd" -> RemoteAlignment.CenterEnd
    "bottomStart" -> RemoteAlignment.BottomStart
    "bottomCenter" -> RemoteAlignment.BottomCenter
    "bottomEnd" -> RemoteAlignment.BottomEnd
    else -> RemoteAlignment.TopStart
  }

/**
 * The node's `fontVariationSettings`, as the generated widget writes them
 * (`RemoteText(fontVariationSettings = …)`): the document carries the axes and the player applies
 * them to the face it resolves ([RegistryTypefaceLoader]).
 */
private fun UiBuilderNode.fontVariationSettings(): RemoteFontVariation.Settings? =
  FontSettings.parseVariations(string(FontSettings.VARIATION_PROPERTY))
    .takeIf { it.isNotEmpty() }
    ?.let { axes ->
      RemoteFontVariation.Settings(axes.map { RemoteFontVariation.Setting(it.tag, it.value.rf) })
    }

/**
 * [this] with the node's `fontFeatureSettings` merged in, as the generated widget writes them:
 * `RemoteText` has no feature parameter, so they ride on the style into the document.
 */
private fun RemoteTextStyle.withFontFeatures(node: UiBuilderNode): RemoteTextStyle =
  FontSettings.formatFeatures(
      FontSettings.parseFeatures(node.string(FontSettings.FEATURE_PROPERTY))
    )
    .takeIf { it.isNotEmpty() }
    ?.let { merge(fontFeatureSettings = it) } ?: this

/**
 * [this] with the node's letter spacing and line height merged in, as the generated widget writes
 * them (`style = ….merge(letterSpacing = …, lineHeight = …)`). Either spelling: remote-m3's own
 * `letterSpacing`/`lineHeight`, or the borrowed `m3/text`'s `…Sp`. Zero writes nothing.
 */
private fun RemoteTextStyle.withSpacing(node: UiBuilderNode): RemoteTextStyle {
  val letterSpacing =
    (node.number("letterSpacing") ?: node.number("letterSpacingSp"))?.takeIf {
      it.isFinite() && it != 0f
    }
  val lineHeight =
    (node.number("lineHeight") ?: node.number("lineHeightSp"))?.takeIf { it.isFinite() && it > 0f }
  if (letterSpacing == null && lineHeight == null) return this
  return merge(
    letterSpacing = letterSpacing?.sp?.toRemoteTextUnit(),
    lineHeight = lineHeight?.sp?.toRemoteTextUnit(),
  )
}

/**
 * The node's `fontFamily`, as the generated widget writes it: a generic family by its own member,
 * any other name as [RemoteFontFamily.Named] for the player to resolve. Null keeps the style's.
 */
private fun UiBuilderNode.remoteFontFamily(): RemoteFontFamily? =
  when (val name = string("fontFamily").trim()) {
    "" -> null
    "default" -> RemoteFontFamily.Default
    "sans-serif" -> RemoteFontFamily.SansSerif
    "serif" -> RemoteFontFamily.Serif
    "monospace" -> RemoteFontFamily.Monospace
    "cursive" -> RemoteFontFamily.Cursive
    else -> RemoteFontFamily.Named(name)
  }

private fun UiBuilderNode.fontWeight(): RemoteFontWeight? =
  when (string("fontWeight")) {
    "thin" -> RemoteFontWeight.Thin
    "light" -> RemoteFontWeight.Light
    "normal" -> RemoteFontWeight.Normal
    "medium" -> RemoteFontWeight.Medium
    "semiBold" -> RemoteFontWeight.SemiBold
    "bold" -> RemoteFontWeight.Bold
    "black" -> RemoteFontWeight.Black
    else -> string("fontWeight").removePrefix("w").toIntOrNull()?.let { RemoteFontWeight(it) }
  }

private fun UiBuilderNode.textOverflow(): RemoteTextOverflow =
  when (string("overflow")) {
    "ellipsis" -> RemoteTextOverflow.Ellipsis
    "visible" -> RemoteTextOverflow.Visible
    else -> RemoteTextOverflow.Clip
  }

private fun UiBuilderNode.horizontalAlignment(): RemoteAlignment.Horizontal =
  when (string("horizontalAlignment")) {
    "center" -> RemoteAlignment.CenterHorizontally
    "end" -> RemoteAlignment.End
    else -> RemoteAlignment.Start
  }

private fun UiBuilderNode.verticalAlignment(): RemoteAlignment.Vertical =
  when (string("verticalAlignment")) {
    "top" -> RemoteAlignment.Top
    "bottom" -> RemoteAlignment.Bottom
    else -> RemoteAlignment.CenterVertically
  }

private fun UiBuilderNode.verticalArrangement(): RemoteArrangement.Vertical =
  when (string("verticalArrangement")) {
    "center" ->
      RemoteArrangement.spacedBy(
        (number("verticalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.CenterVertically,
      )
    "bottom" ->
      RemoteArrangement.spacedBy(
        (number("verticalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.Bottom,
      )
    "spaceBetween" -> RemoteArrangement.SpaceBetween
    "spaceAround" -> RemoteArrangement.SpaceAround
    "spaceEvenly" -> RemoteArrangement.SpaceEvenly
    else ->
      RemoteArrangement.spacedBy(
        (number("verticalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.Top,
      )
  }

private fun UiBuilderNode.horizontalArrangement(): RemoteArrangement.Horizontal =
  when (string("horizontalArrangement")) {
    "center" ->
      RemoteArrangement.spacedBy(
        (number("horizontalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.CenterHorizontally,
      )
    "end" ->
      RemoteArrangement.spacedBy(
        (number("horizontalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.End,
      )
    "spaceBetween" -> RemoteArrangement.SpaceBetween
    "spaceAround" -> RemoteArrangement.SpaceAround
    "spaceEvenly" -> RemoteArrangement.SpaceEvenly
    else ->
      RemoteArrangement.spacedBy(
        (number("horizontalSpacingDp") ?: 0f).rdp,
        RemoteAlignment.Start,
      )
  }

/**
 * `remote-catalog/ui-builder.policy.json`'s default for `remote-m3/remote-icon`'s `imageVector`.
 */
private const val REMOTE_ICON_DEFAULT_KEY = "addCircle"

internal fun UiBuilderNode.remoteIconKey(): String =
  string("imageVector").ifEmpty { REMOTE_ICON_DEFAULT_KEY }

/** A theme role named as a token, read off [this] scheme; null for a name it does not have. */
private fun ee.schimke.composeai.rccreation.wear.material3.RemoteColorScheme.role(
  name: String
): RemoteColor? =
  when (name) {
    "primary" -> primary
    "onPrimary" -> onPrimary
    "primaryContainer" -> primaryContainer
    "onPrimaryContainer" -> onPrimaryContainer
    "secondary" -> secondary
    "onSecondary" -> onSecondary
    "secondaryContainer" -> secondaryContainer
    "onSecondaryContainer" -> onSecondaryContainer
    "tertiary" -> tertiary
    "onTertiary" -> onTertiary
    "tertiaryContainer" -> tertiaryContainer
    "onTertiaryContainer" -> onTertiaryContainer
    "surfaceContainerLow" -> surfaceContainerLow
    "surfaceContainer",
    "surface" -> surfaceContainer
    "surfaceContainerHigh" -> surfaceContainerHigh
    "onSurface" -> onSurface
    "onSurfaceVariant" -> onSurfaceVariant
    "outline" -> outline
    "outlineVariant" -> outlineVariant
    "background" -> background
    "onBackground" -> onBackground
    "error" -> error
    "onError" -> onError
    else -> null
  }
