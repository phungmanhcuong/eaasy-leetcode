## The task

A *pivot* splits the array into two non-empty parts with equal sums. You may change **at most one** number to `k`.
Return the most pivots possible.

## Background

**A split works when `2 · prefix = total`.** Write `key = 2 · prefix − total`; a split is good when its key is 0.

**What changing `nums[i]` by `d` does.** The total grows by `d`. Splits **before** `i` keep their prefix, so their key
drops by `d`: they become good if their key was `d`. Splits **at or after** `i` gain `d` in the prefix too, so their key
rises by `d`: they become good if their key was `−d`.

**Two count maps.** Keep counts of keys for splits before `i` and for splits from `i` on. Moving `i` to the right moves
one split from the second map to the first. Each change is answered by two lookups.

## Approaches

### 1. A split works when 2 * prefix = total; changing nums[i] by d shifts prefixes after i; keep counts of (2 * prefix - total) for splits before and after i, and look up d and -d

**Complexity.** O(n).

<!-- code: left_right_maps -->

## The general form

*"Change one element, count good split points": work out how each split's condition shifts, keep counts on both sides.*

- 2025 Maximum Number of Ways to Partition an Array.
- 1664 Ways to Make a Fair Array.

## Edge cases

- Not changing anything is best.
- All zeros.

## Related problems

- 1664.
