## The task

Choose two **non-overlapping** subarrays of lengths `firstLen` and `secondLen` (in either order) with the
largest total sum.

## Background

**Fix the order, then fix the right window.** Suppose the window of length `L` lies to the left of the
window of length `M`. Slide the `M`-window from left to right; for each position, the best partner is the
**maximum `L`-window that ends at or before the `M`-window's start**. That maximum only grows as the
`M`-window moves right, so it can be maintained in O(1) per step:

```text
bestLeft = max(bestLeft, sum of the L-window ending exactly where the M-window starts)
answer   = max(answer, bestLeft + sum of the M-window)
```

Run the scan twice (`L` before `M`, and `M` before `L`) and take the larger result.

**Prefix sums** give any window sum in O(1): `P[j] − P[i]`.

**The pattern "pair each right choice with the best left choice so far"** is the same as in 121 (stock), 1014
(sightseeing pair) and 123 / 689 (two or three non-overlapping subarrays, where arrays of "best up to here"
from both sides are combined).

## Approaches

### 1. Slide the right window; keep the best left window that ends before it; do it for both orders of the two lengths

**Complexity.** O(n) time, O(n) space for the prefix sums.

<!-- code: running_best_left_window -->

## The general form

*Best pair of non-overlapping segments: for each right segment, the best left segment ending before it.*

- 1031 Maximum Sum of Two Non-Overlapping Subarrays (fixed lengths).
- 689 Maximum Sum of 3 Non-Overlapping Subarrays (best-left and best-right arrays around a middle).
- 123 Best Time to Buy and Sell Stock III (two transactions).
- 1477 Find Two Non-overlapping Sub-arrays Each With Target Sum.
- 2054 Two Best Non-Overlapping Events.

## Edge cases

- The two windows fill the whole array.
- The best arrangement needs the second length on the left.
- Equal lengths.
- Adjacent windows (touching is allowed, overlapping is not).

## Related problems

- 689, 123, 1477, 2054.
