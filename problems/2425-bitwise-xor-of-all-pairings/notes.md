## The task

Form `nums1[i] XOR nums2[j]` for every pair `(i, j)`. Return the XOR of all of them.

## Background

**Count how often each number is used.** Each number of `nums1` appears in `len(nums2)` pairs, and each number of `nums2`
in `len(nums1)` pairs.

**XOR cancels in pairs.** `x XOR x = 0`, so a number used an even number of times disappears, and one used an odd number
of times counts once. So `nums1` matters only if `nums2` has odd length, and the other way round.

## Approaches

### 1. Each number of nums1 appears in len(nums2) pairs, and XOR cancels in pairs; so nums1 counts only if len(nums2) is odd, and nums2 only if len(nums1) is odd

**Complexity.** O(n + m).

<!-- code: parity_of_counts -->

## The general form

*XOR of many copies: only whether the count is odd matters.*

- 2425 Bitwise XOR of All Pairings.
- 136 Single Number.

## Edge cases

- Both lengths even (0).

## Related problems

- 136.
