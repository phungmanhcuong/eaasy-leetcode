## The task

The score is the sum of `nums[i]` over the positions where `s[i]` is `1`. You may swap a `0` with the `1` right after it (so a `1` moves one step left),
as often as you like. Return the highest score.

## Background

**Each `1` can move to any position at or before its own** (as long as `1`s do not cross, which never matters for the sum). Going left to right, the
`k`-th `1` may claim any position seen so far that is not taken yet. Taking the biggest number seen so far is always best: a max-heap holds them.

## Approaches

### 1. A '1' can only move left past '0's, so each '1' may take any position at or before its own; go left to right putting every position's number into a max-heap, and at each '1' take the biggest number still unclaimed

**Complexity.** O(n log n).

<!-- code: best_spot_so_far -->

## The general form

*Items that may move only one way: sweep in that direction and let each item take the best spot seen so far (a heap).*

- 3781 Maximum Score After Binary Swaps.
- 630 Course Schedule III.

## Edge cases

- No `1` at all (0).

## Related problems

- 630.
