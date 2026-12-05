## The task

Each flower blooms from `start` to `end` (both included). For each person's arrival time, count the flowers in bloom.

## Background

**Count instead of checking each flower.** At time `t`, the flowers in bloom are those that started at or before `t`,
minus those that ended **before** `t`. Sort all starts and all ends separately; each count is one binary search.

## Approaches

### 1. Flowers in bloom at time t = flowers that started at or before t minus flowers that ended before t; sort the starts and the ends and binary search both

**Complexity.** O((n + q) log n).

<!-- code: starts_minus_ends -->

## The general form

*"How many intervals cover a point?": starts so far minus ends so far.*

- 2251 Number of Flowers in Full Bloom.
- 1094 Car Pooling.

## Edge cases

- Arrival exactly at a start or an end (both count as in bloom).

## Related problems

- 1094.
