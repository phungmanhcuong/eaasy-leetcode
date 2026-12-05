## The task

One operation picks a value `x` and, for every maximal block of `x`s in `nums`, copies `target` into that block. Return the fewest operations that make
`nums` equal to `target`.

## Background

**One operation per wrong value.** A spot holding `x` that differs from `target` can only be fixed by an operation on `x`, and one such operation fixes
every spot holding `x` at once (spots already right just stay right). So count the different values found at the wrong spots.

## Approaches

### 1. One operation on value x fixes every spot that currently holds x (spots already right stay right); so the answer is the number of different values found at spots where nums and target differ

**Complexity.** O(n).

<!-- code: distinct_wrong_values -->

## The general form

*Operations that act on every copy of a value: count the values that need one.*

- 3810 Minimum Operations to Reach Target Array.
- 2357 Make Array Zero by Subtracting Equal Amounts.

## Edge cases

- Already equal (0).

## Related problems

- 2357.
