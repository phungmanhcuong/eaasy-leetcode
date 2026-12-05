## The task

At time `t` (from 0), the character at `order[t]` turns into `*`. The string is *active* once at least `k` substrings contain a `*`. Return the
first time it is active, or −1.

## Background

**More stars, more such substrings.** So binary search the time.

**Counting for a given time.** Count the substrings with no star and subtract from all `n(n+1)/2` substrings. Star-free substrings live inside the
gaps between stars: a gap of length `g` has `g(g+1)/2` of them (adding the current gap length at each position does the same).

## Approaches

### 1. More stars never lower the count, so binary search the time; for a time t, star the first t + 1 positions of order and count substrings with a star as all substrings minus those inside star-free gaps

**Complexity.** O(n log n).

<!-- code: search_time -->

## The general form

*"First time a growing count passes k": binary search the time, count from scratch for each check.*

- 3639 Minimum Time to Activate String.
- 1482 Minimum Number of Days to Make m Bouquets.

## Edge cases

- `k` larger than the number of substrings (−1).

## Related problems

- 1482.
