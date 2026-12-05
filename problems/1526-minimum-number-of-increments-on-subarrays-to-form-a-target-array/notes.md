## The task

Start with an array of zeros. In one operation you add 1 to every element of some subarray. Return the
fewest operations needed to reach `target`.

## Background

**Think of stacking layers.** Each operation is a horizontal strip over a range. Where the target goes **up**
from one position to the next, new strips must start there: `target[i] − target[i − 1]` of them. Where it
goes **down**, some strips simply end; no new operation is needed.

So the answer is `target[0]` (the strips starting at the very first position) plus the sum of all rises.

**Related:** 1094, 3229 (the same counting with "too low" and "too high").

## Approaches

### 1. The first value needs that many operations; after that, only each rise above the previous value needs new operations

**Complexity.** O(n) time, O(1) space.

<!-- code: sum_of_rises -->

## The general form

*Fewest range increments to build a profile: count the upward steps.*

- 1526 Minimum Number of Increments on Subarrays to Form a Target Array.
- 3229 Minimum Operations to Make Array Equal to Target.

## Edge cases

- One value.
- A flat array.

## Related problems

- 3229.
