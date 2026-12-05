## The task

Let `f(s)` be the frequency of the lexicographically smallest character of `s`. For each query, count the
words `W` with `f(query) < f(W)`.

## Background

**Precompute, then answer each query fast.** `f` is computed once per word; a query asks "how many
precomputed values are greater than `x`".

**Small value range: counting.** Words have at most 10 letters, so `f ∈ 1 … 10`. Count the words per value
and build **suffix counts**: `greater[v]` = number of words with `f > v`. Each query is then one lookup.

**General range: sort + binary search.** Sort the values; the number of values greater than `x` is
`m − upper_bound(x)` (`bisect_right`). O(log m) per query.

**Computing `f` in one pass.** Track the smallest letter seen and its count; reset the count when a smaller
letter appears. (`s.count(min(s))` is the two-pass one-liner.)

**"How many are greater / smaller than x" over a static set** is always one of these two tools: counting /
prefix sums when values are small integers (1365, 2389's variants), sorting + bisection otherwise (2300,
2389, 1385). When the set changes between queries: a Fenwick tree (315).

## Approaches

### 1. Compute f for every word, build counts of words with f greater than each value, answer each query by lookup

**Complexity.** O(total letters) time, O(1) extra space besides the output.

**Choose it when** asked this question.

<!-- code: suffix_counts -->

### 2. Sort the f-values of the words and binary-search each query

**Complexity.** O(total letters + (n + m) log m).

**Choose it when** the values have a large range.

<!-- code: sort_and_binary_search -->

## The general form

*Rank queries against a fixed multiset: counts with prefix sums, or sort and bisect.*

- 1170 Compare Strings by Frequency of the Smallest Character.
- 1365 How Many Numbers Are Smaller Than the Current Number.
- 2300 Successful Pairs of Spells and Potions, 2389 Longest Subsequence With Limited Sum.
- 315 Count of Smaller Numbers After Self (dynamic set).

## Edge cases

- No word with a larger value (0).
- Equal values (not counted: strict inequality).
- Words made of one repeated letter (`f` = length).

## Related problems

- 1365, 2300, 704 Binary Search.
