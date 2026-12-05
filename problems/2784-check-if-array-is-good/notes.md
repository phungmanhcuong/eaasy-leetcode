## The task

`base[n]` is `[1, 2, …, n − 1, n, n]`. Is the array a reordering of `base[n]` for some `n`?

## Background

**The length fixes `n`:** it must be `length − 1`. Then check that 1 to `n − 1` appear once and `n` appears twice.

## Approaches

### 1. With n = length - 1, the array must hold 1 to n - 1 once each and n twice; count the values and check

**Complexity.** O(n).

<!-- code: count_values -->

## The general form

*"Is it a permutation of X": count the values, or sort and compare.*

- 2784 Check if Array is Good.
- 1502 Can Make Arithmetic Progression From Sequence.

## Edge cases

- `[1, 1]` (n = 1).

## Related problems

- 1502.
