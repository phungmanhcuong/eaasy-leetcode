## The task

One move **decreases** an element by 1. An array is a *zigzag* if either every even-indexed element is
greater than its neighbours, or every odd-indexed element is greater than its neighbours. Return the
minimum number of moves to make the array a zigzag.

## Background

**Only decreases are allowed, so lower the valleys, never the peaks.** For the pattern "odd indices are
peaks", the even indices are valleys. Lowering a peak can only hurt; lowering a valley can only help. So
the peaks stay untouched and each valley is lowered just enough:

```text
valley i must become  min(left neighbour, right neighbour) − 1   (if it is not already below that)
cost_i = max(0, nums[i] − min(neighbours) + 1)
```

**The positions are independent.** Valleys are never adjacent, and their neighbours (the peaks) are not
modified, so the costs simply add up. No DP is needed.

**Two patterns.** Compute the total for "even indices are valleys" and for "odd indices are valleys"; take
the smaller.

**Contrast.** If elements could be increased as well, or the array rearranged, the problem changes: 280 /
324 (wiggle sort by rearranging), 376 (longest wiggle **subsequence**), 2170 (minimum operations to make
the array alternating).

## Approaches

### 1. Try both zigzag patterns: the valley positions are lowered just below their smaller neighbour

**Complexity.** O(n) time, O(1) space.

<!-- code: two_patterns -->

## The general form

*Two candidate alternating patterns; the cost of each is a sum of independent local fixes.*

- 1144 Decrease Elements To Make Array Zigzag.
- 1758 Minimum Changes To Make Alternating Binary String.
- 2170 Minimum Operations to Make the Array Alternating.
- 280 Wiggle Sort, 376 Wiggle Subsequence.

## Edge cases

- One element (0).
- Equal neighbours (one move).
- Already a zigzag in one of the two senses.
- Boundary elements (one neighbour only).

## Related problems

- 1758, 2170, 376 Wiggle Subsequence.
