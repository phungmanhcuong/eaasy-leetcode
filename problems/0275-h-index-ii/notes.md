## The task

The citation counts of a researcher's papers are given **sorted in ascending order**. Return the h-index (the
largest `h` such that at least `h` papers have at least `h` citations) in logarithmic time.

## Background

Problem 274 defined the h-index and solved it by counting or sorting. Here the sorting is done, and the required
running time rules out a scan: the task is to recognise a **monotone predicate** and binary search its border.

**Index `i` splits the papers.** In ascending order there are `n − i` papers at positions `i … n − 1`, and each
has at least `citations[i]` citations. So if

```text
citations[i] >= n − i
```

then `n − i` papers have at least `n − i` citations: `h ≥ n − i`.

**The predicate is monotone in `i`.** Moving right, `citations[i]` does not decrease and `n − i` decreases. So
once the condition holds it keeps holding: false, false, …, true, true. The **first** index where it is true
gives the largest `n − i`, the h-index. If it is never true, the answer is 0, which the half-open search range
`[0, n]` delivers without a special case (`n − n = 0`).

This is exactly the "first true" template of problem 34 with a predicate that compares a value with a function
of its own index. That shape, `a[i]` against something that depends on `i`, is common: 852 peak of a mountain,
1539 k-th missing positive (`a[i] − i − 1` missing numbers before index `i`), 540 single element in a sorted
array (parity of `i`).

## Approaches

### 1. Binary search for the first index where citations[i] ≥ n − i

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search -->

### 2. Scan for the first such index

**Complexity.** O(n): it does not meet the required bound, and is the reference version.

<!-- code: linear_scan -->

## The general form

See the "first true index" discussion in [problem 34](../0034-find-first-and-last-position-of-element-in-sorted-array/README.md).
Predicates of the form "value at `i` compared with a function of `i`":

| Problem | Predicate at index `i` |
|---|---|
| 275 H-Index II | `citations[i] ≥ n − i` |
| 1539 Kth Missing Positive Number | `arr[i] − i − 1 ≥ k` |
| 540 Single Element in a Sorted Array | the pair starting at an even index is broken |
| 852 Peak Index in a Mountain Array | `arr[i] > arr[i + 1]` |
| 1060 Missing Element in Sorted Array | missing count up to `i` ≥ k |

## Edge cases

- No paper qualifies (all zeros): 0.
- Every paper qualifies: `n`.
- One paper.

## Related problems

- 274 H-Index, 34 Find First and Last Position of Element in Sorted Array, 1539 Kth Missing Positive Number,
  278 First Bad Version.
