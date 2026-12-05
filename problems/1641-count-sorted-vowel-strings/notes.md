## The task

Count the strings of length `n` made of the vowels `a e i o u` whose letters are in sorted order.

## Background

**A sorted string is decided by its counts.** Once you know how many `a`s, `e`s, `i`s, `o`s and `u`s it has,
there is only one sorted order. So count the ways to split `n` into 5 non-negative counts.

**Stars and bars.** Splitting `n` items into 5 groups is like placing 4 dividers among `n + 4` spots:
`C(n + 4, 4)`.

**A DP gives the same answer:** `ways[v][len]` = strings of length `len` that only use the last `v` vowels.

## Approaches

### 1. A sorted vowel string is fixed by how many of each vowel it has, so count the ways to split n into 5 parts: C(n + 4, 4)

**Complexity.** O(1).

<!-- code: choose_formula -->

## The general form

*Count sorted sequences: they are just counts per value, so use "stars and bars".*

- 1641 Count Sorted Vowel Strings.
- 1621 Number of Sets of K Non-Overlapping Line Segments.

## Edge cases

- `n = 1` (5).

## Related problems

- 1621.
