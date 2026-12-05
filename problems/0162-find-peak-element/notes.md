## The task

A *peak* is an element strictly greater than both its neighbours; positions outside the array count as −∞, and
adjacent elements are never equal. Return the index of **any** peak, in O(log n).

## Background

**Binary search without sorted data.** Nothing here is sorted. Binary search still applies because of a different
guarantee: *looking at one place tells in which half an answer certainly exists.*

Stand at `mid` and look at the slope to the right:

- **Rising** (`nums[mid] < nums[mid+1]`): keep walking right in your mind. Either the values rise all the way to
  the end, and the last element is a peak (its right neighbour is −∞), or they fall somewhere, and the element
  just before the first fall is a peak. Either way **a peak exists to the right of `mid`**.
- **Falling** (`nums[mid] > nums[mid+1]`): by the mirror argument, a peak exists at `mid` or to its left.

So half of the range can be discarded each time, although other peaks may be thrown away with it: the task asks
for *any* peak, not for all or the highest.

**The invariant.** "The range `[lo, hi]` contains a peak of the whole array." It holds at the start (every array
with the −∞ borders has a peak: its maximum) and both branches preserve it. When the range has one element, that
element is a peak.

This "follow the slope" search is **local search made logarithmic** by the structure of a line. In two
dimensions the same idea finds a peak in a grid in O(n log m) (problem 1901).

**Why equal neighbours are excluded.** With plateaus the slope test gives no information (compare problem 154),
and no sub-linear algorithm exists.

## Approaches

### 1. Binary search: walk uphill

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_slope -->

### 2. Linear scan for the first descent

The first index where the next value is smaller is a peak: everything before it was rising.

**Complexity.** O(n): the reference version.

<!-- code: linear_scan -->

## The general form

*Binary search by a local test that guarantees an answer on one side:*

| Problem | Test at `mid` | Guarantee |
|---|---|---|
| 162 Find Peak Element | slope to the right | a peak lies uphill |
| 852 Peak Index in a Mountain Array | the same | the unique peak |
| 153 Find Minimum in Rotated Sorted Array | compare with the right end | the drop is on that side |
| 1901 Find a Peak Element II | maximum of the middle column, then its horizontal slope | a 2-D peak lies uphill |
| 540 Single Element in a Sorted Array | parity of the pair at `mid` | the single element is on the side where pairing is broken |

## Edge cases

- One element (it is a peak).
- Strictly rising or falling arrays (the peak is at an end).
- Several peaks: any is correct.
- Extreme integer values (compare elements directly; do not use sentinels like `Integer.MIN_VALUE`).

## Related problems

- 852 Peak Index in a Mountain Array, 1901 Find a Peak Element II, 153 Find Minimum in Rotated Sorted Array,
  1095 Find in Mountain Array.
