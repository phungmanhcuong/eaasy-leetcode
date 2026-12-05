## The task

The *imbalance* of an array is the number of neighbouring pairs in its sorted version that differ by more than 1. Add up the
imbalance of every subarray.

## Background

**Grow each subarray to the right.** Fix the start, then add one number at a time and update the imbalance:

- A value already present changes nothing.
- A new value `x` sits somewhere in the sorted order. It first counts as one new gap. If `x − 1` is present, the gap below
  it disappears (−1); if `x + 1` is present, the gap above disappears (−1).

This is O(n²), fine for `n ≤ 1000`.

## Approaches

### 1. For each start, extend the subarray to the right one number at a time; a new value adds one gap, minus one for each neighbour value (x - 1, x + 1) already there; a repeated value changes nothing

**Complexity.** O(n²).

<!-- code: extend_right -->

## The general form

*Sum a property over all subarrays: fix the start and update the property as the end moves.*

- 2763 Sum of Imbalance Numbers of All Subarrays.
- 2262 Total Appeal of A String.

## Edge cases

- Repeated values.

## Related problems

- 2262.
