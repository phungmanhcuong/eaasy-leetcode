## The task

One operation multiplies two neighbouring cells by −1. Return the largest possible sum of the matrix.

## Background

**Minus signs can travel.** Flipping a pair moves a minus sign from one cell to its neighbour (or cancels two minus
signs that meet). Since the grid is connected, any minus sign can be moved anywhere, and two minus signs can always
be cancelled. The number of minus signs only changes by 0 or 2, so its **parity** never changes.

- An even number of negatives: all of them disappear; the answer is the sum of absolute values.
- An odd number: one minus sign must stay; put it on the smallest absolute value.

(A zero in the grid makes the leftover sign harmless, which this rule also covers: the smallest absolute value
is 0.)

## Approaches

### 1. Flipping neighbouring pairs can move a minus sign anywhere and cancel minus signs in pairs; so with an even count of negatives every value counts positively, otherwise the smallest absolute value stays negative

**Complexity.** O(n²).

<!-- code: abs_sum_parity -->

## The general form

*Sign-flip operations: find what they cannot change (here the parity of minus signs).*

- 1975 Maximum Matrix Sum.
- 1005 Maximize Sum Of Array After K Negations.

## Edge cases

- A zero in the matrix.
- One negative.

## Related problems

- 1005.
