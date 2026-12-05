## The task

Find `x` such that `1 + 2 + … + x` equals `x + (x + 1) + … + n`, or return −1.

## Background

**Write both sums out.** The left is `x(x + 1)/2`. The right is the total `n(n + 1)/2` minus `(x − 1)x/2`. Setting them
equal and simplifying gives `x² = n(n + 1)/2`. So `x` exists exactly when that total is a perfect square.

## Approaches

### 1. 1 + ... + x = x + ... + n means x^2 = n(n + 1) / 2; check whether that number is a perfect square

**Complexity.** O(1).

<!-- code: square_root -->

## The general form

*Equal sums on both sides: write them with formulas and solve.*

- 2485 Find the Pivot Integer.
- 724 Find Pivot Index.

## Edge cases

- `n = 1` (1).
- No pivot (−1).

## Related problems

- 724.
