## The task

A subsequence is *valid* if `(sub[i] + sub[i+1]) % k` is the same for every pair of neighbours. Return the longest valid subsequence.

## Background

**It alternates between two remainders.** If every neighbour sum has the same remainder, then `sub[i]` and `sub[i+2]` have the same remainder
mod `k`. So the remainders go `a, b, a, b, …` (possibly `a = b`).

**DP on the last two remainders.** `best[a][b]` is the longest valid subsequence ending with remainder `b`, where the one before had remainder
`a`. A new number with remainder `r` extends the one ending in `a` whose previous remainder was `r`: `best[a][r] = best[r][a] + 1`.

## Approaches

### 1. A valid subsequence alternates between two remainders a and b (mod k); best[a][b] = longest one ending with remainder b whose previous remainder is a; each number with remainder r extends best[r][a] for every a

**Complexity.** O(n · k).

<!-- code: remainder_pairs -->

## The general form

*A rule on every neighbour pair: find what it forces (here, alternation), then DP on the last two states.*

- 3202 Find the Maximum Length of Valid Subsequence II.
- 3201 Find the Maximum Length of Valid Subsequence I.

## Edge cases

- `k = 1` (everything is valid).

## Related problems

- 3201.
