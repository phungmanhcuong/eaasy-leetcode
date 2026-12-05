## The task

One operation subtracts 1 from any number. Return the fewest operations to make the sum divisible by `k`.

## Background

**Only the sum matters.** Each operation lowers the sum by 1, so the sum must drop by its remainder mod `k`. The numbers are big enough to allow it
(the remainder is at most the sum).

## Approaches

### 1. Each operation lowers the sum by 1, so the fewest operations is the sum modulo k

**Complexity.** O(n).

<!-- code: sum_mod_k -->

## The general form

*"Make the sum divisible": the remainder tells you how far to go.*

- 3512 Minimum Operations to Make Array Sum Divisible by K.
- 1590 Make Sum Divisible by P.

## Edge cases

- Already divisible (0).

## Related problems

- 1590.
