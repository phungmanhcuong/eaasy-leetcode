## The task

For every index `i`, find the longest course that ends with obstacle `i`: a subsequence of obstacles up to `i`,
including `i`, whose heights never go down.

## Background

**This is the longest non-decreasing subsequence, asked at every position.** The O(n log n) method from
[problem 300](../0300-longest-increasing-subsequence/README.md) keeps, for every length, the smallest possible last
height. A new obstacle `x` extends the longest course whose last height is at most `x`: binary search for the
first tail **bigger** than `x` (equal heights are allowed, so use an upper bound). Its position + 1 is the answer
for this index.

## Approaches

### 1. The longest non-decreasing subsequence ending at each index: keep the smallest possible last value for every length, and find each obstacle's place with an upper-bound binary search

**Complexity.** O(n log n).

<!-- code: tails_upper_bound -->

## The general form

See [problem 300](../0300-longest-increasing-subsequence/README.md): LIS with binary search; non-decreasing means
upper bound.

- 1964 Find the Longest Valid Obstacle Course at Each Position.
- 300 Longest Increasing Subsequence.

## Edge cases

- Equal heights (they can follow each other).

## Related problems

- 300.
