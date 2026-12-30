---
name: gortex-example-dsavisualizer-oncreate
description: "Work in the example/dsavisualizer · onCreate area — 3 symbols across 1 files (88% cohesion)"
---

# example/dsavisualizer · onCreate

3 symbols | 1 files | 88% cohesion

## When to Use

Use this skill when working on files in:
- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt`

## Key Files

| File | Symbols |
|------|---------|
| `app/src/main/java/com/example/dsavisualizer/MainActivity.kt` | onCreate, MainActivity, savedInstanceState |

## Entry Points

- `app/src/main/java/com/example/dsavisualizer/MainActivity.kt::MainActivity.onCreate`

## How to Explore

```
analyze(operation:"communities", id:"community-2")
explore(operation:"context", task:"understand example/dsavisualizer · onCreate", format:"gcx")
relations(operation:"usages", target:{symbol:"app/src/main/java/com/example/dsavisualizer/MainActivity.kt::MainActivity.onCreate"}, format:"gcx")
```

_`format: "gcx"` returns the [GCX1 compact wire format](../../docs/wire-format.md) — round-trippable, ~27% fewer tokens than JSON. Drop it for JSON output; agents using `@gortex/wire` or the Go `github.com/gortexhq/gcx-go` package decode either._
