## The task

A pair `(i, j)` is *good* if `nums1[i]` is divisible by `nums2[j] · k`. Count the good pairs.

## Background

**The arrays are tiny** (at most 50 numbers), so check every pair. For the big version, see
[problem 3164](../3164-find-the-number-of-good-pairs-ii/README.md).

## Approaches

### 1. The arrays are tiny, so check every pair: nums1[i] must be divisible by nums2[j] * k

**Complexity.** O(n · m).

<!-- code: check_pairs -->

## The general form

*Small input: try every pair.*

- 3162 Find the Number of Good Pairs I.
- 3164 Find the Number of Good Pairs II.

## Edge cases

- `k` larger than every number (0).

## Related problems

- 3164.
