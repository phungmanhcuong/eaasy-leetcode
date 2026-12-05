## The task

List the gcd of every pair of numbers, sorted. For each query `q`, return the value at position `q` of that list.

## Background

**Too many pairs to list,** so count them by gcd instead.

**Pairs with gcd exactly `g`.** Count the numbers that are multiples of `g`; any two of them have a gcd that is a multiple of `g`. Subtract the
pairs whose gcd is exactly `2g`, `3g`, … (already counted, going from big `g` down). Over all `g`, this is `M · (1 + 1/2 + 1/3 + …)` work.

**Answering a query.** Prefix sums say how many pairs have gcd at most `g`. The answer to `q` is the first `g` whose count is bigger than `q`:
a binary search.

## Approaches

### 1. Count pairs whose gcd is exactly g, from the biggest g down: pairs where both numbers are multiples of g, minus pairs with gcd 2g, 3g, ...; prefix sums of these counts then answer 'which gcd is at sorted position q' with a binary search

**Complexity.** O(M log M + q log M) for values up to `M`.

<!-- code: gcd_counts -->

## The general form

*Count pairs by exact gcd: count multiples, subtract the bigger gcds (from the top down).*

- 3312 Sorted GCD Pair Queries.
- 1819 Number of Different Subsequences GCDs.

## Edge cases

- Equal numbers (their gcd is the number itself).

## Related problems

- 1819.
