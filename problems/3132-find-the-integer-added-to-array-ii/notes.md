## The task

Remove two numbers from `nums1`, then add `x` to the rest so it matches `nums2` (in any order). Return the smallest such `x`.

## Background

**Only 3 candidates.** Sort both arrays. After removing two numbers, the smallest one left in `nums1` is one of its 3 smallest. It must
become `nums2`'s smallest. So `x` is `b[0] − a[i]` for `i` in 0, 1, 2.

**Check a candidate.** Walk both sorted arrays; numbers of `nums1` that do not match are skipped, at most 2 of them.

## Approaches

### 1. Sort both; after removing two numbers, the smallest left in nums1 is one of its 3 smallest, so x is one of 3 values; check each with two pointers that may skip at most 2 numbers, and take the smallest x that works

**Complexity.** O(n log n).

<!-- code: three_candidates -->

## The general form

*Few unknowns pin down the answer: list the few candidates, check each.*

- 3132 Find the Integer Added to Array II.
- 3131 Find the Integer Added to Array I.

## Edge cases

- Several candidates work (take the smallest `x`).

## Related problems

- 3131.
