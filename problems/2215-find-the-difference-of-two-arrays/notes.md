## The task

Return two lists: the distinct values in `nums1` but not in `nums2`, and the distinct values in `nums2` but not in
`nums1` (any order inside each list).

## Background

**Set difference** does exactly this.

**Checking.** Any order inside each list is accepted.

## Approaches

### 1. Turn both arrays into sets; return the values only in the first, and the values only in the second

**Complexity.** O(n + m).

<!-- code: two_sets -->

## The general form

*"In one but not the other": set difference.*

- 2215 Find the Difference of Two Arrays.
- 349 Intersection of Two Arrays.

## Edge cases

- Repeated values (listed once).
- One list empty.

## Related problems

- 349.
