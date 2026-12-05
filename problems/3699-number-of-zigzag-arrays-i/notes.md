## The task

Count arrays of length `n` with values from `l` to `r` where the steps go up and down in turn (never two ups or two downs in a row, never equal
neighbours). Return the count modulo 10⁹ + 7.

## Background

**State: last value and last direction.** `up[v]` counts arrays ending at `v` with a step up; `down[v]` with a step down.

**The next step must turn.** A new step up to `v` follows an array whose last step went down and whose last value is below `v`: a prefix sum of
`down`. A step down to `v` uses a suffix sum of `up`.

## Approaches

### 1. Count arrays by their last value and whether the last step went up or down; the next step must go the other way, so new 'up' counts at v add up the 'down' counts below v, and new 'down' counts add up the 'up' counts above v (prefix sums)

**Complexity.** O(n · m) for `m = r − l + 1` values.

<!-- code: up_down_counts -->

## The general form

*Counting sequences with alternating steps: DP over (last value, last direction) with prefix sums.*

- 3699 Number of ZigZag Arrays I.
- 3700 Number of ZigZag Arrays II.

## Edge cases

- `l = r` (0).

## Related problems

- 3700, 376.
