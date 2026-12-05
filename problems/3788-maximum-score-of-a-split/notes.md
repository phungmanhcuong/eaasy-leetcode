## The task

Cut the array after some index `i` (both parts non-empty). The score is (sum of the left part) − (smallest number in the right part). Return the best
score.

## Background

**Two running values.** The left sum grows as the cut moves right. The smallest number of every suffix can be computed once from the right. Then try
every cut.

## Approaches

### 1. Compute the smallest number of every suffix from the right; then walk left to right with a running sum and try every split

**Complexity.** O(n).

<!-- code: prefix_and_suffix_min -->

## The general form

*Scores that mix "left of the cut" and "right of the cut": precompute one side, sweep the other.*

- 3788 Maximum Score of a Split.
- 2909 Minimum Sum of Mountain Triplets II.

## Edge cases

- Negative numbers everywhere.

## Related problems

- 2909.
