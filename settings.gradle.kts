pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
    google()
  }
}

dependencyResolutionManagement {
  repositories {
    mavenCentral()
    google()

    // ── The CMP Wear port, GROUP-FENCED ───────────────────────────────────────────────────────
    // `ee.schimke.wearcmp:*` — Wear Compose Material 3 / Foundation compiled for Compose
    // Multiplatform, published to the `wear-compose-cmp-maven` branch of
    // `yschimke/wear-m3-catalog-out` by the port lane of yschimke/wear-m3-catalog. Only the
    // UI-builder adapters and the browser renderer link it (the Wear frame the Remote renderer
    // draws around a document); `:remote-catalog` never does.
    //
    // Fenced to the one group it can legitimately answer for: `ee.schimke.wearcmp` is a coordinate
    // namespace nothing else in this build or on Maven Central uses, so this repository can never
    // satisfy a request for an `androidx.*` or `ee.schimke.composeai` artifact even by accident.
    maven(
      "https://raw.githubusercontent.com/yschimke/wear-m3-catalog-out/wear-compose-cmp-maven/",
    ) {
      name = "wearComposeCmpPort"
      content { includeGroup("ee.schimke.wearcmp") }
    }

    // ── The androidx.dev snapshot lane: OPT-IN, PROBE-ONLY, GROUP-FENCED ────────────────────────
    // `-PremoteSnapshot=<androidx.dev build id | latest>` points the Remote Compose groups at an
    // androidx.dev snapshot for one invocation (`remote-snapshot-probe.yml` uses it to measure the
    // next line before it ships). Absent or blank, every build — CI, the published sheet and the
    // design-parity board — is on the released alphas in `libs.versions.toml`.
    //
    // There is no in-tree pin any more: `remote-material3` alpha17 ships every component the pinned
    // snapshot used to be needed for, so the sheet is reproducible from released artifacts again.
    //
    // The `content` filter keeps the lane SAFE: a settings-level repository is visible to every
    // project, so this one can only ever serve the Remote groups. The version substitution that
    // selects `1.0.0-SNAPSHOT` lives in `remote-catalog/build.gradle.kts`, a second fence that only
    // that module opts in to.
    val remoteSnapshot =
      providers.gradleProperty("remoteSnapshot").orNull?.takeIf { it.isNotBlank() }
    if (remoteSnapshot != null) {
      val path = if (remoteSnapshot == "latest") "latest" else "builds/$remoteSnapshot"
      maven("https://androidx.dev/snapshots/$path/artifacts/repository") {
        content {
          includeGroupByRegex("androidx\\.compose\\.remote.*")
          includeGroupByRegex("androidx\\.wear\\.compose\\.remote.*")
          includeGroupByRegex("androidx\\.glance\\.wear.*")
        }
      }
    }
  }
}

rootProject.name = "remote-m3-catalog"

// Renderer builds consume the renderer SDK from source. Opt in explicitly so ordinary
// catalog builds keep resolving exactly as before:
//
//   ./gradlew :remote-catalog-ui-builder-renderer:rendererArchive \
//     -PcomposeUiBuilderDir=../compose-ui-builder
//
// The synthetic coordinate is intentionally absent from Maven, so asking for a renderer without
// this checkout fails closed rather than silently compiling against a different release.
providers.gradleProperty("composeUiBuilderDir").orNull?.let { path ->
  val directory = file(path).canonicalFile
  require(directory.resolve("settings.gradle.kts").isFile) {
    "-PcomposeUiBuilderDir names $directory, which is not a compose-ui-builder Gradle checkout."
  }
  logger.lifecycle("Composite build: uiBuilder -> $directory")
  includeBuild(directory) {
    dependencySubstitution {
      substitute(module("ee.schimke.composeai:ui-builder-renderer-sdk-source"))
        .using(project(":ui-builder-renderer-sdk"))
    }
  }
}

