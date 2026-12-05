## The task

The *factor score* of an array is its gcd times its lcm. You may remove at most one number. Return the largest factor score.

## Background

**The array is small** (at most 100 numbers). Try removing nothing, and removing each number in turn.

## Approaches

### 1. The array is small: try removing nothing and removing each number in turn; compute gcd times lcm of what is left and keep the biggest

**Complexity.** O(n² log V).

<!-- code: remove_each -->

## The general form

*"Remove at most one": try each removal (or use prefix and suffix gcd/lcm for big inputs).*

- 3334 Find the Maximum Factor Score of Array.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- One number (removing it gives 0, keeping it gives x²).

## Related problems

- 1979.
