## The task

On a circular array, an index is a *peak* if it is bigger than both neighbours. You may add 1 to numbers. Return the fewest additions that make at
least `k` peaks, or −1 if impossible.

## Background

**Costs per index.** Making `i` a peak costs `max(0, max(neighbours) + 1 − nums[i])`. Peaks cannot be neighbours, and their neighbours are never
raised, so the costs are independent. At most `⌊n/2⌋` peaks fit.

**Pick `k` non-neighbouring indices, cheapest total.** Greedy alone fails: the cheapest index may block two neighbours that together are better.
The fix is a *regret* item: after taking `x`, replace `x`, its left and its right by one item worth `left + right − x`. Taking that item later
means "drop `x`, take both neighbours instead", which adds exactly one more pick. A heap and a linked list around the circle make each step
O(log n).

## Approaches

### 1. Each index has its own cost to become a peak, and peaks cannot touch, so pick k non-adjacent indices on a circle with the smallest total cost; repeatedly take the cheapest index and replace it with an 'undo' item worth left + right - itself, which lets a later pick swap it for its two neighbours

**Complexity.** O(n log n).

<!-- code: regret_heap -->

## The general form

*Choose k non-adjacent items with the best total: greedy with a regret item (left + right − self).*

- 3892 Minimum Operations to Achieve At Least K Peaks.
- 1388 Pizza With 3n Slices.

## Edge cases

- `k = 0` (0).
- `k` above `n/2` (−1).

## Related problems

- 1388, 3891.
