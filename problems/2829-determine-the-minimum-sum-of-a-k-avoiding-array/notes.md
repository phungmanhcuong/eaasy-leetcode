## The task

Build an array of `n` different positive integers where no two add up to `k`. Return the smallest possible sum.

## Background

**Forbidden pairs.** Below `k`, numbers come in pairs `(a, k − a)` that cannot both be used. The cheaper choice is always the
smaller number, `a ≤ k / 2`. So take `1, 2, …, k / 2` first.

**Then go above.** Numbers from `k` upwards cannot pair with any positive number to make `k`. So the remaining numbers are
`k, k + 1, k + 2, …`. Both parts are simple sums.

## Approaches

### 1. Pairs (a, k - a) cannot both be used; take 1 up to k / 2 (the smaller of each pair), then continue from k upwards

**Complexity.** O(1).

<!-- code: take_small -->

## The general form

*Smallest numbers that avoid "a + b = k": take the lower half, then jump to k.*

- 2829 Determine the Minimum Sum of a k-avoiding Array.
- 2834 Find the Minimum Possible Sum of a Beautiful Array.

## Edge cases

- `k = 1` (nothing to avoid below `k`).

## Related problems

- 2834.
