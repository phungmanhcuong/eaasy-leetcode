## The task

A string of length `len` is a *semi-palindrome* if for some `d` with `1 ≤ d < len` and `len % d == 0`, splitting the letters by
their position modulo `d` gives groups that are all palindromes. Cut `s` into exactly `k` pieces and change as few letters as
possible so that every piece is a semi-palindrome.

## Background

**Step 1: the cost of one piece.** For each substring, try every allowed `d`. For each group (letters at positions `r`, `r + d`,
`r + 2d`, …), count the letter pairs that differ when read from both ends. The cost of the piece is the best `d`. A piece of
length 1 has no allowed `d`, so it can never be used.

**Step 2: cut the string.** `dp[i][p]` is the fewest changes to cut the first `i` letters into `p` pieces. The last piece is some
`s[start..i−1]`, so `dp[i][p] = min over start of dp[start][p − 1] + cost(start, i)`.

The string has at most 200 letters, so both steps are fast enough.

## Approaches

### 1. First work out, for every substring, the fewest changes that make it a semi-palindrome (try every divisor d of its length); then dp[i][p] = fewest changes to cut the first i letters into p good pieces

**Complexity.** About O(n³ + n² · k).

<!-- code: cost_then_split -->

## The general form

*Cut a string into k pieces with a cost per piece: work out each piece's cost first, then DP over (prefix length, pieces).*

- 2911 Minimum Changes to Make K Semi-palindromes.
- 1278 Palindrome Partitioning III.

## Edge cases

- Pieces of length 1 (never allowed).

## Related problems

- 1278.
