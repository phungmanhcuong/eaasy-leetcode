## The task

Given an array sorted in non-decreasing order (possibly with negative numbers), return the squares of its
elements, sorted.

## Background

**Squaring breaks the order only because of the negatives.** The squares of the negative part are decreasing,
those of the non-negative part increasing: the array of squares is "V-shaped", two sorted runs meeting at the
element closest to zero.

**Merge from the outside in.** The **largest** square is at one of the two ends (the value with the largest
absolute value). Compare the ends, write the larger square at the back of the result, move that pointer
inwards, repeat. O(n), one pass, no search for the turning point.

**Equivalent: merge from the inside out.** Find the first non-negative element (binary search) and merge the
two runs outward as in merge sort, producing ascending order directly. Filling from the back avoids locating
the split.

**The baseline** is square-and-sort, O(n log n): correct, and the answer to give first before the follow-up
"can you do it in O(n)?".

**Pattern.** *When the extremes of a sorted array are the candidates for the next output, use two pointers at
the ends:* 167 (two sum II), 11 (container with most water), 881, 360 (sort transformed array: the same idea
for a parabola `ax² + bx + c`).

## Approaches

### 1. The largest square is at one of the two ends: fill the result from the back

**Complexity.** O(n) time.

**Choose it when** asked this question.

<!-- code: two_pointers_from_ends -->

### 2. Square everything and sort

**Complexity.** O(n log n) time.

<!-- code: square_and_sort -->

## The general form

*A sorted array transformed by a unimodal function: merge the two monotone runs.*

- 977 Squares of a Sorted Array.
- 360 Sort Transformed Array (quadratic function).
- 88 Merge Sorted Array (fill from the back).
- 167 Two Sum II, 11 Container With Most Water (ends inward).

## Edge cases

- All negative (reversed order of squares).
- All non-negative (unchanged order).
- Equal absolute values on both sides.
- A single element.

## Related problems

- 360 Sort Transformed Array, 88 Merge Sorted Array, 167.
