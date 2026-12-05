## The task

Split `nums` into consecutive pieces. The `i`-th piece (counting from 1), covering `l..r`, costs `(nums[0] + … + nums[r] + k · i) · (cost[l] + …
+ cost[r])`. Return the least total cost.

## Background

**The trouble is `i`.** The piece number depends on how many cuts came before, which a simple DP does not know.

**Rewrite it.** `Σ k · i · (cost of piece i)` is the same as: for each piece, `k` times the cost of everything from its start to the end of the
array. (A number in piece `i` is counted once for each of the `i` pieces that start at or before it.) Now each piece's cost only depends on its
own `l` and `r`:

`best[r] = min over l of best[l] + prefixNums[r] · cost(l..r) + k · cost(l..end)`.

## Approaches

### 1. The k * i part of each cost can be rewritten: every cut adds k times the cost of everything after it; with that, best[r] = min over l of best[l] + prefixNums[r] * (cost of l..r) + k * (cost from l to the end)

**Complexity.** O(n²).

<!-- code: suffix_cost_trick -->

## The general form

*A cost that depends on the piece's number: rewrite it as "every cut adds something to everything after it", so the DP no longer needs the count.*

- 3500 Minimum Cost to Divide Array Into Subarrays.
- 1335 Minimum Difficulty of a Job Schedule.

## Edge cases

- One number (one piece).

## Related problems

- 1335.
