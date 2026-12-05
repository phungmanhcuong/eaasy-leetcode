## The task

A number between 1 and `n` has been picked. The API `guess(num)` answers −1 if your guess is **higher** than the
pick, 1 if it is **lower**, and 0 if it is right. Return the pick.

## Background

**Binary search with an oracle.** There is no array: the "sorted data" is the range 1 … n, and the comparison is
an API call. Each answer halves the candidates: about log₂ n ≤ 31 calls. This is the form in which binary search
is used most often in practice: over an *answer space* with a yes/no (or lower/higher) test, as in problem 278
(first bad version) and problem 69.

**Read the API's sign convention.** The return value describes **the pick relative to the guess** ("−1: my
number is lower than your guess"). Getting this backwards is the usual first bug: `guess(mid) == -1` means *go
left*.

**Overflow.** `n` can be 2³¹ − 1, so `lo + hi` overflows a 32-bit integer; write `lo + (hi − lo) / 2`.

**Two-way versus three-way loops.** The API distinguishes three outcomes, so either style works:

- treat "equal" and "pick is lower" together (`hi = mid`) and let the range shrink to one element (the
  lower-bound template, used here);
- or return immediately on 0 and move `lo = mid + 1` / `hi = mid − 1`.

**Ternary search is not better.** Splitting into three parts needs up to two API calls per round to cut the
range to a third: 2·log₃ n ≈ 1.26·log₂ n calls in the worst case, more than binary search. The second approach
is here as the standard answer to "why not split into more parts?": one comparison gives one bit of information,
and halving uses it fully.

## Approaches

### 1. Binary search driven by the guess API

**Complexity.** O(log n) calls, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search -->

### 2. Two probes per round, cutting the range into thirds

**Complexity.** O(log n) with a larger constant (up to two calls per round).

**Choose it when** discussing why binary search is the right split.

<!-- code: ternary_search -->

## The general form

See the binary-search tables in problems 35, 69 and 278. Interactive / oracle searches:

- 374 Guess Number Higher or Lower (three-way answer).
- 278 First Bad Version (boolean answer: find the boundary).
- 375 Guess Number Higher or Lower II (guesses have a cost: minimax DP, not binary search).
- 702 Search in a Sorted Array of Unknown Size (find the range by doubling first).
- 1095 Find in Mountain Array, 852 (an API with a call limit; search for a peak, then on each side).

## Edge cases

- n = 1.
- The pick at either end of the range.
- n near 2³¹ (overflow of the midpoint).

## Related problems

- 278 First Bad Version, 375 Guess Number Higher or Lower II, 35 Search Insert Position, 702.
