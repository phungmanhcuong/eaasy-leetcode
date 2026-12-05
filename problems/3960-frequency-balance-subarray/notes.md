## The task

A subarray is *frequency balanced* if it holds only one distinct value, or if every value in it appears either `f` or `2f` times for some `f`, with both
counts present. Return the length of the longest one.

## Background

**Grow from each start.** With at most 1000 numbers, try every start and extend the end one step at a time. Keep:

- each value's count;
- for each count, how many values have it.

The second table makes the check O(1): it must have exactly two keys `f` and `2f` (or the subarray has a single value).

## Approaches

### 1. From each start, grow the subarray keeping each value's count and how many values have each count; it is balanced when it has one value, or exactly two counts f and 2f

**Complexity.** O(n²).

<!-- code: grow_with_counts -->

## The general form

*Conditions on the set of counts: keep a "count of counts" table while growing the window.*

- 3960 Frequency Balance Subarray.
- 1224 Maximum Equal Frequency.

## Edge cases

- All values different (only single numbers qualify: 1).
- All values the same (the whole array).

## Related problems

- 1224.
