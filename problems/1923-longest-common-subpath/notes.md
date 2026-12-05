## The task

Several friends walk paths through cities (lists of city numbers). Return the length of the longest stretch of
cities (in a row) that appears in **every** path.

## Background

**Binary search the length.** If all paths share a stretch of length `L`, they also share one of length `L − 1`
(cut it). So find the largest `L` that works.

**Checking one length: rolling hashes.** Give each stretch of `L` cities a number (a hash) that can be updated in
O(1) as the window slides: add the new city, remove the old one. Collect each path's hashes and keep only those
that appear in every path. Two different hash functions together make an accidental match very unlikely.

**Size.** The paths have at most 10⁵ cities in total, times about 17 binary-search steps.

**Related:** 718 (maximum length of repeated subarray), 1044 (longest duplicate substring: the same binary search
+ rolling hash).

## Approaches

### 1. If a common subpath of length L exists, one of length L - 1 does too; binary search L, and check a length with rolling hashes of every window in every path

**Complexity.** O(total length · log(min length)).

<!-- code: search_with_hashes -->

## The general form

*Longest shared piece across sequences: binary search the length, compare windows with rolling hashes.*

- 1923 Longest Common Subpath.
- 1044 Longest Duplicate Substring.
- 718 Maximum Length of Repeated Subarray.

## Edge cases

- No shared city (0).
- Identical paths.

## Related problems

- 1044, 718.
