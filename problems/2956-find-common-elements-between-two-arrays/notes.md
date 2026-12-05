## The task

Return two counts: how many numbers of `nums1` also appear somewhere in `nums2`, and how many numbers of `nums2` appear somewhere in
`nums1`.

## Background

**Sets make lookups fast.** Put each array's values into a set, then count the matches each way. Repeated numbers count each time.

## Approaches

### 1. Put each array's values in a set; count the numbers of nums1 found in nums2's set, and the other way round

**Complexity.** O(n + m).

<!-- code: two_sets -->

## The general form

*"Is it in the other list?": a set.*

- 2956 Find Common Elements Between Two Arrays.
- 349 Intersection of Two Arrays.

## Edge cases

- No common values (`[0, 0]`).

## Related problems

- 349.
