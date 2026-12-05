## The task

`nums` is a permutation of `0 … n − 1` (with `n ≤ 14`). Find a permutation `perm` that minimises
`|perm[0] − nums[perm[1]]| + |perm[1] − nums[perm[2]]| + … + |perm[n−1] − nums[perm[0]]|`. Among the best ones, return the
alphabetically smallest.

## Background

**It is a cycle.** The score wraps around from the end to the start, so rotating `perm` does not change it. So the best order can always
start with 0, which is also the smallest possible start.

**Bitmask DP.** `cost(mask, last)` is the cheapest way to place the numbers not yet used (`mask` holds the used ones), when `last` was
placed most recently. At the end, close the cycle back to the start.

**Smallest order.** Rebuild the order step by step: always take the smallest next number that still reaches the best total.

## Approaches

### 1. The score is a cycle, so the order can always start at 0 (that is also the smallest start); cost(mask, last) = cheapest way to finish; then rebuild the order, always taking the smallest next number that still reaches the best cost

**Complexity.** O(2ⁿ · n²).

<!-- code: mask_dp -->

## The general form

See [problem 2741](../2741-special-permutations/README.md): orders with a cost between neighbours: DP over (set used, last item); rebuild
the smallest order by trying candidates in order.

- 3149 Find the Minimum Cost Array Permutation.
- 2741 Special Permutations.

## Edge cases

- `n = 2`.

## Related problems

- 2741.
