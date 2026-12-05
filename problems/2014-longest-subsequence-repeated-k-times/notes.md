## The task

Find the longest string `seq` such that `seq` repeated `k` times is a subsequence of `s`. If several are longest,
return the largest in dictionary order; return `""` if none.

## Background

**Few letters and short answers.** A letter can only appear in `seq` if it appears at least `k` times in `s`. And
`seq · k` cannot be longer than `s`, so `seq` has at most `n / k` letters (`n < 8k`, so at most 7).

**Grow candidates letter by letter (BFS).** Start from `""`. Extend each candidate with each usable letter, and keep
it only if its `k`-fold repeat is still a subsequence of `s` (a two-pointer check). A candidate that fails can never
become good by adding letters, so it is dropped. The last non-empty level holds the longest ones; pick the largest.

## Approaches

### 1. Only letters that appear at least k times can be used, and the answer has at most n / k letters; grow candidate strings letter by letter (BFS), keeping those whose k-fold repeat is a subsequence; the last level holds the longest, take the largest

**Complexity.** Small: at most a few thousand candidates, each checked in O(n).

<!-- code: grow_candidates -->

## The general form

*Search for the best string when it must be short: grow candidates and prune those that already fail.*

- 2014 Longest Subsequence Repeated k Times.
- 392 Is Subsequence.

## Edge cases

- No letter appears `k` times (`""`).
- Ties in length (the largest).

## Related problems

- 392.
