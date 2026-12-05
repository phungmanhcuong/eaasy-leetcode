## The task

Write `k` as a sum of Fibonacci numbers (1, 1, 2, 3, 5, 8, …), repeats allowed. Return the fewest numbers
needed.

## Background

**Take the largest Fibonacci number that fits, again and again.** This greedy choice is always optimal.

**Why.** An optimal sum never needs two neighbouring Fibonacci numbers (`F(i) + F(i+1)` can be replaced by
the single `F(i+2)`), nor two copies of the same one (`2 · F(i) = F(i+1) + F(i−2)`, which does not increase
the count and removes the repeat). A sum of non-neighbouring Fibonacci numbers is unique (Zeckendorf's
theorem), and greedy builds exactly that one.

**Size.** Fibonacci numbers grow fast: about 44 of them below 10⁹, so this takes O(log k).

## Approaches

### 1. Repeatedly subtract the largest Fibonacci number not above k

**Complexity.** O(log k).

<!-- code: largest_first -->

## The general form

*Greedy with a "number system" whose parts grow fast enough.*

- 1414 Find the Minimum Number of Fibonacci Numbers Whose Sum Is K.
- 322 Coin Change (where greedy can fail for arbitrary coins).

## Edge cases

- `k` is itself a Fibonacci number (1).
- `k = 1`.

## Related problems

- 322.
