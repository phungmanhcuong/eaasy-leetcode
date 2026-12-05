## The task

One operation replaces any number by any integer. Make the array *continuous*: all numbers different and the
largest minus the smallest equals `n − 1` (so it is a run of consecutive integers). Return the fewest operations.

## Background

**Keep as many numbers as possible.** The final array is some range `v, v + 1, …, v + n − 1`. Numbers already
inside that range can stay (one copy of each value); everything else must change.

**Slide a window over the distinct values.** Sort the distinct values; for each right end, move the left end until
the window spans at most `n − 1`. The biggest window is the most numbers we can keep.

## Approaches

### 1. Keep the distinct values sorted; the final array covers some range [v, v + n - 1]; slide a window over the values and keep as many as fit; the rest must change

**Complexity.** O(n log n).

<!-- code: value_window -->

## The general form

*Fit items into a range of fixed width: sort and slide a window over the values.*

- 2009 Minimum Number of Operations to Make Array Continuous.
- 1838 Frequency of the Most Frequent Element.

## Edge cases

- Duplicates.
- Already continuous (0).

## Related problems

- 1838.
