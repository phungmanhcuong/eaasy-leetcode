## The task

Return the XOR of the `n` numbers `start, start + 2, start + 4, …`.

## Background

**Just compute it.** With `n ≤ 1000`, a loop is enough.

**An O(1) formula exists** using the pattern of XOR from 0 to `x` (it repeats every 4 numbers: `x, 1, x + 1,
0`), after dividing out the common factor 2. It is a nice trick but not needed here.

## Approaches

### 1. XOR the n numbers start, start + 2, start + 4, …

**Complexity.** O(n).

<!-- code: xor_all -->

## The general form

*XOR of a sequence: loop, or use the period-4 pattern of 0 ^ 1 ^ … ^ x.*

- 1486 XOR Operation in an Array.
- 1310 XOR Queries of a Subarray.

## Edge cases

- `n = 1`.

## Related problems

- 1310.
