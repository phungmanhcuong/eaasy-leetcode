## The task

Count the pairs of non-empty subsequences that use different indexes and have the same gcd. Pairs are ordered (`(seq1, seq2)` and
`(seq2, seq1)` both count). Answer modulo 10⁹ + 7.

## Background

**Each number has three choices:** first sequence, second sequence, or neither. Only the two gcds matter for the rule.

**DP over gcd pairs.** Count how many choices lead to each pair `(g1, g2)`; use 0 for "still empty" (since `gcd(0, x) = x`). At the end, add up
the pairs where both gcds are equal and not 0. Values are at most 200, so there are at most 201 × 201 pairs.

## Approaches

### 1. Go through the numbers; each one goes to the first sequence, the second, or neither; keep how many ways lead to each pair (gcd of first, gcd of second), using 0 for 'still empty'; count the pairs with equal non-zero gcds

**Complexity.** O(n · M² · log M).

<!-- code: two_gcds -->

## The general form

*Split items into two groups with a condition on both: DP over the pair of group summaries.*

- 3336 Find the Number of Subsequences With Equal GCD.
- 1819 Number of Different Subsequences GCDs.

## Edge cases

- All numbers equal.

## Related problems

- 1819.
