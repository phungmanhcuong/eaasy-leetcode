## The task

A number is given in binary as a string (up to 500 bits). Each step: if it is even, halve it; if it is odd,
add 1. Count the steps to reach 1.

## Background

**The number is too big for normal integers, so read the bits from the right.**

- Halving removes the last bit.
- If the last bit (after any carry) is 1, the number is odd: adding 1 turns that bit into 0 and carries 1 to
  the left; then halving removes it. That is 2 steps.
- If it is 0, halving alone removes it: 1 step.

Keep a carry while moving left. When you reach the leading 1: if a carry is still there, the number has
become `10…`, which needs one more halving.

**Related:** 1342 (the same rule on a normal integer, without the +1), 991, 397.

## Approaches

### 1. Walk from the last bit to the second: an even number needs 1 step (halve), an odd number needs 2 (add 1, halve) and leaves a carry

**Complexity.** O(n) time, O(1) space.

<!-- code: carry_from_right -->

## The general form

*Arithmetic on huge binary strings: work bit by bit with a carry.*

- 1404 Number of Steps to Reduce a Number in Binary Representation to One.
- 1342 Number of Steps to Reduce a Number to Zero.
- 67 Add Binary.

## Edge cases

- `"1"` (0 steps).
- A power of two (only halvings).
- All ones (a long carry).

## Related problems

- 1342, 67.
