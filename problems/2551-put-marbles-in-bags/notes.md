## The task

Split the marbles (in order) into `k` non-empty bags. A bag with marbles `i..j` costs `weights[i] + weights[j]`. Return
(the most expensive split's total) − (the cheapest split's total).

## Background

**Only the cuts matter.** The total of any split is `weights[0] + weights[n − 1]` plus, for each of the `k − 1` cuts
between `i` and `i + 1`, the amount `weights[i] + weights[i + 1]` (the end of one bag and the start of the next).

**So:** the most expensive split uses the `k − 1` biggest pair sums, the cheapest uses the `k − 1` smallest. The ends cancel
in the difference.

## Approaches

### 1. Every bag costs its first plus its last marble, so the total is w[0] + w[n-1] plus, for each cut between i and i + 1, w[i] + w[i+1]; choose k - 1 cuts: the largest pair sums minus the smallest pair sums

**Complexity.** O(n log n).

<!-- code: pair_sums -->

## The general form

*Costs that depend only on where you cut: price each cut, then pick the best cuts.*

- 2551 Put Marbles in Bags.
- 1013 Partition Array Into Three Parts With Equal Sum.

## Edge cases

- One bag (0).

## Related problems

- 1013.
