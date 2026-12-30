---
name: gortex-example-dsavisualizer-legenditem
description: "Work in the example/dsavisualizer · LegendItem area — 5 symbols across 1 files (86% cohesion)"
---

# example/dsavisualizer · LegendItem

5 symbols | 1 files | 86% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/main/java/com/example/dsavisualizer/MainActivity.kt` | LegendItem, BubbleSortNotebookScreen, modifier, color, label |

## Entry Points

- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt::BubbleSortNotebookScreen`
- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt::LegendItem`

## How to Explore

```
analyze(operation:"communities", id:"community-1")
explore(operation:"context", task:"understand example/dsavisualizer · LegendItem", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/main/java/com/example/dsavisualizer/MainActivity.kt::BubbleSortNotebookScreen"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
