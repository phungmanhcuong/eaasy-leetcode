## The task

Count the pairs `i < j` with `nums[i] + nums[j] < target`.

## Background

**Sort, then use two pointers.** Order does not matter for pairs, so sort. Put one pointer at each end.

- If the two ends add up to less than `target`, the left number also works with everything between the pointers. Count them
  all and move the left pointer.
- Otherwise the right number is too big for any partner that is left. Move the right pointer.

## Approaches

### 1. Sort; with one pointer at each end, if the two ends add up to less than target, the left number pairs with everything up to the right pointer; move the left pointer, otherwise move the right one

**Complexity.** O(n log n).

<!-- code: two_pointers -->

## The general form

*Count pairs with a sum below a limit: sort, then two pointers.*

- 2824 Count Pairs Whose Sum is Less than Target.
- 1. Two Sum.

## Edge cases

- No pair works (0).

## Related problems

- 1.
