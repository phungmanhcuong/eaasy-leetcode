## The task

All numbers are digit strings of the same length. Each query `[k, trim]` keeps only the last `trim` digits of every
number and asks for the index of the `k`-th smallest (ties go to the smaller index).

## Background

**Text order works.** After trimming, all strings have the same length, so comparing them as text gives the numeric
order, even with leading zeros. And the numbers can be up to 100 digits, too big for normal integers.

**Sort for each query** by (trimmed text, index). With at most 100 numbers and 100 queries this is fast. (Sorting once per
trim length, as radix sort does, would be faster.)

## Approaches

### 1. For each query, take the last `trim` characters of every number (all the same length, so text order is number order), sort the indexes by (trimmed text, index) and pick the k-th

**Complexity.** O(q · n log n · L).

<!-- code: sort_per_query -->

## The general form

*Order numbers stored as equal-length strings: compare them as text.*

- 2343 Query Kth Smallest Trimmed Number.
- 179 Largest Number.

## Edge cases

- Equal trimmed values (the smaller index first).

## Related problems

- 179.
