package ee.schimke.catalog.typed

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.JsonUnquotedLiteral
import kotlinx.serialization.json.buildJsonObject

// The Remote JSON recipes `remote-catalog/ui-builder.policy.json` declares as `remoteJson`
// (docs/REMOTE_JSON_RECIPES.md), transcribed so `AuthoredPolicyTest` holds the two equal. Numbers
// are
// unquoted literals so they compare as written.
@OptIn(ExperimentalSerializationApi::class)
internal fun policyRemoteJson(): JsonElement = buildJsonObject {
  put("schema", JsonPrimitive("compose-ui-builder-remote-json-recipes/v1"))
  put(
    "library",
    JsonPrimitive(
      "androidx.wear.compose.remote:remote-material3 1.0.0-alpha17 on androidx.compose.remote 1.0.0-alpha25, default RemoteMaterialTheme",
    ),
  )
  put(
    "evidence",
    JsonPrimitive(
      "Each recipe restates what the library component writes, read from native captures of the real component and compared in the player (docs/REMOTE_JSON_RECIPES.md).",
    ),
  )
  put(
    "colors",
    buildJsonObject {
      put(
        "surfaceContainer",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.surfaceContainer"))
          put("value", JsonPrimitive("#FF332E3C"))
        },
      )
      put(
        "primaryContainer",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.primaryContainer"))
          put("value", JsonPrimitive("#FF4D3D76"))
        },
      )
      put(
        "primary",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.primary"))
          put("value", JsonPrimitive("#FFE9DDFF"))
        },
      )
      put(
        "outline",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.outline"))
          put("value", JsonPrimitive("#FF948F9A"))
        },
      )
      put(
        "onSurface",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.onSurface"))
          put("value", JsonPrimitive("#FFF6EDFF"))
        },
      )
      put(
        "onPrimaryContainer",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.onPrimaryContainer"))
          put("value", JsonPrimitive("#FFF6EDFF"))
        },
      )
      put(
        "onSurfaceVariant",
        buildJsonObject {
          put("name", JsonPrimitive("USER:WearM3.onSurfaceVariant"))
          put("value", JsonPrimitive("#FFCAC4D0"))
        },
      )
      put(
        "transparent",
        buildJsonObject {
          put("name", JsonPrimitive("__rc_transparent"))
          put("value", JsonPrimitive("#00000000"))
        },
      )
    },
  )
  put(
    "recipes",
    buildJsonObject {
      put(
        "remote-m3/remote-text",
        buildJsonObject {
          put("component", JsonPrimitive("androidx.wear.compose.remote.material3.RemoteText"))
          put(
            "properties",
            buildJsonObject {
              put("text", JsonPrimitive("string"))
              put("style", JsonPrimitive("enum"))
              put("maxLines", JsonPrimitive("int"))
            },
          )
          put(
            "body",
            buildJsonObject {
              put("type", JsonPrimitive("text"))
              put(
                "value",
                buildJsonObject {
                  put("${'$'}text", JsonPrimitive("text"))
                },
              )
              put(
                "${'$'}spread",
                buildJsonObject {
                  put("${'$'}switch", JsonPrimitive("style"))
                  put(
                    "cases",
                    buildJsonObject {
                      put(
                        "titleLarge",
                        buildJsonObject {
                          put(
                            "fontSize",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("18"))
                            },
                          )
                          put("fontWeight", JsonUnquotedLiteral("500"))
                          put("letterSpacing", JsonUnquotedLiteral("0.011111111"))
                          put("lineHeightMultiplier", JsonUnquotedLiteral("1.1111112"))
                          put(
                            "fontAxisValues",
                            JsonArray(
                              listOf(
                                JsonUnquotedLiteral("110"),
                                JsonUnquotedLiteral("500"),
                                JsonUnquotedLiteral("1"),
                              ),
                            ),
                          )
                        },
                      )
                      put(
                        "titleMedium",
                        buildJsonObject {
                          put(
                            "fontSize",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("16"))
                            },
                          )
                          put("fontWeight", JsonUnquotedLiteral("550"))
                          put("letterSpacing", JsonUnquotedLiteral("0.025"))
                          put("lineHeightMultiplier", JsonUnquotedLiteral("1.125"))
                          put(
                            "fontAxisValues",
                            JsonArray(
                              listOf(
                                JsonUnquotedLiteral("110"),
                                JsonUnquotedLiteral("550"),
                                JsonUnquotedLiteral("1"),
                              ),
                            ),
                          )
                        },
                      )
                      put(
                        "bodyLarge",
                        buildJsonObject {
                          put(
                            "fontSize",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("16"))
                            },
                          )
                          put("fontWeight", JsonUnquotedLiteral("450"))
                          put("letterSpacing", JsonUnquotedLiteral("0.025"))
                          put("lineHeightMultiplier", JsonUnquotedLiteral("1.125"))
                          put(
                            "fontAxisValues",
                            JsonArray(
                              listOf(
                                JsonUnquotedLiteral("110"),
                                JsonUnquotedLiteral("450"),
                                JsonUnquotedLiteral("1"),
                              ),
                            ),
                          )
                        },
                      )
                      put(
                        "bodyMedium",
                        buildJsonObject {
                          put(
                            "fontSize",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("14"))
                            },
                          )
                          put("fontWeight", JsonUnquotedLiteral("450"))
                          put("letterSpacing", JsonUnquotedLiteral("0.028571429"))
                          put("lineHeightMultiplier", JsonUnquotedLiteral("1.1428572"))
                          put(
                            "fontAxisValues",
                            JsonArray(
                              listOf(
                                JsonUnquotedLiteral("110"),
                                JsonUnquotedLiteral("450"),
                                JsonUnquotedLiteral("1"),
                              ),
                            ),
                          )
                        },
                      )
                      put(
                        "labelMedium",
                        buildJsonObject {
                          put(
                            "fontSize",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("15"))
                            },
                          )
                          put("fontWeight", JsonUnquotedLiteral("500"))
                          put("letterSpacing", JsonUnquotedLiteral("0.026666667"))
                          put("lineHeightMultiplier", JsonUnquotedLiteral("1.2"))
                          put(
                            "fontAxisValues",
                            JsonArray(
                              listOf(
                                JsonUnquotedLiteral("110"),
                                JsonUnquotedLiteral("500"),
                                JsonUnquotedLiteral("1"),
                              ),
                            ),
                          )
                        },
                      )
                    },
                  )
                  put("default", JsonPrimitive("bodyLarge"))
                },
              )
              put("fontFamily", JsonPrimitive("google:Roboto Flex"))
              put(
                "fontAxis",
                JsonArray(
                  listOf(
                    JsonPrimitive("wdth"),
                    JsonPrimitive("wght"),
                    JsonPrimitive("pnum"),
                  ),
                ),
              )
              put(
                "color",
                buildJsonObject {
                  put("${'$'}context", JsonPrimitive("contentColor"))
                  put("default", JsonPrimitive("#FFFFFFFF"))
                },
              )
              put(
                "maxLines",
                buildJsonObject {
                  put("${'$'}int", JsonPrimitive("maxLines"))
                  put(
                    "default",
                    buildJsonObject {
                      put("${'$'}context", JsonPrimitive("maxLines"))
                    },
                  )
                },
              )
              put(
                "overflow",
                buildJsonObject {
                  put("${'$'}context", JsonPrimitive("overflow"))
                },
              )
              put(
                "modifiers",
                JsonArray(
                  listOf(
                    buildJsonObject {
                      put("${'$'}modifiers", JsonPrimitive("authored"))
                    },
                  ),
                ),
              )
            },
          )
        },
      )
      put(
        "remote-m3/remote-card",
        buildJsonObject {
          put("component", JsonPrimitive("androidx.wear.compose.remote.material3.RemoteCard"))
          put(
            "gaps",
            JsonArray(
              listOf(
                JsonPrimitive(
                  "The card's own no-op click is written only when the design binds click.",
                ),
                JsonPrimitive(
                  "The container is a clipped background rather than a drawn round rect: the same shape while the card is at least 52dp tall (it is at least 64dp), with different corner anti-aliasing.",
                ),
              ),
            ),
          )
          put("properties", JsonObject(emptyMap()))
          put(
            "slots",
            buildJsonObject {
              put(
                "content",
                buildJsonObject {
                  put("axis", JsonPrimitive("column"))
                  put(
                    "context",
                    buildJsonObject {
                      put("contentColor", JsonPrimitive("@colors.{{color:onSurfaceVariant}}"))
                    },
                  )
                },
              )
            },
          )
          put(
            "events",
            buildJsonObject {
              put("click", JsonObject(emptyMap()))
            },
          )
          put(
            "body",
            buildJsonObject {
              put("type", JsonPrimitive("column"))
              put("horizontalAlignment", JsonPrimitive("start"))
              put("verticalAlignment", JsonPrimitive("top"))
              put(
                "modifiers",
                JsonArray(
                  listOf(
                    buildJsonObject {
                      put("${'$'}modifiers", JsonPrimitive("authored"))
                    },
                    buildJsonObject {
                      put(
                        "heightIn",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("64"))
                            },
                            JsonPrimitive("max"),
                          ),
                        ),
                      )
                    },
                    buildJsonObject {
                      put(
                        "clip",
                        buildJsonObject {
                          put("type", JsonPrimitive("roundedRect"))
                          put(
                            "radius",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("26"))
                            },
                          )
                        },
                      )
                    },
                    buildJsonObject {
                      put("background", JsonPrimitive("@colors.{{color:surfaceContainer}}"))
                    },
                    buildJsonObject {
                      put("${'$'}event", JsonPrimitive("click"))
                    },
                    buildJsonObject {
                      put(
                        "padding",
                        buildJsonObject {
                          put(
                            "start",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("12"))
                            },
                          )
                          put(
                            "top",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("12"))
                            },
                          )
                          put(
                            "end",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("12"))
                            },
                          )
                          put(
                            "bottom",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("12"))
                            },
                          )
                        },
                      )
                    },
                  ),
                ),
              )
              put(
                "children",
                JsonArray(
                  listOf(
                    buildJsonObject {
                      put("${'$'}slot", JsonPrimitive("content"))
                    },
                  ),
                ),
              )
            },
          )
        },
      )
      put(
        "remote-m3/remote-switch-button",
        buildJsonObject {
          put(
            "component",
            JsonPrimitive("androidx.wear.compose.remote.material3.RemoteSwitchButton"),
          )
          put(
            "gaps",
            JsonArray(
              listOf(
                JsonPrimitive(
                  "No merged SWITCH semantics: the authoring JSON's semantics modifier has no role or merge mode.",
                ),
                JsonPrimitive(
                  "The container is a clipped background rather than a drawn round rect, with different corner anti-aliasing.",
                ),
                JsonPrimitive(
                  "The track geometry is written as folded constants rather than the component's chain of float expressions.",
                ),
              ),
            ),
          )
          put(
            "properties",
            buildJsonObject {
              put("checked", JsonPrimitive("bool"))
            },
          )
          put(
            "slots",
            buildJsonObject {
              put(
                "label",
                buildJsonObject {
                  put("axis", JsonPrimitive("row"))
                  put(
                    "context",
                    buildJsonObject {
                      put("contentColor", JsonPrimitive("@colors.{{local:label}}"))
                      put("maxLines", JsonUnquotedLiteral("3"))
                      put("overflow", JsonPrimitive("ellipsis"))
                    },
                  )
                },
              )
              put(
                "icon",
                buildJsonObject {
                  put("empty", JsonPrimitive(true))
                },
              )
              put(
                "secondaryLabel",
                buildJsonObject {
                  put("empty", JsonPrimitive(true))
                },
              )
            },
          )
          put(
            "events",
            buildJsonObject {
              put(
                "checkedChange",
                buildJsonObject {
                  put("writesBack", JsonPrimitive("checked"))
                },
              )
            },
          )
          put(
            "declare",
            JsonArray(
              listOf(
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:container}}"))
                  put("from", JsonPrimitive("@colors.{{color:surfaceContainer}}"))
                  put("to", JsonPrimitive("@colors.{{color:primaryContainer}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:label}}"))
                  put("from", JsonPrimitive("@colors.{{color:onSurface}}"))
                  put("to", JsonPrimitive("@colors.{{color:onPrimaryContainer}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:track}}"))
                  put("from", JsonPrimitive("@colors.{{color:surfaceContainer}}"))
                  put("to", JsonPrimitive("@colors.{{color:primary}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:trackBorder}}"))
                  put("from", JsonPrimitive("@colors.{{color:outline}}"))
                  put("to", JsonPrimitive("@colors.{{color:primary}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:thumb}}"))
                  put("from", JsonPrimitive("@colors.{{color:outline}}"))
                  put("to", JsonPrimitive("@colors.{{color:primaryContainer}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
                buildJsonObject {
                  put("type", JsonPrimitive("colorTween"))
                  put("name", JsonPrimitive("{{local:check}}"))
                  put("from", JsonPrimitive("@colors.{{color:transparent}}"))
                  put("to", JsonPrimitive("@colors.{{color:primary}}"))
                  put(
                    "fraction",
                    buildJsonObject {
                      put("${'$'}fraction", JsonPrimitive("checked"))
                    },
                  )
                },
              ),
            ),
          )
          put(
            "body",
            buildJsonObject {
              put("type", JsonPrimitive("row"))
              put("horizontalAlignment", JsonPrimitive("start"))
              put("verticalAlignment", JsonPrimitive("center"))
              put(
                "modifiers",
                JsonArray(
                  listOf(
                    buildJsonObject {
                      put("${'$'}modifiers", JsonPrimitive("authored"))
                    },
                    buildJsonObject {
                      put("fillMaxWidth", JsonUnquotedLiteral("1.0"))
                    },
                    buildJsonObject {
                      put(
                        "heightIn",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("52"))
                            },
                            JsonPrimitive("max"),
                          ),
                        ),
                      )
                    },
                    buildJsonObject {
                      put(
                        "clip",
                        buildJsonObject {
                          put("type", JsonPrimitive("roundedRect"))
                          put(
                            "radius",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("26"))
                            },
                          )
                        },
                      )
                    },
                    buildJsonObject {
                      put("background", JsonPrimitive("@colors.{{local:container}}"))
                    },
                    buildJsonObject {
                      put("${'$'}event", JsonPrimitive("checkedChange"))
                    },
                    buildJsonObject {
                      put(
                        "padding",
                        buildJsonObject {
                          put(
                            "start",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("14"))
                            },
                          )
                          put(
                            "top",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("8"))
                            },
                          )
                          put(
                            "end",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("14"))
                            },
                          )
                          put(
                            "bottom",
                            buildJsonObject {
                              put("${'$'}dp", JsonUnquotedLiteral("8"))
                            },
                          )
                        },
                      )
                    },
                  ),
                ),
              )
              put(
                "children",
                JsonArray(
                  listOf(
                    buildJsonObject {
                      put("type", JsonPrimitive("column"))
                      put("horizontalAlignment", JsonPrimitive("start"))
                      put("verticalAlignment", JsonPrimitive("top"))
                      put(
                        "modifiers",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put("weight", JsonUnquotedLiteral("1.0"))
                            },
                          ),
                        ),
                      )
                      put(
                        "children",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put("type", JsonPrimitive("row"))
                              put("horizontalAlignment", JsonPrimitive("start"))
                              put("verticalAlignment", JsonPrimitive("top"))
                              put("modifiers", JsonArray(emptyList()))
                              put(
                                "children",
                                JsonArray(
                                  listOf(
                                    buildJsonObject {
                                      put("${'$'}slot", JsonPrimitive("label"))
                                    },
                                  ),
                                ),
                              )
                            },
                          ),
                        ),
                      )
                    },
                    buildJsonObject {
                      put("type", JsonPrimitive("box"))
                      put("horizontalAlignment", JsonPrimitive("start"))
                      put("verticalAlignment", JsonPrimitive("top"))
                      put(
                        "modifiers",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put(
                                "width",
                                buildJsonObject {
                                  put("${'$'}dp", JsonUnquotedLiteral("6"))
                                },
                              )
                            },
                            buildJsonObject {
                              put(
                                "height",
                                buildJsonObject {
                                  put("${'$'}dp", JsonUnquotedLiteral("6"))
                                },
                              )
                            },
                          ),
                        ),
                      )
                    },
                    buildJsonObject {
                      put("type", JsonPrimitive("box"))
                      put("horizontalAlignment", JsonPrimitive("center"))
                      put("verticalAlignment", JsonPrimitive("center"))
                      put("modifiers", JsonArray(emptyList()))
                      put(
                        "children",
                        JsonArray(
                          listOf(
                            buildJsonObject {
                              put("type", JsonPrimitive("canvas"))
                              put(
                                "modifiers",
                                JsonArray(
                                  listOf(
                                    buildJsonObject {
                                      put(
                                        "width",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("32"))
                                        },
                                      )
                                    },
                                    buildJsonObject {
                                      put(
                                        "height",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("24"))
                                        },
                                      )
                                    },
                                  ),
                                ),
                              )
                              put(
                                "commands",
                                JsonArray(
                                  listOf(
                                    buildJsonObject {
                                      put("type", JsonPrimitive("paint"))
                                      put(
                                        "ops",
                                        JsonArray(
                                          listOf(
                                            buildJsonObject {
                                              put("color", JsonPrimitive("@colors.{{local:track}}"))
                                            },
                                            buildJsonObject {
                                              put("style", JsonPrimitive("fill"))
                                            },
                                            buildJsonObject {
                                              put("strokeWidth", JsonUnquotedLiteral("0"))
                                            },
                                          ),
                                        ),
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("drawRoundRect"))
                                      put("left", JsonUnquotedLiteral("0"))
                                      put(
                                        "top",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("1"))
                                        },
                                      )
                                      put(
                                        "right",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("32"))
                                        },
                                      )
                                      put(
                                        "bottom",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("23"))
                                        },
                                      )
                                      put(
                                        "rx",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("11"))
                                        },
                                      )
                                      put(
                                        "ry",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("11"))
                                        },
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("paint"))
                                      put(
                                        "ops",
                                        JsonArray(
                                          listOf(
                                            buildJsonObject {
                                              put(
                                                "color",
                                                JsonPrimitive("@colors.{{local:trackBorder}}"),
                                              )
                                            },
                                            buildJsonObject {
                                              put("style", JsonPrimitive("stroke"))
                                            },
                                            buildJsonObject {
                                              put(
                                                "strokeWidth",
                                                buildJsonObject {
                                                  put("${'$'}dp", JsonUnquotedLiteral("2"))
                                                },
                                              )
                                            },
                                          ),
                                        ),
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("drawRoundRect"))
                                      put(
                                        "left",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("1"))
                                        },
                                      )
                                      put(
                                        "top",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("2"))
                                        },
                                      )
                                      put(
                                        "right",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("31"))
                                        },
                                      )
                                      put(
                                        "bottom",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("22"))
                                        },
                                      )
                                      put(
                                        "rx",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("10"))
                                        },
                                      )
                                      put(
                                        "ry",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("10"))
                                        },
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("paint"))
                                      put(
                                        "ops",
                                        JsonArray(
                                          listOf(
                                            buildJsonObject {
                                              put("color", JsonPrimitive("@colors.{{local:thumb}}"))
                                            },
                                            buildJsonObject {
                                              put("style", JsonPrimitive("fill"))
                                            },
                                            buildJsonObject {
                                              put("strokeWidth", JsonUnquotedLiteral("0"))
                                            },
                                          ),
                                        ),
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("drawCircle"))
                                      put(
                                        "cx",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("lerp(11, 21, {{fraction:checked}})"),
                                          )
                                        },
                                      )
                                      put(
                                        "cy",
                                        buildJsonObject {
                                          put("${'$'}dp", JsonUnquotedLiteral("12"))
                                        },
                                      )
                                      put(
                                        "radius",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("lerp(6, 9, {{fraction:checked}})"),
                                          )
                                        },
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("paint"))
                                      put(
                                        "ops",
                                        JsonArray(
                                          listOf(
                                            buildJsonObject {
                                              put("color", JsonPrimitive("@colors.{{local:check}}"))
                                            },
                                            buildJsonObject {
                                              put("style", JsonPrimitive("stroke"))
                                            },
                                            buildJsonObject {
                                              put(
                                                "strokeWidth",
                                                buildJsonObject {
                                                  put(
                                                    "${'$'}dp",
                                                    JsonPrimitive("2 * {{fraction:checked}}"),
                                                  )
                                                },
                                              )
                                            },
                                          ),
                                        ),
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("drawLine"))
                                      put(
                                        "x1",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive(
                                              "lerp(11, 21, {{fraction:checked}}) - 4.6 * {{fraction:checked}}",
                                            ),
                                          )
                                        },
                                      )
                                      put(
                                        "y1",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("12 + {{fraction:checked}}"),
                                          )
                                        },
                                      )
                                      put(
                                        "x2",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive(
                                              "lerp(11, 21, {{fraction:checked}}) - 2.1 * {{fraction:checked}}",
                                            ),
                                          )
                                        },
                                      )
                                      put(
                                        "y2",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("12 + 3.5 * {{fraction:checked}}"),
                                          )
                                        },
                                      )
                                    },
                                    buildJsonObject {
                                      put("type", JsonPrimitive("drawLine"))
                                      put(
                                        "x1",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive(
                                              "lerp(11, 21, {{fraction:checked}}) - 2.1 * {{fraction:checked}}",
                                            ),
                                          )
                                        },
                                      )
                                      put(
                                        "y1",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("12 + 3.5 * {{fraction:checked}}"),
                                          )
                                        },
                                      )
                                      put(
                                        "x2",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive(
                                              "lerp(11, 21, {{fraction:checked}}) + 4.5 * {{fraction:checked}}",
                                            ),
                                          )
                                        },
                                      )
                                      put(
                                        "y2",
                                        buildJsonObject {
                                          put(
                                            "${'$'}dp",
                                            JsonPrimitive("12 - 2.9 * {{fraction:checked}}"),
                                          )
                                        },
                                      )
                                    },
                                  ),
                                ),
                              )
                            },
                          ),
                        ),
                      )
                    },
                  ),
                ),
              )
            },
          )
        },
      )
    },
  )
}
