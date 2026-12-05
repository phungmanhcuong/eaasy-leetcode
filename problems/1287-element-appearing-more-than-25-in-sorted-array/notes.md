## The task

In a sorted array exactly one value appears **more than 25 %** of the time. Return it.

## Background

**In a sorted array, equal values sit together.** A value that appears more than `n / 4` times fills a
block of at least `n/4 + 1` neighbouring cells. So its first cell and the cell `n / 4` places later hold the
same value. No other value can do that.

So check `arr[i] == arr[i + n/4]` for every `i`.

**Faster (optional).** Such a block must cover one of the positions `n/4`, `n/2` or `3n/4`. Check those
three values with binary search for their first and last position: O(log n).

**Related:** 169 (majority element: more than half), 229 (more than a third), 1150.

## Approaches

### 1. A value that fills more than a quarter of a sorted array equals the value n / 4 places further on

**Complexity.** O(n) time, O(1) space.

<!-- code: compare_quarter_apart -->

## The general form

*Frequent elements in sorted data: equal values form blocks.*

- 1287 Element Appearing More Than 25% In Sorted Array.
- 169 Majority Element, 229 Majority Element II.
- 1150 Check If a Number Is Majority Element in a Sorted Array.

## Edge cases

- A single element.
- The block at the start or the end.
- All elements equal.

## Related problems

- 169, 229, 1150.
