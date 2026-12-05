## The task

Split the numbers into groups (any numbers, not only neighbours) so that in every group the largest minus the smallest
is at most `k`. Return the fewest groups.

## Background

**Sort, then cut greedily.** The smallest number must be in some group; that group can hold everything up to
`smallest + k`. Take all of those, then start a new group at the next number. Grabbing as much as possible per group can
only leave fewer numbers for the rest.

## Approaches

### 1. Sort; start a group at the smallest number not yet grouped and put in everything up to that number + k

**Complexity.** O(n log n).

<!-- code: sort_and_cut -->

## The general form

*Cover sorted points with windows of fixed width: start each window at the first uncovered point.*

- 2294 Partition Array Such That Maximum Difference Is K.
- 2027 Minimum Moves to Convert String.

## Edge cases

- `k = 0` (one group per distinct value).

## Related problems

- 2027.
