## The task

In one step, letter `c` becomes the next `nums[c]` letters of the alphabet (wrapping around). Return the length after `t` steps (up to
10⁹), modulo 10⁹ + 7.

## Background

**Letter counts again,** as in [problem 3335](../3335-total-characters-in-string-after-transformations-i/README.md). But `t` is far too big
to step through one by one.

**A step is a matrix.** "How many of each letter one letter becomes" is a 26 × 26 table. Doing `t` steps means multiplying by this table `t`
times. Fast squaring (`M², M⁴, M⁸, …`) does that in about 30 multiplications.

## Approaches

### 1. One step turns each letter's count into counts of the next nums[c] letters: that is multiplying by a 26 x 26 matrix; raise the matrix to the power t with fast squaring and apply it to the starting counts

**Complexity.** O(26³ log t).

<!-- code: matrix_power -->

## The general form

*A fixed linear step repeated a huge number of times: matrix power by squaring.*

- 3337 Total Characters in String After Transformations II.
- 509 Fibonacci Number.

## Edge cases

- Huge `t`.

## Related problems

- 3335, 509.
