## The task

Delete any elements you like; the rest shift left. Return the most positions `i` that can end with `nums[i] == i`.

## Background

**What one fixed point needs.** The element at original index `i` with value `v` lands at index `v` exactly when `i − v` elements before it are
deleted. So `v ≤ i`, and its *shift* is `i − v`.

**What two fixed points need.** For kept fixed points `a` before `b`: their values must increase (`v_a < v_b`), and the deletions between them,
`(i_b − i_a) − (v_b − v_a)`, cannot be negative. That means the shift never goes down: `shift_a ≤ shift_b`.

**A longest increasing subsequence.** Sort the candidates by (shift, value) and find the longest strictly increasing run of values. (Increasing values
plus non-decreasing shifts already put the original indices in order.)

## Approaches

### 1. Element nums[i] = v can become a fixed point only if exactly i - v elements before it are deleted (so v <= i); two kept fixed points need increasing values and a shift i - v that never goes down; sort by (shift, value) and take the longest strictly increasing run of values

**Complexity.** O(n log n).

<!-- code: lis_on_shift -->

## The general form

*Chains with two ordering rules: sort by one, then a longest increasing subsequence on the other.*

- 3920 Maximize Fixed Points After Deletions.
- 354 Russian Doll Envelopes.

## Edge cases

- No element with `v ≤ i` (0).

## Related problems

- 354, 300.
