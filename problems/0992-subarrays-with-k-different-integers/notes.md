## The task

Count the subarrays that contain **exactly `k`** different integers.

## Background

**Why a single sliding window fails.** "Exactly k distinct" is not monotone: shrinking a valid window may
keep it valid or not, so there is no single "best left end" per right end.

**"At most k" is monotone.** If a window has at most `k` distinct values, so does every sub-window. For each
right end the valid left ends form a contiguous range `[left, right]`, found by the standard shrinking
window, contributing `right − left + 1` subarrays. Then

```text
exactly(k) = atMost(k) − atMost(k − 1)
```

The same identity as in [problem 930](../0930-binary-subarrays-with-sum/README.md).

**One pass with two left pointers.** Run both windows together: `wide` is the leftmost start with at most `k`
distinct values, `narrow` the leftmost start with at most `k − 1`. The starts in `[wide, narrow)` are exactly
those with `k` distinct values: add `narrow − wide`.

**Implementation notes.**

- Maintain a count per value and the number of non-zero counts (or the size of a hash map with deletions).
- Values are between 1 and `n`: an array of counters suffices in Java.

**When to think of this identity:** counting subarrays with *exactly* k odd numbers (1248), sum exactly k in a
binary array (930), exactly k distinct (992), vowels and consonants (3306).

## Approaches

### 1. Subarrays with at most k distinct values minus those with at most k - 1

**Complexity.** O(n) time (two passes), O(n) space.

**Choose it when** asked this question.

<!-- code: at_most_difference -->

### 2. One pass with two left boundaries: the window with at most k distinct values and the window with fewer than k

**Complexity.** O(n) time, O(n) space.

**Choose it when** a single pass is requested.

<!-- code: two_left_pointers -->

## The general form

See the table in [problem 930](../0930-binary-subarrays-with-sum/README.md).

- 992 Subarrays with K Different Integers.
- 340 Longest Substring with At Most K Distinct Characters, 904 Fruit Into Baskets (longest instead of
  count).
- 1248 Count Number of Nice Subarrays, 930 Binary Subarrays With Sum.
- 2799 Count Complete Subarrays in an Array (at least all distinct values).

## Edge cases

- `k = 1` (runs of equal values).
- `k` larger than the number of distinct values (0).
- A value leaving the window and returning later.
- The whole array as the only valid subarray.

## Related problems

- 930, 1248, 340, 904 Fruit Into Baskets.
