## The task

One operation swaps any two numbers. Return the fewest swaps that put every 0 at the end.

## Background

**Count what is in the wrong area.** With `z` zeros, the last `z` places must end up holding them. Each non-zero number in those places must leave,
and one swap with a zero from the front fixes it. Fewer swaps cannot work, because one swap moves only one number out of that area.

## Approaches

### 1. With z zeros, the last z places must hold the zeros; each non-zero number sitting there swaps with a zero from the front, so the answer is the number of non-zero numbers in the last z places

**Complexity.** O(n).

<!-- code: count_misplaced -->

## The general form

*Minimum swaps to fill an area with one kind of item: count the wrong items already inside it.*

- 3936 Minimum Swaps to Move Zeros to End.
- 2134 Minimum Swaps to Group All 1's Together II.

## Edge cases

- No zeros (0).

## Related problems

- 283, 2134.
