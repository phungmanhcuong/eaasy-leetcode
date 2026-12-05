## The task

Count the non-empty subsequences whose smallest value plus largest value is at most `target`. Answer modulo
10⁹ + 7.

## Background

**Order does not matter for min and max, so sort.** A subsequence is then just a set of positions in the
sorted array.

**Fix the smallest chosen value.** Say it is `a[lo]`. The largest chosen value can be any `a[j]` with
`a[lo] + a[j] ≤ target`; let `hi` be the last such position. Every element between `lo + 1` and `hi` may be
chosen or not, freely: that is `2^(hi − lo)` subsets (including `a[lo]` alone).

**Two pointers.** As `lo` moves right, `a[lo]` grows, so `hi` can only move left. Each pointer moves at most
`n` times.

**Powers of two get huge**: compute them modulo 10⁹ + 7 (a table, or fast modular power).

**Related:** 881 (boats: the same two-pointer shape), 2824 (count pairs below a target).

## Approaches

### 1. Sort; for the smallest chosen value nums[i], the largest can be any nums[j] with nums[i] + nums[j] <= target; the values in between are free: 2^(j - i) subsets

**Complexity.** O(n log n) time, O(n) space.

<!-- code: two_pointers_powers -->

## The general form

*Count subsets by their min and max: sort, fix one end, the middle elements are free (powers of two).*

- 1498 Number of Subsequences That Satisfy the Given Sum Condition.
- 881 Boats to Save People.
- 891 Sum of Subsequence Widths.

## Edge cases

- Nothing fits (0).
- A single element that fits on its own (`2 · x ≤ target`).
- Large counts (the modulus).

## Related problems

- 881, 891.
