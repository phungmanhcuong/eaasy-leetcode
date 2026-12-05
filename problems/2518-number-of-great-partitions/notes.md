## The task

Split the numbers (all positive) into two groups, every number going to one of them. A split is *great* if each group sums
to at least `k`. Count the great splits (ordered: which group is first matters), modulo 10⁹ + 7.

## Background

**Count the opposite.** There are `2ⁿ` splits. A split is bad when some group sums to less than `k`.

**Both groups can't be small at once** if the total is at least `2k` (otherwise the answer is 0). So the bad splits are: the
first group small, or the second group small, and these never overlap. Each is counted by the number of subsets with sum
below `k`.

**Counting small subsets** is a 0/1 knapsack over sums from 0 to `k − 1`.

## Approaches

### 1. There are 2^n ways to split; a split is bad when one group sums to less than k; count subsets with sum below k (knapsack over sums up to k) and remove them twice (either group can be the small one)

**Complexity.** O(n · k).

<!-- code: count_bad_splits -->

## The general form

*Count what fails instead of what works, when failures are easier to count.*

- 2518 Number of Great Partitions.
- 416 Partition Equal Subset Sum.

## Edge cases

- Total below `2k` (0).

## Related problems

- 416.
