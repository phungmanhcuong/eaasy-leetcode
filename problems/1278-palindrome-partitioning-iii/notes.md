## The task

Change as few characters of `s` as possible so that it can be split into exactly `k` non-empty pieces, each
of which is a palindrome. Return that number of changes.

## Background

**Two separate questions.**

1. **What does it cost to make one piece a palindrome?** Compare the piece with its mirror image: each pair
   of mismatched characters (`s[i]` vs `s[j]`) needs one change. Build a table for all pieces:

   ```text
   cost[i][j] = cost[i+1][j−1] + (s[i] ≠ s[j])
   ```

2. **How to cut into `k` pieces?** `best[p][i]` = fewest changes to cut the first `i` characters into `p`
   pieces. The last piece is `s[j..i)`:

   ```text
   best[p][i] = min over j of  best[p−1][j] + cost[j][i−1]
   ```

**Pieces must be non-empty**, so the first `i` characters must hold at least `p` pieces (`j ≥ p − 1`).

**Sizes.** `n ≤ 100`, `k ≤ n`: O(n² · k) = 10⁶ steps.

**Pattern: "cost of one piece" table + "split into pieces" DP.** Also 132 (fewest cuts so that every piece
is a palindrome), 1335 (job schedule in d days), 410 (split array largest sum), 813.

## Approaches

### 1. Precompute the changes needed to make each substring a palindrome, then split the string into k parts by DP

**Complexity.** O(n² · k) time, O(n² + n · k) space.

<!-- code: cost_table_and_partition_dp -->

## The general form

*Split a sequence into k consecutive pieces: DP over (pieces used, prefix length).*

- 1278 Palindrome Partitioning III.
- 132 Palindrome Partitioning II.
- 1335 Minimum Difficulty of a Job Schedule.
- 410 Split Array Largest Sum, 813 Largest Sum of Averages.

## Edge cases

- `k = 1` (make the whole string a palindrome).
- `k = n` (every letter is a palindrome: 0).
- The string already splits into palindromes.

## Related problems

- 132, 1335, 410.
