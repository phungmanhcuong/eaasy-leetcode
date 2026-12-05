## The task

Choose a team of players with the highest total score. There must be no *conflict*: a younger player may not
have a strictly higher score than an older player. Players of the same age never conflict.

## Background

**Sort by age, and by score within the same age.** Then a team has no conflict exactly when, going through
it in this order, the scores **never go down**. (Sorting equal ages by score lets same-age players appear in
non-decreasing order, so they never block each other.)

**Now it is the longest increasing subsequence, with sums.** `best[i]` = the highest team score whose last
member (in sorted order) is player `i`: player `i`'s score plus the best `best[j]` for an earlier `j` whose
score is not higher.

**Faster:** a Fenwick tree over scores gives O(n log n), but O(n²) is fine for 1,000 players.

**Related:** 300 (longest increasing subsequence), 354 (Russian doll envelopes: sort one key, LIS on the
other), 1691.

## Approaches

### 1. Sort players by (age, score); then a team has no conflict when scores never go down along this order; best[i] = largest team score ending with player i

**Complexity.** O(n²) time, O(n) space.

<!-- code: sort_then_dp -->

## The general form

*Two-key "no conflict" rules: sort by one key, then a longest-increasing-subsequence DP on the other.*

- 1626 Best Team With No Conflicts.
- 354 Russian Doll Envelopes.
- 300 Longest Increasing Subsequence.

## Edge cases

- Players of the same age (they never conflict).
- One player.

## Related problems

- 354, 300.
