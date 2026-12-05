## The task

Remove exactly `k` elements from the array. Return the smallest possible number of **different** values
left.

## Background

**A value disappears only if all its copies are removed.** To make as many values disappear as possible,
spend the removals on the values with the **fewest copies** first. Leftover removals that cannot finish a
whole group just remove some copies of a value that stays (they do not change the answer).

Count each value, sort the counts, and remove whole groups from the smallest up.

**Related:** 1338 (reduce array size to half: the same idea from the other side), 347.

## Approaches

### 1. Count each number; remove whole groups starting with the rarest numbers while k allows

**Complexity.** O(n log n) (O(n) with counting sort of the counts).

<!-- code: rarest_first -->

## The general form

*Make as many groups as possible disappear with a budget: the smallest groups first.*

- 1481 Least Number of Unique Integers after K Removals.
- 1338 Reduce Array Size to The Half.

## Edge cases

- `k = 0`.
- `k` equal to the array length (0 left).

## Related problems

- 1338.
