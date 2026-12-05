## The task

Each query `[l, r, k, v]` multiplies `nums[l]`, `nums[l + k]`, `nums[l + 2k]`, … (up to `r`) by `v`, modulo 10⁹ + 7. After all queries, return the
XOR of all numbers.

## Background

**Small input.** At most 1000 numbers and 1000 queries, so apply every query directly. For large inputs, see
[problem 3655](../3655-xor-after-range-multiplication-queries-ii/README.md).

## Approaches

### 1. The sizes are small: apply every query directly (multiply every k-th number from l to r, modulo 10^9 + 7), then XOR all numbers

**Complexity.** O(q · n).

<!-- code: apply_each_query -->

## The general form

*Small inputs: simulate.*

- 3653 XOR After Range Multiplication Queries I.
- 3655 XOR After Range Multiplication Queries II.

## Edge cases

- `k` larger than the range (one index).

## Related problems

- 3655.
