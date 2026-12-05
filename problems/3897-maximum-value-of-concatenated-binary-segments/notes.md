## The task

Segment `i` is `nums1[i]` ones followed by `nums0[i]` zeros. Put the segments in any order and join them. Return the largest possible binary value,
modulo 10⁹ + 7.

## Background

**All strings have the same length,** so the biggest value is the one that is biggest as a string, compared from the left.

**Compare two neighbours.** For segments A and B, put A first if A+B beats B+A.

- A segment of only ones never loses: it goes first.
- Otherwise, the segment with more ones goes first (at the point where the other one runs out of ones, it still has a 1).
- With the same number of ones, the one with fewer zeros goes first (its next 1 comes sooner).

This rule is a consistent sort order, so sorting by it gives the best string.

**The value.** Appending `x` ones turns `v` into `v · 2^x + (2^x − 1)`; appending `y` zeros turns it into `v · 2^y`. Fast powers mod 10⁹ + 7 handle
long runs.

## Approaches

### 1. Put the all-ones segments first; then order the others by more ones first, and on a tie fewer zeros first (swapping two neighbours in any other order makes the string smaller); build the value mod 10^9 + 7 with fast powers of 2

**Complexity.** O(n log n + n log L).

<!-- code: order_segments -->

## The general form

*Best order for joining pieces: compare A+B with B+A, then sort.*

- 3897 Maximum Value of Concatenated Binary Segments.
- 179 Largest Number.

## Edge cases

- Segments with no ones.

## Related problems

- 179.
