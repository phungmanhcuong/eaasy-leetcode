## The task

You may swap `nums[i]` and `nums[j]` when `|nums[i] − nums[j]| ≤ limit`, as often as you like. Return the alphabetically smallest
array you can get.

## Background

**Groups of close values.** Sort the values. Neighbours in sorted order that differ by at most `limit` can swap, and so can chains of
them. So the sorted values split into groups wherever the gap is bigger than `limit`. Inside a group, any order is possible.

**Fill each group.** Take the positions the group's values sit at, sort them, and put the group's values there from smallest to
largest. That gives the smallest array.

## Approaches

### 1. Values that are within limit of each other (directly or through a chain) can be swapped into any order; sort the values, cut them into groups where the gap to the next is above limit, and put each group's values into that group's positions in sorted order

**Complexity.** O(n log n).

<!-- code: sorted_groups -->

## The general form

*Swaps allowed between "close" items: chains make groups; sort inside each group.*

- 2948 Make Lexicographically Smallest Array by Swapping Elements.
- 1202 Smallest String With Swaps.

## Edge cases

- No swaps possible (unchanged).

## Related problems

- 1202.
