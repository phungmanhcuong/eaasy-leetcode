## The task

For every window of `k` numbers: if the numbers go up by exactly 1 each step, its *power* is its largest (last) number; otherwise −1.

## Background

**Track a run of +1 steps.** Keep how many numbers in a row end at `i` with each step being +1. The window ending at `i` qualifies when that
run is at least `k` long.

## Approaches

### 1. A window is consecutive and sorted exactly when every step inside it is +1; keep the length of the current +1 run, and a window ending at i has power nums[i] if that run covers it

**Complexity.** O(n).

<!-- code: step_run -->

## The general form

*"Does this window follow a step rule?": the length of the rule-following run ending here.*

- 3254 Find the Power of K-Size Subarrays I.
- 3255 Find the Power of K-Size Subarrays II.

## Edge cases

- `k = 1` (every number is its own power).

## Related problems

- 3255.
