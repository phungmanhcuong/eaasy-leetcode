## The task

Split the numbers into two non-empty groups. The *value* is (the largest of the first group) − (the smallest of the second
group), taken as an absolute value. Minimise it.

## Background

**Split the sorted list at one point.** Putting the smaller numbers in one group and the larger ones in the other makes the
max of one and the min of the other two neighbours in sorted order. So the answer is the smallest gap between sorted
neighbours.

## Approaches

### 1. The best split puts everything up to some value in one part and the rest in the other; after sorting, the value is the smallest gap between neighbours

**Complexity.** O(n log n).

<!-- code: closest_neighbours -->

## The general form

*Smallest difference between two groups' extremes: the smallest gap in sorted order.*

- 2740 Find the Value of the Partition.
- 1200 Minimum Absolute Difference.

## Edge cases

- Equal numbers (0).

## Related problems

- 1200.
