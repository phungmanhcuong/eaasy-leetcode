## The task

In a **sorted** array every element appears exactly twice, except one that appears once. Find it in O(log n)
time and O(1) space.

## Background

**The linear solution** ignores the order: XOR everything (problem 136), O(n). The logarithmic bound demands
binary search, and binary search needs a **property that is true on one side of the answer and false on the
other**.

**The property: where do pairs start?** Before the single element, the pairs occupy indices (0, 1), (2, 3),
(4, 5), …: each pair **starts at an even index**. The single element shifts everything after it by one, so from
there on pairs start at **odd** indices.

```text
index:  0 1 2 3 4 5 6 7 8
value:  1 1 2 3 3 4 4 8 8
        └─┘ ↑ └─┘ └─┘ └─┘
       even  single  pairs now start at odd indices
```

So for an **even** index `m`:

```text
nums[m] == nums[m + 1]   →  the pairing is undisturbed up to here: the single is to the right (lo = m + 2)
nums[m] != nums[m + 1]   →  the disturbance has happened: the single is at m or to the left (hi = m)
```

The predicate "pairing broken at even index m" is false, …, false, true, …, true: a first-true search. Rounding
the midpoint down to an even index keeps the test uniform; `m ^ 1` (the partner index: `m + 1` for even `m`,
`m − 1` for odd) is a common shorthand for the same comparison.

`m + 1` is always in range: the array has odd length and `m < hi`.

**The lesson.** Binary search does not need sorted *values*; it needs a **monotone predicate over positions**.
Sortedness is used here only to guarantee that equal elements are adjacent. Other problems where the predicate
is structural: 162 (peak: compare with the right neighbour), 153 (rotation point: compare with the last
element), 278 (first bad version).

## Approaches

### 1. Binary search on even indices: before the single element pairs start at even positions

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: binary_search_pairs -->

### 2. XOR of everything

**Complexity.** O(n) time, O(1) space: correct, but it does not meet the required bound.

**Choose it when** the array is not sorted (problem 136).

<!-- code: xor_all -->

## The general form

*Binary search on a structural predicate:*

| Problem | Predicate at mid |
|---|---|
| 540 Single Element in a Sorted Array | is the pair starting at the even index intact? |
| 162 Find Peak Element | is the slope rising towards the right? |
| 153 Find Minimum in Rotated Sorted Array | is nums[mid] greater than the last element? |
| 1095 Find in Mountain Array | rising or falling at mid |
| 1060 Missing Element in Sorted Array | how many numbers are missing up to mid |
| 1539 Kth Missing Positive Number | missing count before index mid |

## Edge cases

- A single element.
- The single element at the first or the last position.
- The single element adjacent to pairs of nearby values.

## Related problems

- 136 Single Number, 162 Find Peak Element, 153 Find Minimum in Rotated Sorted Array, 1539.
