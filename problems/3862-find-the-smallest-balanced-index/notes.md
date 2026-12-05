## The task

Index `i` is *balanced* if the sum of the numbers left of it equals the product of the numbers right of it (empty sum 0, empty product 1). Return the
smallest balanced index, or −1.

## Background

**Products grow too fast.** The left sum is at most 10⁵ · 10⁹ = 10¹⁴. Any product above that can never match, so cap products just above it. This
keeps them small enough for a 64-bit integer.

**Two passes.** Build the capped products from the right, then walk from the left with a running sum.

## Approaches

### 1. Compute the product of everything right of each index from the end, capping it just above the largest possible sum so it never overflows; then walk left to right with a running sum and return the first index where they match

**Complexity.** O(n).

<!-- code: capped_products -->

## The general form

*Compare a sum with a product: cap the product at the largest value the sum can reach.*

- 3862 Find the Smallest Balanced Index.
- 724 Find Pivot Index.

## Edge cases

- One number (sum 0, product 1: never equal).
- Products that would overflow.

## Related problems

- 724.
