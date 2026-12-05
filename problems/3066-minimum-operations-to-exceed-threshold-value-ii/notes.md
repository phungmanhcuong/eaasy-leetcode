## The task

One operation takes the two smallest numbers `x ≤ y`, removes them, and adds `2x + y`. Return the fewest operations until every number is
at least `k`.

## Background

**Just simulate with a min-heap.** The heap gives the two smallest numbers quickly. Each operation removes one number, so there are at
most `n` operations. Use 64-bit numbers: `2x + y` can pass 2³¹.

## Approaches

### 1. Keep the numbers in a min-heap; while the smallest is below k, take the two smallest x <= y and put back 2x + y

**Complexity.** O(n log n).

<!-- code: heap_merge -->

## The general form

*"Repeatedly combine the two smallest": a min-heap.*

- 3066 Minimum Operations to Exceed Threshold Value II.
- 1046 Last Stone Weight.

## Edge cases

- Sums above 32 bits.

## Related problems

- 3065, 1046.
