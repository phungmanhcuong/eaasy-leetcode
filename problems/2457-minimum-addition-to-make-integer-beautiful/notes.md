## The task

Find the smallest `x ≥ 0` so that the digit sum of `n + x` is at most `target`.

## Background

**Adding usually raises the digit sum.** The only way to lower it is to make the last digits roll over to 0 (like
467 → 500). So the useful choices are: round `n` up to the next multiple of 10, of 100, of 1000, and so on.

**Try them from small to large** and stop at the first one whose digit sum is small enough. Smaller roundings come first,
so that gives the smallest `x`.

## Approaches

### 1. Adding to n only lowers its digit sum by making trailing digits roll over to 0; so round n up to the next multiple of 10, then 100, then 1000, ... until the digit sum is small enough

**Complexity.** O(log² n).

<!-- code: round_up -->

## The general form

*Lower a digit sum by adding: round up to 10, 100, 1000, … in turn.*

- 2457 Minimum Addition to Make Integer Beautiful.
- 2180 Count Integers With Even Digit Sum.

## Edge cases

- Already beautiful (0).
- A long run of 9s.

## Related problems

- 2180.
