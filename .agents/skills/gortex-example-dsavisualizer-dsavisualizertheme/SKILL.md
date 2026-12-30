---
name: gortex-example-dsavisualizer-dsavisualizertheme
description: "Work in the example/dsavisualizer · DSAVisualizerTheme area — 5 symbols across 2 files (88% cohesion)"
---

# example/dsavisualizer · DSAVisualizerTheme

5 symbols | 2 files | 88% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt`
- `app/src/main/java/com/example/dsavisualizer/ui/theme/Theme.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/main/java/com/example/dsavisualizer/MainActivity.kt` | BubbleSortNotebookPreview |
| `app/src/main/java/com/example/dsavisualizer/ui/theme/Theme.kt` | dynamicColor, content, DSAVisualizerTheme, darkTheme |

## Entry Points

- `app/src/main/java/com/example/dsavisualizer/ui/theme/Theme.kt::DSAVisualizerTheme`

## How to Explore

```
analyze(operation:"communities", id:"community-5")
explore(operation:"context", task:"understand example/dsavisualizer · DSAVisualizerTheme", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/main/java/com/example/dsavisualizer/ui/theme/Theme.kt::DSAVisualizerTheme"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
