## The task

The *power* of a subsequence is how many of **its own** subsequences add up to `k`. Return the sum of the power of all subsequences of
`nums`, modulo 10⁹ + 7.

## Background

**Count pairs instead.** The answer counts pairs (outer subsequence, inner subsequence of it with sum `k`). For each number there are
three choices:

- not in the outer one;
- in the outer one but not the inner one;
- in both.

Only the inner sum matters for the rule, so `ways[s]` counts the choices so far with inner sum `s`. The first two choices keep the sum
(that doubles the count); the third adds `x`:

```text
ways[s] = 2 * ways[s] + ways[s - x]
```

## Approaches

### 1. Count (outer subsequence, inner subsequence summing to k) pairs: each number is left out, in the outer only, or in both; ways[s] = inner sums so far, and each number does ways[s] = 2 * ways[s] + ways[s - x]

**Complexity.** O(n · k).

<!-- code: three_way_dp -->

## The general form

*"Sum over all subsets of a count over sub-subsets": count the (outer, inner) pairs with one choice per item.*

- 3082 Find the Sum of the Power of All Subsequences.
- 2915 Length of the Longest Subsequence That Sums to Target.

## Edge cases

- No way to reach `k` (0).

## Related problems

- 2915.
