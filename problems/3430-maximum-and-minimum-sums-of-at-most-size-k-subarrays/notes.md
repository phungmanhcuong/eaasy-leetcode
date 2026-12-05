## The task

For every subarray with at most `k` elements, add its smallest and its largest number. Return the total.

## Background

**Count how often each number is the min.** With a monotonic stack, find how far number `i` can reach to the left (`L` possible starts) and to
the right (`R` possible ends) while it stays the minimum. Ties are broken by position, so each subarray is counted once.

**The length cap.** A start `a` steps to the left and an end `b` steps to the right give length `a + b + 1`. We need `a + b ≤ k − 1`. For small
`a`, all `R` ends fit; after that, the number of ends that fit drops by 1 per step. Both parts have closed formulas.

**The max** is the same with every number negated.

## Approaches

### 1. With a monotonic stack, find how far each number can extend left and right while staying the minimum (or maximum); count the subarrays inside that range that contain it and have length at most k with a closed formula, and add value times that count

**Complexity.** O(n).

<!-- code: contribution_with_length_cap -->

## The general form

*Sum of min / max over subarrays: monotonic stack ranges, then count the subarrays per number (here with a length cap).*

- 3430 Maximum and Minimum Sums of at Most Size K Subarrays.
- 907 Sum of Subarray Minimums.

## Edge cases

- Equal numbers.
- `k = 1` (each number counts twice, as min and max).

## Related problems

- 907, 3428.
