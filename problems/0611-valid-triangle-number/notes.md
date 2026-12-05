## The task

Count the triples of array elements (chosen at different positions) that can be the side lengths of a
triangle.

## Background

**The triangle inequality, simplified by sorting.** Three lengths form a triangle when each is smaller than the
sum of the other two. If the sides are ordered `a ≤ b ≤ c`, two of the three inequalities hold automatically,
and only one test remains:

```text
a + b > c            (strict: a + b = c is a flat, degenerate "triangle")
```

So sort the array and count triples `i < j < k` with `a[i] + a[j] > a[k]`.

**Fix the longest side, count the pairs with two pointers.** For a fixed `k`, look for pairs among the indices
`0 … k − 1`. With `lo` at the left end and `hi` at the right end:

- if `a[lo] + a[hi] > a[k]`, then **every** index from `lo` to `hi − 1` paired with `hi` works as well (the
  array is sorted, so they are at least as large as `a[lo]`): add `hi − lo` pairs at once and move `hi` left;
- otherwise `a[lo]` is too small even with the largest available partner: move `lo` right.

Each step moves a pointer, so one value of `k` costs O(k): **O(n²) in total**, compared with O(n³) for testing
all triples. Counting a whole range of pairs in one step is what distinguishes this from the "find one pair"
use of two pointers (problems 167, 15) and makes it the template for counting (259 3Sum Smaller, 1099, 2824).

**Why fix the largest and not the smallest.** With the largest fixed, the condition on the pair is a **lower**
bound on a sum, and the two-pointer argument above works. Fixing the smallest leads to a condition involving a
difference, which is harder to count in one sweep.

**Zeros** are harmless: `0 + b > c` fails whenever `b ≤ c`.

## Approaches

### 1. Sort; fix the longest side and count pairs with two pointers

**Complexity.** O(n log n) to sort plus O(n²) for the counting.

**Choose it when** asked this question.

<!-- code: sort_two_pointers -->

### 2. Sort; for every pair binary search how many third sides are short enough

**Complexity.** O(n² log n).

**Choose it when** deriving the solution: the natural improvement over three loops.

<!-- code: sort_binary_search -->

## The general form

*Count pairs or triples under a sum bound on a sorted array, a whole range at a time:*

| Problem | Condition | Step |
|---|---|---|
| 611 Valid Triangle Number | a[lo] + a[hi] > a[k] | count hi − lo, move hi |
| 259 3Sum Smaller | a[i] + a[lo] + a[hi] < target | count hi − lo, move lo |
| 2824 Count Pairs Whose Sum is Less than Target | a[lo] + a[hi] < target | count hi − lo, move lo |
| 1099 Two Sum Less Than K | largest sum below K | track the best |
| 15 3Sum, 16 3Sum Closest | equality / nearest | single pairs |

## Edge cases

- Fewer than three numbers.
- Zeros.
- Degenerate triples (`a + b = c`).
- All elements equal (every triple counts: C(n, 3)).

## Related problems

- 259 3Sum Smaller, 15 3Sum, 976 Largest Perimeter Triangle, 2824.
