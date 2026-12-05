## The task

A sorted array of distinct values was rotated at an unknown point (`[0,1,2,4,5,6,7]` → `[4,5,6,7,0,1,2]`). Find
the index of a target, or −1, in O(log n).

## Background

**What binary search really needs.** Not a sorted array, but a way to look at the middle and **discard one half
with certainty**. A rotated array is two sorted runs, the first entirely above the second. Cut it anywhere: at
most one of the two halves contains the break, so **at least one half is an ordinary sorted range**. For a sorted
range, "is the target inside?" is two comparisons with its ends. If yes, go there; if no, the target can only be
in the other half.

How to tell which half is sorted: compare the left end with the middle. `nums[lo] <= nums[mid]` means no break
between them. (`<=`, not `<`: with two elements `lo == mid`.)

**A second view: a monotone predicate.** "Is `nums[i] <= nums[last]`?" is false on the whole first run and true
on the whole second run. A predicate that flips once is exactly what binary search finds the border of; the
border is the smallest element, the rotation point (problem 153).

## Approaches

### 1. One binary search: one half is always sorted

At each step: found at `mid`? Otherwise identify the sorted half, test whether the target lies in its value
range, and keep the matching half.

**Complexity.** Time O(log n), space O(1).

**Choose it when** asked this question.

<!-- code: one_binary_search -->

### 2. Find the rotation point, then search one side

First binary search for the index of the minimum with the predicate above. Then the target is in the right run if
`target <= nums[last]`, otherwise in the left run; run a standard binary search there.

**Complexity.** Two binary searches: O(log n).

**Choose it when** the rotation point is useful anyway, or to keep each search simple: two textbook loops instead
of one with four cases.

<!-- code: find_pivot_then_search -->

## The general form

*Binary search on data that is sorted "in pieces":* find a test on the middle element that tells which side to
drop.

| Problem | Test at `mid` |
|---|---|
| 33 (this one) | which half is sorted, and is the target in it |
| 153 Find Minimum in Rotated Sorted Array | `nums[mid] <= nums[last]` |
| 81 / 154 the same with duplicates | when `nums[lo] == nums[mid] == nums[hi]` nothing can be decided: shrink by one; worst case O(n) |
| 162 Find Peak Element | is the slope at `mid` rising or falling |
| 852 Peak Index in a Mountain Array | the same |

## Edge cases

- Not rotated at all.
- One or two elements (`lo == mid`).
- The target at the first or last index, or at the break.
- A target smaller or larger than every value.

## Related problems

- 153 Find Minimum in Rotated Sorted Array, 81 Search in Rotated Sorted Array II, 162 Find Peak Element,
  704 Binary Search.
