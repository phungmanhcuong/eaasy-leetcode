## The task

Build `nums2` where each `nums2[i]` is `nums1[i]` or `nums1[i] − nums1[j]` for another index `j`. Can all of `nums2` have the same parity?

## Background

**Always yes.** If every number already has the same parity, keep them. Otherwise there is at least one odd number. Keep the odd numbers; for each even
number subtract an odd one, which gives an odd result. Now everything is odd.

## Approaches

### 1. If all numbers already share a parity, keep them; otherwise both parities exist, and every even number minus an odd number is odd, so all-odd always works

**Complexity.** O(1).

<!-- code: always_possible -->

## The general form

*Parity puzzles: even − odd is odd, odd − odd is even.*

- 3875 Construct Uniform Parity Array I.
- 3876 Construct Uniform Parity Array II.

## Edge cases

- One number (already uniform).

## Related problems

- 3876.
