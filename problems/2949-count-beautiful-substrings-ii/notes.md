## The task

Same as [problem 2947](../2947-count-beautiful-substrings-i/README.md), but with up to 5 · 10⁴ letters: count the substrings with as
many vowels as consonants where (vowels × consonants) is divisible by `k`.

## Background

**Simplify the rule.** With equal counts `v`, the product is `v · v`. And `v · v` is divisible by `k` exactly when `v` is a multiple of
`m`, the smallest number with `m · m` divisible by `k`. (Example: for `k = 8`, `m = 4`.) Such a substring has length `2v`, so its length
is a multiple of `2m`.

**Two conditions, both about prefixes.** Use the balance "vowels minus consonants" of each prefix.

- Equal vowels and consonants: the two prefixes have the **same balance**.
- Length a multiple of `2m`: the two prefix lengths are the **same modulo `2m`**.

So count the pairs of prefixes with the same key `(balance, length mod 2m)`, using a map.

## Approaches

### 1. v * v must be divisible by k, which means v is a multiple of the smallest m with m * m % k == 0; so a good substring has equal vowels and consonants and a length that is a multiple of 2m; count pairs of prefixes with the same (balance, index mod 2m)

**Complexity.** O(n + √k).

<!-- code: balance_and_position -->

## The general form

*Count substrings that need several conditions: turn each condition into a part of a prefix key, then count equal keys.*

- 2949 Count Beautiful Substrings II.
- 525 Contiguous Array.

## Edge cases

- `k = 1` (every balanced substring counts).

## Related problems

- 2947, 525.
