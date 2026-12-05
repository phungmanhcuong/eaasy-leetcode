## The task

The *score* of an array: repeatedly replace each `a[i]` with `a[i] XOR a[i+1]` and drop the last number, until one number is left. For each
query `[l, r]`, return the largest score of any subarray of `nums[l..r]`.

## Background

**A Pascal-like rule.** The process works like Pascal's triangle with XOR instead of plus. So the score of `nums[i..j]` is the score of
`nums[i..j−1]` XOR the score of `nums[i+1..j]`. One table fills every range in O(n²).

**Best inside a range.** The best subarray of `nums[i..j]` is either the whole range, or lies inside `nums[i..j−1]` or `nums[i+1..j]`. A second
table stores that, and each query is a lookup.

## Approaches

### 1. The score of a range follows score[i][j] = score[i][j-1] XOR score[i+1][j] (the same rule as Pascal's triangle); fill this table for all ranges, then best[i][j] = max of score[i][j], best[i][j-1], best[i+1][j]; each query is a lookup

**Complexity.** O(n² + q).

<!-- code: range_scores -->

## The general form

*Range answers that combine two smaller ranges: fill an interval table once, answer queries by lookup.*

- 3277 Maximum XOR Score Subarray Queries.
- 2221 Find Triangular Sum of an Array.

## Edge cases

- A query of one number.

## Related problems

- 2221.
