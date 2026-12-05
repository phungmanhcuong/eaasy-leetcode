## The task

Pick a positive starting value. Adding the numbers one by one, the running total must never drop below 1.
Return the smallest starting value that works.

## Background

**Only the lowest point matters.** The running total is `start + prefix sum`. It must be at least 1 at its
lowest point, so

```text
start = 1 − (lowest prefix sum)          with the lowest prefix sum taken as at most 0
```

(Counting 0 as the "before any step" value makes the start at least 1, as required.)

**Related:** 134 (gas station), 1094 (running load).

## Approaches

### 1. The start value must keep every running total at least 1: start = 1 - (lowest prefix sum), but at least 1

**Complexity.** O(n).

<!-- code: lowest_prefix -->

## The general form

*Keep a running total above a level: look at its lowest prefix.*

- 1413 Minimum Value to Get Positive Step by Step Sum.
- 134 Gas Station.

## Edge cases

- All positive (1).
- A large dip at the end.

## Related problems

- 134.
