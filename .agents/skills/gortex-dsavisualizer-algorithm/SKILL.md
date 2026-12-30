---
name: gortex-dsavisualizer-algorithm
description: "Work in the dsavisualizer/algorithm area — 4 symbols across 1 files (100% cohesion)"
---

# dsavisualizer/algorithm

4 symbols | 1 files | 100% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt` | `early snapshots are not mutated by later swaps`, `handles empty and single-element lists`, `sorts array and ends with finished step`, BubbleSortTest |

## Entry Points

- `app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt::BubbleSortTest.`handles empty and single-element lists``
- `app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt::BubbleSortTest.`sorts array and ends with finished step``
- `app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt::BubbleSortTest.`early snapshots are not mutated by later swaps``

## How to Explore

```
analyze(operation:"communities", id:"community-7")
explore(operation:"context", task:"understand dsavisualizer/algorithm", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/test/java/com/example/dsavisualizer/algorithm/BubbleSortTest.kt::BubbleSortTest.`handles empty and single-element lists`"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
