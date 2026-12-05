## The task

All lights turn green at the same moments; light `i` stays green for `lights[i]` seconds of each `period`. Each car picks any light. A car arriving at
time `t` with `r = t mod period` waits 0 if `r` is inside the green phase, otherwise `period − r`. Minimise the largest wait.

## Background

**One light suits everyone.** Cars do not block each other, so each car just picks its best light. All greens start together, so the longest green phase
covers every moment any other green covers. Every car picks that light, and the answer is the largest wait under it.

## Approaches

### 1. Each car can choose its own light and every light starts green at the same moment, so the light with the longest green phase is best for every car; the answer is the largest wait under that light

**Complexity.** O(L + A).

<!-- code: longest_green -->

## The general form

*Independent choices with a shared best option: find it once, then evaluate.*

- 4025 Minimize the Maximum Waiting Time at Synchronized Traffic Lights.
- 1550 Three Consecutive Odds.

## Edge cases

- Every car arrives during green (0).

## Related problems

- 2651.
