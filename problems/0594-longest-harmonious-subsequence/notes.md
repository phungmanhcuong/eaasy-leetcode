## The task

A *harmonious* array has a maximum and a minimum that differ by **exactly 1**. Return the length of the longest
harmonious **subsequence** of an array.

## Background

**The subsequence's order is irrelevant.** Only *which values* are chosen matters, not their positions: a
harmonious subsequence consists of copies of some value `x` and copies of `x + 1`, and it can include **all** of
them (a subsequence may skip freely). So the "subsequence" problem is really a counting problem:

```text
answer = max over values x (with x + 1 also present) of   count(x) + count(x + 1)
```

**"Exactly 1"** means both values must actually occur: an array of equal elements has no harmonious
subsequence (its difference is 0). Check that `x + 1` is a key, not just add a default of 0.

**Hash map of counts.** One pass to count, one pass over the distinct values with a lookup of `x + 1`. Looking
only upwards covers every pair once.

**Sorted window.** After sorting, the elements of a harmonious subsequence are contiguous. Slide a window that
never spans more than a difference of 1, and record its length whenever the difference is exactly 1.

**When a problem says "subsequence" but the condition ignores order**, sort or count. The same recognition
solves 1 / 532 (pairs by value), 2501 (longest square streak), 128 (longest consecutive sequence, by set
lookups).

## Approaches

### 1. Count the values; for each value x try count(x) + count(x + 1)

**Complexity.** O(n) time and space.

**Choose it when** asked this question.

<!-- code: count_neighbours -->

### 2. Sort, then a sliding window whose maximum minus minimum is at most 1

**Complexity.** O(n log n) time.

**Choose it when** no hash map is wanted.

<!-- code: sort_window -->

## The general form

*Group by value, then combine neighbouring values:*

- 594 Longest Harmonious Subsequence (x and x + 1).
- 128 Longest Consecutive Sequence (x, x + 1, x + 2, … by set lookups from each run's start).
- 532 K-diff Pairs in an Array (x and x + k).
- 740 Delete and Earn (choosing x forbids x − 1 and x + 1: house robber over the values).
- 2501 Longest Square Streak (x, x², x⁴, …).

## Edge cases

- All elements equal (0).
- No two values that differ by 1 (0).
- Negative values.
- Several pairs of neighbouring values with different totals.

## Related problems

- 128 Longest Consecutive Sequence, 532 K-diff Pairs in an Array, 740 Delete and Earn, 1 Two Sum.
