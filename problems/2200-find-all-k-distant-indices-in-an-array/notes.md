## The task

Return, in increasing order, every index `i` that is within distance `k` of some index `j` where `nums[j] = key`.

## Background

**Each key covers a window `j − k … j + k`.** Walk the keys from left to right and add the indexes of each window that
were not added yet. Remembering the first index not added yet avoids duplicates, and every index is added once.

## Approaches

### 1. Every key at j marks the indexes j - k .. j + k; walk the keys in order and add the marked indexes not added yet

**Complexity.** O(n).

<!-- code: sweep_ranges -->

## The general form

*Union of windows around marked points: sweep from left to right, remembering how far you have covered.*

- 2200 Find All K-Distant Indices in an Array.
- 56 Merge Intervals.

## Edge cases

- Overlapping windows.
- The key does not appear.

## Related problems

- 56.
