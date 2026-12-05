## The task

Start `arr1` with `nums[0]` and `arr2` with `nums[1]`. Each next number goes to `arr1` if `arr1`'s last number is bigger than `arr2`'s,
otherwise to `arr2`. Return `arr1` followed by `arr2`.

## Background

**Just follow the rule.**

## Approaches

### 1. Follow the rule directly: compare the last numbers of the two lists and append to the one with the bigger last number

**Complexity.** O(n).

<!-- code: two_lists -->

## The general form

*Rule-following simulations: do exactly what the rule says.*

- 3069 Distribute Elements Into Two Arrays I.
- 3072 Distribute Elements Into Two Arrays II.

## Edge cases

- Equal last numbers (the number goes to `arr2`).

## Related problems

- 3072.
