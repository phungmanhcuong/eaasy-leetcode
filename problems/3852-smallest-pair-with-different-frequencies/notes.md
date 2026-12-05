## The task

Among pairs of different values `x < y` that appear a different number of times, return the one with the smallest `x`, then the smallest `y`. Return
`[-1, -1]` if there is none.

## Background

**Count, then scan in order.** Go through the values from small to large as `x`, and for each, through the larger values as `y`. The first pair with
different counts is the answer.

## Approaches

### 1. Count each value; take the distinct values in increasing order and, for the smallest x that has a larger value with a different count, return the first such y

**Complexity.** O(n + V²) with `V ≤ 100` values.

<!-- code: smallest_pair -->

## The general form

*Smallest pair by a rule: scan candidates in sorted order and stop at the first hit.*

- 3852 Smallest Pair With Different Frequencies.
- 1207 Unique Number of Occurrences.

## Edge cases

- All counts equal (`[-1, -1]`).

## Related problems

- 3843.
