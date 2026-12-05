## The task

Return the largest `nums[i] + nums[j]` over pairs with `j − i ≥ k`.

## Background

**Best partner so far.** For each `j`, the partner can be any index up to `j − k`, so keep the largest number among those as `j` moves right.

## Approaches

### 1. For each j, the best partner is the largest number among indices 0 .. j - k; keep that running maximum as j moves right

**Complexity.** O(n).

<!-- code: best_partner_far_enough -->

## The general form

*Best pair with a minimum gap: a running maximum that trails `k` steps behind.*

- 3979 Maximum Valid Pair Sum.
- 1014 Best Sightseeing Pair.

## Edge cases

- `k = n − 1` (only the first and last numbers).

## Related problems

- 1014.
