## The task

A sorted array holds distinct integers. Return the index of a target if it is present; otherwise the index where
it would have to be inserted to keep the order. Required time: O(log n).

## Background

Both halves of the question have the same answer: **the first index whose value is ≥ target**. If the target is
present, that is its index; if not, that is where it belongs. This is the *lower bound* (see problem 34 for the
full discussion and the template).

The one detail that sets it apart from "find a value": the answer can be `n`, one past the last index. The search
range must therefore start as `[0, n]`, not `[0, n − 1]`.

**Midpoint without overflow.** `(lo + hi) / 2` overflows in Java when both are above 2³⁰. Two safe forms:
`lo + (hi − lo) / 2`, or `(lo + hi) >>> 1` (the unsigned shift reads the overflowed sum correctly). The famous bug
of this kind sat in the JDK's own `binarySearch` for nine years.

## Approaches

### 1. Lower bound

**Complexity.** Time O(log n), space O(1).

**Choose it when** asked this question.

<!-- code: lower_bound -->

### 2. The standard library's binary search

Python's `bisect_left` *is* lower bound. Java's `Arrays.binarySearch` returns the index when found and
`−(insertion point) − 1` when not; the encoding makes room for insertion point 0.

**Complexity.** The same.

**Choose it when** writing real code. In Java, remember that with duplicates `Arrays.binarySearch` returns *some*
matching index, not the first; here the values are distinct, so it is fine.

<!-- code: library -->

## The general form

See [problem 34](../0034-find-first-and-last-position-of-element-in-sorted-array/README.md): every "first index
where a monotone condition becomes true" is this loop with another condition.

## Edge cases

- Target smaller than everything (answer 0) and larger than everything (answer `n`).
- A single element.

## Related problems

- 34 Find First and Last Position of Element in Sorted Array, 704 Binary Search, 278 First Bad Version,
  74 Search a 2D Matrix.
