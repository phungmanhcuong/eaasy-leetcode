## The task

Dominoes `[a, b]` and `[c, d]` are equivalent if they are equal or one is the other rotated. Count the
pairs `i < j` of equivalent dominoes.

## Background

**Canonical form.** A domino is an **unordered pair**: represent it as `(min, max)`. Equivalent dominoes
then have identical keys.

**Counting pairs among equal keys.** Either accumulate while scanning (each new item pairs with all
earlier items of the same key), or count the keys first and add `c · (c − 1) / 2` per key. Both are O(n).

**Small key space.** Values are 1-9: the key fits in `min · 10 + max`, an index into a 100-cell array.

**The pattern** (see [problem 929](../0929-unique-email-addresses/README.md)): *normalise, then count with
a hash map.* The same one-pass "pairs with earlier equal items" loop solves 1512 (number of good pairs),
2001 (interchangeable rectangles: reduced ratio as key), 1010 (complementary remainders), 447.

## Approaches

### 1. Normalise each domino to (smaller, larger); every earlier domino with the same key forms a pair

**Complexity.** O(n) time, O(1) space.

<!-- code: count_by_canonical_key -->

## The general form

*Count pairs of equivalent items: canonical key + running counts.*

- 1128 Number of Equivalent Domino Pairs.
- 1512 Number of Good Pairs.
- 2001 Number of Pairs of Interchangeable Rectangles.
- 1072 Flip Columns For Maximum Number of Equal Rows.
- 49 Group Anagrams.

## Edge cases

- Doubles `[x, x]` (rotation changes nothing).
- All dominoes equivalent (`n(n − 1)/2`).
- A single domino.

## Related problems

- 1512, 2001, 1072.
