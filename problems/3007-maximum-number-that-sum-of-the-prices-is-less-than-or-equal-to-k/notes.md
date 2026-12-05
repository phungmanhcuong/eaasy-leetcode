## The task

The *price* of a number is how many of its bits at positions `x, 2x, 3x, …` (counting from 1 at the right) are 1. Return the biggest
`num` such that the prices of `1, 2, …, num` add up to at most `k`.

## Background

**Binary search the answer.** The total only grows as `num` grows, so binary search `num`.

**Counting one bit position over `0 … num`.** Bit `b` (from 0) follows a pattern with period `2^(b+1)`: first `2^b` zeros, then `2^b` ones.
So:

- each whole period adds `2^b` ones,
- the last partial period adds whatever part of its "ones" half it reaches.

Add this up for the bit positions that count (`x − 1, 2x − 1, …` from 0).

## Approaches

### 1. The total price of 1..num only grows with num, so binary search num; the total price is the number of set bits at positions x, 2x, 3x, ... over 1..num, and each position's count has a simple formula

**Complexity.** O(50 · 50 / x).

<!-- code: search_and_count -->

## The general form

*Count set bits at a position over 0..N: whole periods plus a partial period.*

- 3007 Maximum Number That Sum of the Prices Is Less Than or Equal to K.
- 338 Counting Bits.

## Edge cases

- `k` too small for even the number 1.

## Related problems

- 338.
