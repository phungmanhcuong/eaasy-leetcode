## The task

Can `n` be written as the sum of three Fibonacci numbers in a row?

## Background

**The sum is twice a Fibonacci number.** `F(i) + F(i + 1) = F(i + 2)`, so `F(i) + F(i + 1) + F(i + 2) = 2 · F(i + 2)`. With `i ≥ 0`, `F(i + 2)` runs
through 1, 2, 3, 5, 8, … So `n` works exactly when it is even and `n / 2` is in that list.

## Approaches

### 1. F(i) + F(i + 1) + F(i + 2) = 2 * F(i + 2), so n works exactly when n is even and n / 2 is a Fibonacci number (1, 2, 3, 5, ...)

**Complexity.** O(log n): Fibonacci numbers grow fast.

<!-- code: twice_a_fibonacci -->

## The general form

*Sums of consecutive terms of a recurrence: simplify with the recurrence first.*

- 4078 Three Fibonacci Sum.
- 509 Fibonacci Number.

## Edge cases

- `n = 2` (`0 + 1 + 1`).

## Related problems

- 509.
