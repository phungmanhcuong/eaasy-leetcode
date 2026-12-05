## The task

Same trade as [problem 3499](../3499-maximize-active-section-with-trade-i/README.md), but each query `[l, r]` allows the trade only inside
`s[l..r]` (treated as if it had a `1` on each side). For each query, return the number of `1`s in the whole string after the best trade.

## Background

**The gain is still two neighbouring `0` blocks,** but only the parts inside `[l, r]` count.

- The first and last `0` blocks that reach into the range may be cut short by the range ends.
- Every `0` block in between is whole.

So the best pair is one of: the cut first block with its right neighbour, the cut last block with its left neighbour, or a whole pair in between.
Prefix sums are not enough for "best pair in a range", so a sparse table answers the range maximum over pair sizes.

## Approaches

### 1. As in Trade I, the gain is two neighbouring 0 blocks, now counted only inside the query range; the blocks at the two ends of the range are cut short, the ones in between are whole, so check the two end pairs directly and get the best whole pair with a sparse table

**Complexity.** O((n + q) log n).

<!-- code: clipped_blocks -->

## The general form

*Queries on blocks inside a range: the two end blocks are special cases, the middle ones go to a range-maximum structure.*

- 3501 Maximize Active Section with Trade II.
- 3499 Maximize Active Section with Trade I.

## Edge cases

- A range with fewer than two `0` blocks (no gain).
- Both ends cutting into blocks.

## Related problems

- 3499.
