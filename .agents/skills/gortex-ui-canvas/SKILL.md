---
name: gortex-ui-canvas
description: "Work in the ui/canvas area — 3 symbols across 1 files (76% cohesion)"
---

# ui/canvas

3 symbols | 1 files | 76% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/main/java/com/example/dsavisualizer/ui/canvas/NotebookArrayCanvas.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/main/java/com/example/dsavisualizer/ui/canvas/NotebookArrayCanvas.kt` | modifier, step, NotebookArrayCanvas |

## Entry Points

- `app/src/main/java/com/example/dsavisualizer/ui/canvas/NotebookArrayCanvas.kt::NotebookArrayCanvas`

## How to Explore

```
analyze(operation:"communities", id:"community-4")
explore(operation:"context", task:"understand ui/canvas", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/main/java/com/example/dsavisualizer/ui/canvas/NotebookArrayCanvas.kt::NotebookArrayCanvas"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
