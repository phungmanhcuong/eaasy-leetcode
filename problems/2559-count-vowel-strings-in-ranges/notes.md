## The task

For each query `[l, r]`, count the words in that range that start and end with a vowel.

## Background

**Prefix counts.** Count the good words among the first `i` words for every `i`. Then a range count is one subtraction.

## Approaches

### 1. Mark the words that start and end with a vowel; prefix counts answer each range query with one subtraction

**Complexity.** O(n + q).

<!-- code: prefix_counts -->

## The general form

See [problem 303](../0303-range-sum-query-immutable/README.md): many range counts: prefix sums.

- 2559 Count Vowel Strings in Ranges.
- 303 Range Sum Query - Immutable.

## Edge cases

- One-letter words (start and end are the same letter).

## Related problems

- 303.
