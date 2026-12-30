---
name: gortex-example-dsavisualizer-sortstep
description: "Work in the example/dsavisualizer · SortStep area — 10 symbols across 2 files (97% cohesion)"
---

# example/dsavisualizer · SortStep

10 symbols | 2 files | 97% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/main/java/com/example/dsavisualizer/algorithm/BubbleSort.kt`
- `app/src/main/java/com/example/dsavisualizer/model/SortStep.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/main/java/com/example/dsavisualizer/algorithm/BubbleSort.kt` | input, bubbleSortWithSteps |
| `app/src/main/java/com/example/dsavisualizer/model/SortStep.kt` | SortStep, component6, component4, copy, component2, ... |

## Entry Points

- `app/src/main/java/com/example/dsavisualizer/algorithm/BubbleSort.kt::bubbleSortWithSteps`
- `app/src/main/java/com/example/dsavisualizer/model/SortStep.kt::SortStep.component1`

## How to Explore

```
analyze(operation:"communities", id:"community-3")
explore(operation:"context", task:"understand example/dsavisualizer · SortStep", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/main/java/com/example/dsavisualizer/algorithm/BubbleSort.kt::bubbleSortWithSteps"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
