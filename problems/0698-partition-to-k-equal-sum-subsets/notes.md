## The task

Decide whether an array (at most 16 numbers) can be divided into `k` non-empty subsets with **equal sums**.

## Background

NP-complete in general (it contains the partition problem, 416); `n ≤ 16` invites exponential methods. First
the cheap rejections: the total must be divisible by `k`, and no number may exceed `target = total / k`.

**Bitmask DP: the mask determines the state.** Imagine filling the buckets **one after another**. If the set of
numbers used so far is `mask`, then the number of completed buckets and the amount in the current bucket are
both determined by the sum of the set: `sum(mask) mod target` is the current fill. So the only question per
mask is whether it is *reachable*:

```text
fill[0] = 0
from a reachable mask, add any unused number that fits:  fill[mask] + nums[i] ≤ target
      → fill[mask | 1<<i] = (fill[mask] + nums[i]) mod target
answer: the full mask is reachable (its fill is 0)
```

2ⁿ states × n transitions = about one million steps for n = 16. The key idea (*the order of filling removes the
bucket index from the state*) is what makes the DP small.

**Backtracking with pruning.** Fill bucket by bucket, trying unused numbers from a start index (so that each
bucket's content is chosen as a combination, not a permutation). Prunings, in order of importance:

1. **sort decreasing**: large numbers have few places to go; dead ends appear early;
2. **the first number of an empty bucket is forced**: the largest unused number must end up in some bucket, and
   all empty buckets are alike; if it cannot start this one, give up at once;
3. **skip equal numbers** that were just rejected at the same position;
4. when one bucket remains, the rest fits automatically.

**Why "one bucket at a time" and not "one number at a time".** Assigning each number to one of `k` buckets
explores `kⁿ` assignments with heavy symmetry between buckets; filling buckets sequentially removes that
symmetry.

## Approaches

### 1. DP over subsets: the filled amount of the current bucket is determined by the subset

**Complexity.** O(n·2ⁿ) time, O(2ⁿ) space.

**Choose it when** `n` is small and a guaranteed bound is wanted.

<!-- code: bitmask_dp -->

### 2. Fill one bucket at a time with the numbers in decreasing order, with pruning

**Complexity.** Exponential in the worst case; fast on typical inputs.

**Choose it when** `n` is too large for 2ⁿ memory or to demonstrate pruning.

<!-- code: backtracking_buckets -->

## The general form

*Partition a small set into groups with equal sums:*

| Problem | Groups | Method |
|---|---|---|
| 416 Partition Equal Subset Sum | 2 | subset-sum DP over the value |
| 698 Partition to K Equal Sum Subsets | k | bitmask DP or backtracking |
| 473 Matchsticks to Square | 4 | the same with k = 4 |
| 2305 Fair Distribution of Cookies, 1723 Minimum Time to Finish Jobs | k, minimise the largest | DP over submasks or backtracking |
| 1655 Distribute Repeating Integers | each customer a quantity | DP over subsets of customers |

## Edge cases

- Total not divisible by `k`; a number larger than the target.
- The total fits but no grouping exists.
- `k = 1` (always true) and `k = n` (all numbers equal).
- Many equal numbers (pruning 3).

## Related problems

- 473 Matchsticks to Square, 416 Partition Equal Subset Sum, 2305 Fair Distribution of Cookies, 1723.
