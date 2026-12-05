## The task

One operation subtracts `k` from one number. Let `ops(k)` be the fewest operations that make every number 0 or less. Return the smallest `k` with
`ops(k) ≤ k²`.

## Background

**Operations for a fixed `k`.** Each number `x` needs `⌈x / k⌉` subtractions, so `ops(k)` is their sum.

**Monotone.** A bigger `k` makes `ops(k)` smaller and `k²` bigger. Once the condition holds, it holds for every larger `k`, so binary search works.
`k = 100 000` always works (each number needs one operation, and there are at most `k²` numbers).

## Approaches

### 1. With a bigger k, the operations needed (sum of ceil(x / k)) go down while k^2 goes up; so the condition is monotone and a binary search finds the smallest k

**Complexity.** O(n log max).

<!-- code: binary_search_k -->

## The general form

*Smallest parameter where a monotone test passes: binary search on the answer.*

- 3824 Minimum K to Reduce Array Within Limit.
- 875 Koko Eating Bananas.

## Edge cases

- One number.

## Related problems

- 875.
