## The task

A subarray is *good* if the OR of its numbers equals one of its numbers. Count the good subarrays.

## Background

**What "good" means.** The OR equals some number `x` in the subarray exactly when every other number's bits are inside `x`'s bits.

**Count each subarray once.** If several numbers qualify, they are all equal (each contains the other's bits). Give the subarray to the leftmost one.
For index `i`, the subarray may stretch:

- left until the nearest number that has a bit `x` lacks, or an equal number (that one would be the owner);
- right until the nearest number that has a bit `x` lacks.

The number of subarrays owned by `i` is (choices of left end) × (choices of right end).

**Finding the stops.** For each bit, keep the last (and, from the right, the next) position where it is set. The stop for `x` is the nearest of those
over the bits `x` lacks, so each index costs 31 steps.

## Approaches

### 1. A subarray is good when one of its numbers contains every bit of the others; give each good subarray to the leftmost such number; for each index, the left edge stops at the nearest number with a bit it lacks (or an equal number), the right edge at the nearest number with a bit it lacks; per-bit last/next positions find these in O(30)

**Complexity.** O(31 · n).

<!-- code: owner_ranges -->

## The general form

*Count subarrays whose "boss" element has a property: give each subarray to one boss and multiply its left and right reach.*

- 3878 Count Good Subarrays.
- 907 Sum of Subarray Minimums.

## Edge cases

- Zeros (inside every number's bits).
- Equal numbers (counted once, by the leftmost).

## Related problems

- 907, 2104.
