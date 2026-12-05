## The task

Split `n` into two positive parts `a + b` at cost `a · b`, then keep splitting the parts until all are 1. Return the least total cost.

## Background

**The cost never changes.** Think of `n` as `n` separate ones. Splitting into `a` and `b` costs `a · b`, which is exactly the number of pairs of ones
that get separated by this split. Every pair of ones gets separated exactly once along the way. So any order costs `n(n − 1)/2`.

## Approaches

### 1. Splitting a + b costs a * b, which is the number of pairs of ones that end up on different sides; every pair of the n ones gets separated exactly once, so the total is always n(n - 1)/2

**Complexity.** O(1).

<!-- code: count_pairs -->

## The general form

*When every order gives the same total, find what the cost really counts.*

- 3857 Minimum Cost to Split into Ones.
- 1753 Maximum Score From Removing Stones.

## Edge cases

- `n = 1` (no split, 0).

## Related problems

- 343.
