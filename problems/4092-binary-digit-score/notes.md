## The task

Count the 1-bits of `a` and `b` (`s1`, `s2`). Return `s1 · s2` if `s1 ≥ s2`, otherwise `s2 / s1` rounded down.

## Background

**Count, then follow the rule.** Both numbers are at least 1, so `s1` is never 0.

## Approaches

### 1. Count the 1-bits of each number; multiply them if the first count is at least the second, otherwise divide the second by the first (rounding down)

**Complexity.** O(1).

<!-- code: count_bits -->

## The general form

*Bit counts: a built-in popcount.*

- 4092 Binary Digit Score.
- 191 Number of 1 Bits.

## Edge cases

- Equal counts (multiply).

## Related problems

- 191.
