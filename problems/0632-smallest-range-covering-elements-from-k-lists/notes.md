## The task

Given `k` sorted lists of integers, find the **smallest range `[a, b]`** that contains at least one number from
each list. A range is smaller if it is narrower, or equally wide and starting earlier.

## Background

Two classic techniques each solve it; seeing both is the value of this problem.

**1. k pointers and a heap.** Hold one "pick" from each list, initially the first element of each. The current
range is `[min of the picks, max of the picks]`. To improve it, the only useful move is to **advance the list
that holds the minimum**: advancing any other list cannot raise the minimum and can only raise the maximum.
Replace the minimum by the next element of its list, update the maximum, compare. When the list holding the
minimum is exhausted, stop: the minimum can never be raised again, and every further range would be wider.

A **min-heap** of the picks gives the minimum; the maximum is tracked in a variable (it only grows as elements
are pushed). This is the k-way merge of problem 23 with one extra number carried along. O(N log k) for `N`
elements in total.

**2. Flatten, sort, slide a window.** Tag every number with the index of its list and sort all pairs by value.
The task becomes: *the shortest window (in value) of this sorted sequence that contains at least one element
from each of the k lists*: exactly problem 76 (Minimum Window Substring), with list indices in the role of the
required letters. A counter per list and a "number of lists covered" variable drive the window. O(N log N).

**Tie-breaking.** Both scans meet candidate ranges in increasing order of their left end, so updating only on a
**strictly** narrower range keeps the earliest among equals, as the statement requires.

## Approaches

### 1. Min-heap with one element per list, tracking the current maximum

**Complexity.** O(N log k) time, O(k) space.

**Choose it when** asked this question; it uses the sortedness of the lists directly.

<!-- code: heap_of_heads -->

### 2. Merge all (value, list) pairs, then the smallest window that covers every list

**Complexity.** O(N log N) time, O(N) space.

**Choose it when** you recognise the minimum-window problem; the lists need not even be sorted.

<!-- code: merged_sliding_window -->

## The general form

*The tightest window that covers every group:*

- 632 Smallest Range Covering Elements from K Lists (groups = lists).
- 76 Minimum Window Substring (groups = required letters with counts).
- 1675 Minimize Deviation in Array (a heap of maxima, lowering the largest).
- 2163-style "one from each" selections; 1438 (window with bounded max − min).
- 23 Merge k Sorted Lists, 373 (the k-way merge machinery).

## Edge cases

- A single list (the range is one element).
- A value common to all lists (a range of width 0).
- Duplicates within a list.
- Ties between equally narrow ranges (the earlier one).

## Related problems

- 76 Minimum Window Substring, 23 Merge k Sorted Lists, 1675 Minimize Deviation in Array, 624.
