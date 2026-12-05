## The task

Pick numbers that can be arranged as `x, x², x⁴, …, top, …, x⁴, x², x` (each step is the square of the one before, then back down).
Return the most numbers you can pick.

## Background

**Follow the chain of squares.** For a start value `x`:

- every level below the top appears twice (once on each side), so it needs 2 copies;
- the top needs 1 copy.

Walk `x, x², x⁴, …` while there are 2 copies, adding 2 each time. Then the top adds 1 if it exists. If it does not, use one copy of the
last pair as the top instead (subtract 1).

**1 is special:** `1² = 1`, so any odd number of 1s works.

The chain grows very fast (squares of squares), so it is short.

## Approaches

### 1. The pattern is x, x^2, x^4, ..., top, ..., x^4, x^2, x: every level below the top needs two copies; for each x follow the chain of squares while two copies exist; 1s are special (1^2 = 1), so use an odd number of them

**Complexity.** O(n log log V).

<!-- code: square_chains -->

## The general form

*Symmetric chains: pairs on every level below the top, one item at the top.*

- 3020 Find the Maximum Number of Elements in Subset.
- 2501 Longest Square Streak in an Array.

## Edge cases

- Only 1s (an odd count).
- A value with just one copy (length 1).

## Related problems

- 2501.
