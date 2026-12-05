## The task

Return the largest difference between two successive elements of the array **in sorted order** (0 if there are
fewer than two elements). Required: linear time and linear extra memory.

## Background

Sorting and scanning takes O(n log n). The requirement of O(n) calls for one of the two linear-time ideas for
integers.

**1. The pigeonhole argument.** Let `lo` and `hi` be the minimum and maximum. The `n` sorted values have `n − 1`
gaps that add up to `hi − lo`, so the **largest gap is at least the average**:

```text
max gap  >=  ceil( (hi − lo) / (n − 1) )  =  w
```

Now cut the value range into buckets of width `w`. Two values in the same bucket differ by less than `w`, so
**the largest gap is never between two values of one bucket**; it is always between the maximum of one non-empty
bucket and the minimum of the next non-empty one. Therefore each bucket needs to remember only its minimum and
maximum, and no bucket ever has to be sorted. One pass to fill the buckets, one pass over the buckets.

The proof technique, "the extreme is at least the average, so something of that size must exist", is the
pigeonhole principle; using it to decide what *not* to compute is the lesson.

**2. Radix sort.** Integers of bounded size can be sorted in linear time by sorting on one digit at a time,
lowest digit first, with a **stable** counting sort per digit. With 8-bit digits a 32-bit key takes 4 passes:
O(4·(n + 256)). Stability is what makes it work: the order established by the lower digits must survive the
passes on the higher ones.

Both escape the Ω(n log n) lower bound because that bound is for sorting by **comparisons** only; these methods
look inside the keys.

## Approaches

### 1. Buckets of width (max − min) / (n − 1): only gaps between buckets matter

**Complexity.** O(n) time, O(n) memory (at most n buckets).

**Choose it when** asked this question; it is the intended solution.

<!-- code: buckets -->

### 2. Radix sort, then scan

**Complexity.** O(d · (n + b)) for d digits in base b: linear for fixed-width integers. O(n) memory.

**Choose it when** a general linear-time integer sort is useful beyond this problem.

<!-- code: radix_sort -->

### 3. Comparison sort, then scan

**Complexity.** O(n log n). It misses the stated bound and is the reference version; in practice it is
competitive.

<!-- code: sort_scan -->

## The general form

*Linear-time ordering information for integers, by bucketing:*

- 164 Maximum Gap: min and max per bucket.
- 220 Contains Duplicate III: buckets of width `t + 1` in a sliding window; near values share or neighbour a
  bucket.
- 347 Top K Frequent Elements, 451 Sort Characters By Frequency: buckets indexed by frequency.
- 274 H-Index, 75 Sort Colors: counting sort on a small key range.
- 912 Sort an Array: radix or counting sort when the keys allow it.

## Edge cases

- Fewer than two elements.
- All elements equal (zero width must not be used as a bucket size).
- The largest gap next to the minimum or the maximum.
- A very large value range with few elements.

## Related problems

- 220 Contains Duplicate III, 347 Top K Frequent Elements, 912 Sort an Array, 128 Longest Consecutive Sequence.