// Build against an rc-players checkout, for changes that span its player or creation fork and this
// catalog. The players resolve to rc-players' projects instead of the published release:
//
//   ./gradlew -PcomposeUiBuilderDir=../compose-ui-builder -PrcPlayersDir=../rc-players \
//     :remote-catalog-ui-builder-renderer:jvmTest
providers.gradleProperty("rcPlayersDir").orNull?.let { path ->
  val directory = file(path).canonicalFile
  require(directory.resolve("settings.gradle.kts").isFile) {
    "-PrcPlayersDir names $directory, which is not an rc-players Gradle checkout."
  }
  logger.lifecycle("Composite build: rcPlayers -> $directory")
  includeBuild(directory) {
    dependencySubstitution {
      substitute(module("ee.schimke.composeai:rc-players-bom")).using(project(":bom"))
      listOf("trace", "protocol", "runtime", "compose", "embedded").forEach { name ->
        substitute(module("ee.schimke.composeai:rc-player-$name"))
          .using(project(":rc-player-$name"))
      }
      substitute(module("ee.schimke.composeai:third-party-rc-embedded-player"))
        .using(project(":third-party-rc-embedded-player"))
      substitute(module("ee.schimke.composeai:rc-creation-bridge"))
        .using(project(":rc-creation-bridge"))
      listOf("writer", "expression", "compose", "foundation", "wear-material3").forEach { name ->
        substitute(module("ee.schimke.composeai:rc-creation-$name"))
          .using(project(":rc-creation-$name"))
      }
    }
  }
}

// The renderer links the source-only SDK. Keep it outside ordinary catalog builds: without the
// composite there is deliberately no Maven fallback for that coordinate.
if (providers.gradleProperty("composeUiBuilderDir").isPresent) {
  include(":remote-catalog-ui-builder-renderer")
  include(":ui-builder-wear-adapters")
}

// The typed-export pilot: Kotlin adapter definitions on the real Remote Compose composables,
// published as a hidden `remote-m3-typed-pilot` pair beside production `remote-m3` and exported
// through compose-ui-builder's generic `compose-component-records` export. Nothing in ordinary
// discovery, rendering or delivery reads it (docs/design/TYPED_REMOTE_PILOT.md):
//
//   ./gradlew -PtypedRemoteCatalog=true :catalog-typed-adapters:test
//
// It resolves compose-ai-tools 2.52.0 and compose-ui-builder 3.109.0 as RELEASED, pinned in its
// build file. Not as a compose-ai-tools source composite, as wear-m3-catalog's pilot does: that
// build carries the `ee.schimke.composeai.preview` plugin, and putting it on this build's
// classpath breaks `:remote-catalog`'s versioned request for the same plugin ("already on the
// classpath with an unknown version"). The released artifacts are those tags' own outputs.
if (providers.gradleProperty("typedRemoteCatalog").orNull == "true") {
  include(":catalog-typed-adapters")
}

// The Remote Compose rendition of the M3 Wear OS Apps Design Kit — the `remote-m3` system. Its
// Wear Compose sibling, the `wear-m3-catalog` system, lives in yschimke/wear-m3-catalog; the two
// pair component by component through `parallel` (scripts/parallel-map.sh). See
// remote-catalog/build.gradle.kts for why it is on the alpha line with no Compose BOM.
include(":remote-catalog")

// Vendored AndroidX Wear Remote Compose Material 3 samples — the `remote-m3-samples` system.
// See samples/import.json and samples-catalog/build.gradle.kts.
include(":samples-catalog")

// Mobile Launcher Widgets in Remote Compose — the `remote-widgets` system. A second design system,
// not a mode of `remote-m3`: no `remote-material3`, no Glance Wear, and frames sized in launcher
// grid cells. See widget-catalog/build.gradle.kts.
include(":widget-catalog")

include(":remote-wasm")

include(":remote-desktop")

// The shadow catalog: Remote stickers whose body is a UI builder document
// (`uid-stickers/README.md`).
if (providers.gradleProperty("uidStickers").orNull == "true") {
  include(":uid-stickers")
}
