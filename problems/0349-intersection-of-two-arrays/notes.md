## The task

Return the values that occur in both of two arrays. Each value appears **once** in the result, in any order.

## Background

A **set intersection**. Two standard implementations, and the choice between them is a recurring design
decision:

**Hash set.** Put one array into a set (O(m)), then test each element of the other (O(1) expected per test).
Total O(m + n) time, O(m) extra memory. Building the set from the **smaller** array minimises memory.

**Sort and merge.** Sort both arrays and advance two pointers as in the merge of problem 88: the smaller head
moves; equal heads are a common value. O(m log m + n log n) time, and no memory beyond the sort. If the inputs
are **already sorted**, this is O(m + n) with O(1) memory and beats the hash set.

**A third option when one array is much smaller:** binary search each of its elements in the other (sorted)
array: O(m log n).

Because the result is a *set*, a common value must be reported once even when it is repeated in both inputs:
the hash version collects into a set; the merge version compares with the last value written.

Problem 350 asks for the same thing **with multiplicities**.

## Approaches

### 1. Put one array in a set, test the other against it

**Complexity.** O(m + n) expected time, O(m) space.

**Choose it when** asked this question.

<!-- code: hash_set -->

### 2. Sort both, walk them with two pointers, skip duplicates

**Complexity.** O(m log m + n log n) time; O(1) extra besides the sort (the copies here keep the inputs intact).

**Choose it when** the inputs are sorted already, or memory is tight.

<!-- code: sort_two_pointers -->

## The general form

*Combine two collections by membership:*

| Problem | Operation | Detail |
|---|---|---|
| 349 Intersection of Two Arrays | intersection of sets | each value once |
| 350 Intersection of Two Arrays II | intersection of multisets | `min` of the counts |
| 2215 Find the Difference of Two Arrays | set differences | both directions |
| 2248 Intersection of Multiple Arrays | intersection of many sets | count in how many arrays a value occurs |
| 1213 Intersection of Three Sorted Arrays | three sorted inputs | three pointers |
| 986 Interval List Intersections | intersection of interval lists | two pointers on intervals |

## Edge cases

- No common value (an empty result).
- Duplicates in both arrays (one entry in the result).
- Arrays of very different lengths.

## Related problems

- 350 Intersection of Two Arrays II, 2215, 2248, 88 Merge Sorted Array.
