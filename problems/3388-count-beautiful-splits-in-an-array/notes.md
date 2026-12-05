## The task

Cut the array into three non-empty parts `nums1`, `nums2`, `nums3`. The cut is *beautiful* if `nums1` is a prefix of `nums2`, or `nums2` is a
prefix of `nums3`. Count the beautiful cuts.

## Background

**Prefix checks are common-prefix lengths.** Let the parts be `[0, i)`, `[i, j)` and `[j, n)`.

- `nums1` is a prefix of `nums2` when `nums2` is at least as long and the common prefix of the array and position `i` is at least `i`. A
  Z-function gives that for every `i`.
- `nums2` is a prefix of `nums3` when `nums3` is at least as long and the common prefix of positions `i` and `j` is at least `j − i`. An LCP
  table gives that: `lcp(i, j) = lcp(i+1, j+1) + 1` when the numbers match. Building it one row at a time (from the bottom) keeps memory small.

With `n ≤ 5000`, trying every pair of cuts is about 12 million checks.

## Approaches

### 1. Try every two cut points; 'nums1 is a prefix of nums2' needs the common prefix of the array and position i to be at least i, and 'nums2 is a prefix of nums3' needs the common prefix of positions i and j to be at least j - i; common prefixes come from a Z-function and an LCP table built row by row

**Complexity.** O(n²).

<!-- code: lcp_rows -->

## The general form

*"Is this piece a prefix of that piece?": longest common prefix tables (Z-function, LCP DP).*

- 3388 Count Beautiful Splits in an Array.
- 1392 Longest Happy Prefix.

## Edge cases

- All numbers equal.

## Related problems

- 1392.
