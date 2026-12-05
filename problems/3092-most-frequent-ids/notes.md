## The task

Each step adds `freq[i]` copies of ID `nums[i]` (or removes them, if negative). After each step, return the count of the most frequent ID
(0 if the collection is empty).

## Background

**We need the biggest count, while counts go up and down.**

- Java: a sorted map from count to how many IDs have it. Its largest key is the answer.
- Python: a max-heap of (count, ID). Old entries stay in the heap but are thrown away when they reach the top and no longer match the
  ID's current count ("lazy deletion").

## Approaches

### 1. Keep each ID's count, and a sorted map from count to how many IDs have it; after each step, the largest key of that map is the answer

**Complexity.** O(n log n).

<!-- code: count_of_counts -->

## The general form

*"Current maximum" while values change: a sorted map of values, or a heap with lazy deletion.*

- 3092 Most Frequent IDs.
- 2671 Frequency Tracker.

## Edge cases

- The collection becomes empty (0).

## Related problems

- 2671.
