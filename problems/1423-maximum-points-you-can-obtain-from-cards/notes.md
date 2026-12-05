## The task

Cards are in a row. Take exactly `k` cards, each time from the left end or the right end. Return the largest
total of the points you take.

## Background

**The cards you take are some from the left and the rest from the right.** If `i` come from the right, then
`k − i` come from the left. Only `k + 1` possible splits, whatever order you take them in.

**Slide between them.** Start with all `k` from the left. Then repeatedly give back the innermost left card
and take one more card from the right; update the sum in O(1).

**The same thing seen the other way:** the cards you **leave** form a block of `n − k` in the middle. So you
can also find the block of length `n − k` with the smallest sum (a fixed-size sliding window) and subtract it
from the total.

**Related:** 1658 (minimum operations to reduce x to zero: the same "two ends = one middle window" idea).

## Approaches

### 1. Taking k cards from the two ends = leaving a block of n - k in the middle; slide over how many come from the left

**Complexity.** O(k) time, O(1) space.

<!-- code: ends_window -->

## The general form

*Taking from both ends of an array = keeping a middle block: turn it into a sliding window.*

- 1423 Maximum Points You Can Obtain from Cards.
- 1658 Minimum Operations to Reduce X to Zero.

## Edge cases

- `k` equal to the number of cards (take all).
- Big values hidden in the middle (unreachable).

## Related problems

- 1658.
