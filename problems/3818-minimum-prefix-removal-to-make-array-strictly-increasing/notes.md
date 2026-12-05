## The task

Remove a prefix (maybe empty) so the rest is strictly increasing. Return the shortest such prefix length.

## Background

**Keep the longest increasing tail.** Walk left from the end while the numbers keep increasing; everything before that point must go.

## Approaches

### 1. Find the longest strictly increasing run at the end of the array; everything before it must be removed

**Complexity.** O(n).

<!-- code: longest_increasing_tail -->

## The general form

*"Shortest prefix to remove": find the longest good suffix.*

- 3818 Minimum Prefix Removal to Make Array Strictly Increasing.
- 1574 Shortest Subarray to be Removed to Make Array Sorted.

## Edge cases

- Already increasing (0).

## Related problems

- 1574.
