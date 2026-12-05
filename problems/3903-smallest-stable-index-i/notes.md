## The task

An index `i` is *stable* if (largest number up to `i`) − (smallest number from `i` on) is at most `k`. Return the first stable index, or −1.

## Background

**Two running values.** The largest-so-far comes from a pass left to right; the smallest-from-here from a pass right to left. Then check each index.

## Approaches

### 1. Compute the largest number up to each index and the smallest number from each index on; return the first index where the difference is at most k

**Complexity.** O(n).

<!-- code: prefix_and_suffix -->

## The general form

*Scores built from "everything left" and "everything right": prefix and suffix arrays.*

- 3903 Smallest Stable Index I.
- 3904 Smallest Stable Index II.

## Edge cases

- One number (difference 0).

## Related problems

- 3904.
