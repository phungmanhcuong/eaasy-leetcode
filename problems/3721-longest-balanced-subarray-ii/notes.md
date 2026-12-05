## The task

Same as [problem 3719](../3719-longest-balanced-subarray-i/README.md) (as many different even values as different odd values), with up to 10⁵
numbers.

## Background

**Fix the right end `r`.** For each start `l`, let `f(l)` = (different odd values) − (different even values) in `nums[l..r]`. We want the leftmost `l`
with `f(l) = 0`.

**Updating when `r` moves.** The new number `x` is a new different value for every start after its previous copy, so `f` goes up by 1 (odd `x`) or down
by 1 (even `x`) on that range of starts: a range add.

**Finding the leftmost 0.** Neighbouring starts differ by at most one value, so `f` changes by at most 1 between neighbours. Then a block of starts
contains a 0 exactly when its min is `≤ 0` and its max is `≥ 0`. A segment tree that keeps min and max walks down to the leftmost such start.

## Approaches

### 1. For a fixed right end r, let f(l) = (different odd values) - (different even values) in [l, r]; adding nums[r] changes f by 1 on the starts after its previous copy; neighbouring starts differ by at most 1, so a segment tree with range add and min/max can find the leftmost start with f = 0

**Complexity.** O(n log n).

<!-- code: leftmost_zero -->

## The general form

*Longest subarray with a "distinct count" balance: range add per new right end, then a leftmost-zero search that relies on steps of at most 1.*

- 3721 Longest Balanced Subarray II.
- 3719 Longest Balanced Subarray I.

## Edge cases

- No balanced subarray (0).

## Related problems

- 3719.
