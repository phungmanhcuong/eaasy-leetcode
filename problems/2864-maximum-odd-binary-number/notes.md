## The task

Rearrange the bits of `s` (which has at least one 1) into the largest **odd** binary number.

## Background

**Odd means the last bit is 1.** Save one 1 for the end. Put all other 1s at the front, where they are worth the most. The
0s go in between.

## Approaches

### 1. An odd binary number ends in 1; put one 1 at the end and all the other 1s at the front, with the 0s in between

**Complexity.** O(n).

<!-- code: ones_first -->

## The general form

*Largest number from given digits: big digits first, with the few fixed positions set aside.*

- 2864 Maximum Odd Binary Number.
- 179 Largest Number.

## Edge cases

- A single 1.

## Related problems

- 179.
