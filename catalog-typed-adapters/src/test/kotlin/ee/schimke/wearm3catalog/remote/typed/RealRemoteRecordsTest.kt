package ee.schimke.wearm3catalog.remote.typed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * What [RealRemoteRecords] reads from AndroidX's published Remote Compose: the real composables and
 * the Remote value types their parameters take. Those types are the pilot's central finding — none
 * is a type a projection codec writes — so a library change that moves one fails here first.
 */
class RealRemoteRecordsTest {
  private val records = RealRemoteRecords.records()

  private fun type(component: String, parameter: String): String {
    val p = records.getValue(component).parameters.single { it.name == parameter }
    return p.typeFqn + if (p.nullable) "?" else ""
  }

  @Test
  fun `every real composable is discovered as a library record`() {
    assertEquals(RealRemoteRecords.callables.map { it.name }.toSet(), records.keys)
    assertTrue(records.values.all { it.signatureKnown })
  }

  @Test
  fun `every value RemoteText takes is a Remote type`() {
    val state = RealRemoteRecords.STATE
    assertEquals("$state.RemoteString", type("RemoteText", "text"))
    assertEquals("$state.RemoteColor?", type("RemoteText", "color"))
    assertEquals("$state.RemoteTextUnit?", type("RemoteText", "fontSize"))
    assertEquals(
      "androidx.compose.remote.creation.compose.text.RemoteTextStyle",
      type("RemoteText", "style"),
    )
  }

  @Test
  fun `every modifier is a RemoteModifier, not Compose's Modifier`() {
    for (name in records.keys) {
      assertEquals("${RealRemoteRecords.MODIFIER}.RemoteModifier", type(name, "modifier"), name)
    }
  }

  @Test
  fun `a button's click is a Remote Action, not a callback`() {
    assertEquals(
      "androidx.compose.remote.creation.compose.action.RemoteAction",
      type("RemoteButton", "onClick"),
    )
    // The content overload of three; the other two add a container painter.
    assertEquals(3, records.getValue("RemoteButton").overloads.size)
  }

  /**
   * Since `1.0.0-alpha25`, `RemoteBox`'s content is a `RemoteBoxScope.() -> Unit`: a child can
   * align itself from its own scope rather than the box hoisting it into `contentAlignment`.
   */
  @Test
  fun `a box's content is a RemoteBoxScope slot`() {
    val content = records.getValue("RemoteBox").parameters.single { it.name == "content" }
    assertEquals("${RealRemoteRecords.LAYOUT}.RemoteBoxScope", content.composableSlotReceiver)
  }

  @Test
  fun `a column's spacing takes a RemoteDp, not a Dp`() {
    val spacedBy =
      RealRemoteRecords.factories().filter {
        it.callableFqn == "${RealRemoteRecords.LAYOUT}.RemoteArrangement.spacedBy" &&
          it.parameters.size == 1
      }
    assertEquals(
      setOf("${RealRemoteRecords.STATE}.RemoteDp", "${RealRemoteRecords.STATE}.RemoteFloat"),
      spacedBy.map { it.parameters.single().typeFqn }.toSet(),
    )
  }

  @Test
  fun `the Remote value wrappers are top-level factories`() {
    // `"…".rs` is `RemoteString`'s, which is `@RestrictTo(LIBRARY_GROUP)`. In alpha24+,
    // `RemoteColor(Int)` and `RemoteString(String)` moved from `Companion.invoke` to top-level
    // functions in `remote-creation-expression`. `RemoteColor`'s one-argument wrapper takes a
    // `@ColorInt` ARGB `Int`, not Compose's `Color` (`Color(…).rc` is an extension in
    // `RemoteColorCompose.kt`).
    val colorFactory =
      Class.forName("${RealRemoteRecords.STATE}.RemoteColorKt")
        .getMethod("RemoteColor", Int::class.javaPrimitiveType)
    assertEquals("${RealRemoteRecords.STATE}.RemoteColor", colorFactory.returnType.name)
    val stringFactory =
      Class.forName("${RealRemoteRecords.STATE}.RemoteStringKt")
        .getMethod("RemoteString", String::class.java)
    assertEquals("${RealRemoteRecords.STATE}.RemoteString", stringFactory.returnType.name)
  }
}
