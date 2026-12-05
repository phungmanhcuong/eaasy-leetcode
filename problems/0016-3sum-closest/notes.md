## The task

From a list of integers choose three whose sum is as close as possible to a target, and return that sum. The
input guarantees a unique closest sum.

## Background

This is 3Sum (problem 15) with "equal to" replaced by "closest to". The skeleton stays: **sort, fix one value, run
two pointers on the rest**. What changes is the question asked at each pointer position.

Why the pointer moves stay valid for an optimisation target: with `i` fixed, if the current sum is below the
target, then every pair that keeps `lo` and uses a smaller `hi` gives an even smaller sum, which is **further**
from the target. So all of them are worse than the current candidate and `lo` can be dropped. The elimination
argument proves "cannot be better", which is what an optimisation needs, instead of "cannot be equal".

## Approaches

### 1. Sort, fix one value, two pointers, track the best distance

At each position compare `|sum − target|` with the best distance so far; move `lo` up when the sum is too small,
`hi` down when too large; return at once on an exact hit.

**Complexity.** Time O(n²), extra space what the sort needs.

**Choose it when** asked this question.

> [!NOTE]
> Skipping duplicate values, which 3Sum needs for correctness, is only an optional speed-up here: a repeated
> triple gives the same sum and cannot change the answer.

<!-- code: sort_two_pointers -->

### 2. Brute force, every triple

**Complexity.** Time O(n³); with n up to 500 that is about 2·10⁷ triples, slow in Python. Kept as the reference
version.

<!-- code: brute_force -->

## The general form

*k-sum with a different question at the pointer step*, all on the same skeleton:

| Problem | At each `(lo, hi)` |
|---|---|
| 15 3Sum | record when `sum == 0`, skip duplicates |
| 16 3Sum Closest | keep the smallest `abs(sum − target)` |
| 259 3Sum Smaller | when `sum < target`, add `hi − lo` to a counter |
| 611 Valid Triangle Number | fix the largest side; when `a + b > c`, add `hi − lo` |
| 18 4Sum | one more outer loop |

## Edge cases

- Exactly three values.
- Target far outside the range of possible sums.
- An exact hit.
- Negative values and a negative target.

## Related problems

- 15 3Sum, 18 4Sum, 259 3Sum Smaller, 1 Two Sum.
