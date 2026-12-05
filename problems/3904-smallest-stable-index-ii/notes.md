## The task

Same as [3903](../3903-smallest-stable-index-i/) with up to 10⁵ numbers: return the first index where (largest number up to it) − (smallest number from
it on) is at most `k`.

## Background

**The same two passes** already run in O(n), so they handle the larger input unchanged.

## Approaches

### 1. Compute the largest number up to each index and the smallest number from each index on; return the first index where the difference is at most k

**Complexity.** O(n).

<!-- code: prefix_and_suffix -->

## The general form

*Scores built from "everything left" and "everything right": prefix and suffix arrays.*

- 3904 Smallest Stable Index II.
- 3903 Smallest Stable Index I.

## Edge cases

- No stable index (−1).

## Related problems

- 3903.
