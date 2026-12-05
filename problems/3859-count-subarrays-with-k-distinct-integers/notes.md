## The task

Count the subarrays that have exactly `k` different values, each appearing at least `m` times.

## Background

**Exactly `k` values.** For a fixed right end `r`, the left ends that give exactly `k` different values form one block `a .. b − 1`:

- `a` is the smallest left end with at most `k` values.
- `b` is the smallest left end with at most `k − 1` values.

Both only move right as `r` grows (the usual "at most" windows).

**At least `m` each.** Inside that block the set of values never changes (it is the set of values in `[b − 1, r]`). Value `v` appears at least `m`
times in `[l, r]` exactly when `l` is at or before `v`'s `m`-th most recent position, call it `q(v)` (−1 if `v` has fewer than `m` copies). So `l`
must be at most the smallest `q(v)` over the set.

**Finding that smallest `q`.** Each time a value appears, push `(q(v), time, v)` into a min-heap. An entry is current if `time` is `v`'s latest
position and that position is still inside `[b − 1, r]`. Pop stale entries from the top. Every value in the window has exactly one current entry.

The count for `r` is the number of left ends from `a` to `min(b − 1, smallest q)`.

## Approaches

### 1. For each right end, the left ends with exactly k distinct values form one block (two 'at most' pointers find it); inside it the set of values is fixed, and each value v needs the left end at or before its m-th most recent position; a lazy min-heap gives the smallest such position among the window's values

**Complexity.** O(n log n).

<!-- code: windows_and_heap -->

## The general form

*"Exactly k distinct" = a block of left ends between two "at most" windows; extra per-value rules become bounds on the left end.*

- 3859 Count Subarrays With K Distinct Integers.
- 992 Subarrays with K Different Integers.

## Edge cases

- `m = 1` (only the "exactly k" rule).
- A value with fewer than `m` copies in the window (no subarray for this `r`).

## Related problems

- 992.
