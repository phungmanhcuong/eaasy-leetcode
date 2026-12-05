## The task

Remove as few numbers as possible so that the largest remaining number is at most `k` times the smallest.

## Background

**Keep a stretch of the sorted list.** Once the smallest and largest kept numbers are chosen, keeping everything between them is free. So the kept
numbers are a stretch of the sorted list, and we want the longest stretch with `last ≤ k · first`. Two pointers find it.

## Approaches

### 1. Sort; the numbers you keep form a stretch of the sorted list whose largest is at most k times its smallest; find the longest such stretch with two pointers and remove everything else

**Complexity.** O(n log n).

<!-- code: longest_window -->

## The general form

*"Keep the most items with a rule on min and max": sort, then the longest valid window.*

- 3634 Minimum Removals to Balance Array.
- 2009 Minimum Number of Operations to Make Array Continuous.

## Edge cases

- Already balanced (0).
- Large products (use 64-bit numbers).

## Related problems

- 2009.
