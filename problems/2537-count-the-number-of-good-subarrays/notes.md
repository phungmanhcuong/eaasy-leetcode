## The task

A subarray is *good* if it has at least `k` pairs of equal numbers (pairs of positions `i < j` with `a[i] = a[j]`). Count
the good subarrays.

## Background

**Pairs grow with the window.** Adding a copy of `x` creates one new pair with every copy of `x` already inside. Removing a
copy takes those pairs away again.

**Sliding window.** For each right end, push the left end as far right as possible while the window still has at least `k`
pairs. Then every start before the left end gives a good subarray with this right end: add `left`.

## Approaches

### 1. Adding a copy of x creates as many new equal pairs as copies already in the window; for each left end, extend the right end until there are at least k pairs; then every longer subarray also works

**Complexity.** O(n).

<!-- code: pair_window -->

## The general form

*"At least k of something" in subarrays: sliding window; every longer subarray also counts.*

- 2537 Count the Number of Good Subarrays.
- 1358 Number of Substrings Containing All Three Characters.

## Edge cases

- No subarray has enough pairs (0).
- Large counts (64 bits).

## Related problems

- 1358.
