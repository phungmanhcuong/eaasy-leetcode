## The task

Count the numbers from 0 to `n` whose binary digits are all the same.

## Background

**Only two shapes.** All zeros means the number 0. All ones means `1, 3, 7, 15, …` (`2^m − 1`). Count those up to `n`.

## Approaches

### 1. Only 0 and the numbers 1, 3, 7, 15, ... (all bits 1) qualify; count those that are at most n

**Complexity.** O(log n).

<!-- code: all_ones_numbers -->

## The general form

*Counting numbers of a special shape: list the shapes directly.*

- 3827 Count Monobit Integers.
- 231 Power of Two.

## Edge cases

- `n = 0` (just 0).

## Related problems

- 231.
