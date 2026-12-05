## The task

Return the length of the shortest subarray that appears only once in the array (no other position has the same numbers in the same order).

## Background

**Longer works too.** If a subarray of length `L` appears only once, add a neighbour to it. The longer subarray also appears only once: a second copy
of it would contain a second copy of the shorter one. So the lengths that work are all lengths from some point on, and binary search finds the first.
The whole array always works.

**Testing one length.** Slide a rolling hash over all subarrays of that length and count them. Two different moduli make an accidental match
extremely unlikely.

## Approaches

### 1. If some subarray of length L appears only once, adding one more element to it gives a subarray of length L + 1 that also appears once; so the answer can be binary-searched, and each length is tested by counting all its subarrays with a rolling hash (two moduli)

**Complexity.** O(n log n).

<!-- code: search_length_with_hash -->

## The general form

*"Shortest length with property P", where P carries over to longer lengths: binary search plus a rolling-hash check.*

- 3934 Smallest Unique Subarray.
- 1044 Longest Duplicate Substring.

## Edge cases

- All numbers equal (the whole array).
- One number (1).

## Related problems

- 1044, 718.
