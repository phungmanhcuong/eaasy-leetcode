## The task

The *power* of a subsequence is the smallest difference between any two of its numbers. Add up the power of every subsequence of length
`k`, modulo 10⁹ + 7.

## Background

**Sort first.** Then the smallest difference is the smallest gap between neighbours in the subsequence.

**Count by threshold.** A subsequence with power `P` can be counted as "1 for every unit step up to `P`". So:

```text
sum of powers = sum over thresholds d of (number of k-subsequences with power >= d) × (step size to d)
```

Only the pairwise differences can be powers, so only those thresholds matter (at most 1225 of them).

**Counting "all gaps at least d".** A DP over (last chosen index, how many chosen). The previous chosen number must be at least `d`
smaller, so it comes from a prefix of the sorted array; prefix sums make each step O(1).

## Approaches

### 1. Sort; the answer is a sum over thresholds d of (how many k-subsequences have all gaps at least d) times the step to the next threshold; count those subsequences with a DP over (last index, size) for each possible gap value

**Complexity.** O(n² · n · k) = O(n⁴) for `n ≤ 50`.

<!-- code: threshold_counts -->

## The general form

*Sum of a minimum over all subsets: sum over thresholds of "how many subsets have minimum at least d".*

- 3098 Find the Sum of Subsequence Powers.
- 891 Sum of Subsequence Widths.

## Edge cases

- Equal numbers (power 0).

## Related problems

- 891.
