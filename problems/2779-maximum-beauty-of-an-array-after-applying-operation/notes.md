## The task

Each number may be changed once, to any value within `k` of it. Return the longest possible run of equal numbers you can pick
(a subsequence, so order does not matter).

## Background

**When can numbers become equal?** A group can all move to one value exactly when its largest and smallest differ by at most
`2k` (both move `k` towards the middle).

**Sort, then slide a window.** Order does not matter, so sort. The answer is the widest window whose ends differ by at most
`2k`.

## Approaches

### 1. Two numbers can be made equal when they differ by at most 2k; sort, and find the widest window where the largest minus the smallest is at most 2k

**Complexity.** O(n log n).

<!-- code: sorted_window -->

## The general form

*Biggest group within a range: sort, then a sliding window.*

- 2779 Maximum Beauty of an Array After Applying Operation.
- 1838 Frequency of the Most Frequent Element.

## Edge cases

- `k = 0` (only equal numbers).

## Related problems

- 1838.
