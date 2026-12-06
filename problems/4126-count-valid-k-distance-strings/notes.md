## The task

Count the strings of length `n` (26 letters) where `s[i] ≠ s[i + k]` for every valid `i`. Return the count modulo 10⁹ + 7.

## Background

**Separate chains.** The rule only compares positions `k` apart, so positions with the same remainder mod `k` form a chain, and chains do not affect
each other.

**One chain.** Its first letter has 26 choices; each next letter only has to differ from the one before it: 25 choices. A chain of length `L` has
`26 · 25^(L − 1)` strings.

**Chain lengths.** With `n = q · k + r`, `r` chains have `q + 1` positions and `k − r` chains have `q`. Multiply everything with fast powers.

## Approaches

### 1. The rule only links positions with the same remainder mod k, so the string splits into k separate chains; a chain of length L has 26 * 25^(L - 1) choices, and the chains have length n / k rounded up or down; multiply with fast powers

**Complexity.** O(log n).

<!-- code: chains_by_remainder -->

## The general form

*Rules that only link positions `k` apart: split into independent chains and multiply.*

- 4126 Count Valid K-Distance Strings.
- 1641 Count Sorted Vowel Strings.

## Edge cases

- `k = 1` (one chain: no two neighbours equal).

## Related problems

- 1641.
