## The task

A number `x` is *lonely* if it appears exactly once and neither `x − 1` nor `x + 1` appears. Return all lonely numbers
(any order).

## Background

**Count, then check each number's neighbours** in the count map.

## Approaches

### 1. Count every number; x is lonely if it appears once and neither x - 1 nor x + 1 appears

**Complexity.** O(n).

<!-- code: count_neighbours -->

## The general form

*Rules about a value and its neighbours: one count map, then O(1) lookups.*

- 2150 Find All Lonely Numbers in the Array.
- 128 Longest Consecutive Sequence.

## Edge cases

- Repeated numbers (never lonely).

## Related problems

- 128.
