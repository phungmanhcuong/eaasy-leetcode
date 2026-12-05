## The task

The *width* of a sequence is its maximum minus its minimum. Return the sum of the widths of **all non-empty
subsequences** of `nums`, modulo 10⁹ + 7 (`n` up to 10⁵).

## Background

There are 2ⁿ subsequences. Two observations make the sum computable.

**1. Order is irrelevant: sort.** The width depends only on which elements are chosen, not on their positions.
Sorting changes neither the set of subsequences (as sets of elements) nor their widths.

**2. Split the width and count contributions.**

```text
Σ width = Σ (max of S)  −  Σ (min of S)
```

In the sorted array, `a[i]` is the **maximum** of exactly the subsequences that contain it and otherwise only
elements from positions `0 … i − 1`: `2^i` of them. Symmetrically it is the **minimum** of `2^(n−1−i)`
subsequences. So

```text
answer = Σ a[i] · (2^i − 2^(n−1−i))
```

(With equal values, ties are broken by position: each subsequence still has exactly one "maximum position" and
one "minimum position", so nothing is counted twice.)

**Regrouping.** The coefficient `2^i` appears with `+a[i]` and with `−a[n−1−i]`:
`answer = Σ (a[i] − a[n−1−i]) · 2^i`: one pass with a running power, no array of powers.

**Modular arithmetic.** Precompute or carry powers of two modulo the prime; differences can be negative: add
the modulus back in Java (Python's `%` is already non-negative).

**The contribution technique again**: *sum over all subsets of f(S) = Σ over elements of (value × number of
subsets in which the element plays the role)*: 828, 907, 2104, 1498 (subsequences with min + max ≤ target),
2681.

## Approaches

### 1. Sort; element i is the maximum of 2^i subsequences and the minimum of 2^(n-1-i)

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: contribution_after_sorting -->

### 2. The same sum regrouped: (a[i] - a[n-1-i]) * 2^i

**Complexity.** O(n log n) time, O(1) extra space.

**Choose it when** the powers array is to be avoided.

<!-- code: paired_differences -->

## The general form

See the table in [problem 828](../0828-count-unique-characters-of-all-substrings-of-a-given-string/README.md).

*Sum of (max − min) over all subsets: sort, then each element counts as a maximum and as a minimum.*

- 891 Sum of Subsequence Widths (subsequences: powers of two).
- 2104 Sum of Subarray Ranges, 907 Sum of Subarray Minimums (contiguous: monotonic stacks).
- 1498 Number of Subsequences That Satisfy the Given Sum Condition (sort + two pointers + powers of two).
- 2681 Power of Heroes.
- 1863 Sum of All Subset XOR Totals (per-bit contribution).

## Edge cases

- A single element (width 0).
- Equal elements.
- Large `n` (powers of two only modulo the prime).

## Related problems

- 2104 Sum of Subarray Ranges, 907, 1498, 2681 Power of Heroes.
