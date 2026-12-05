## The task

Same as [problem 3314](../3314-construct-the-minimum-bitwise-array-i/README.md), with primes up to 10⁹.

## Background

**The same bit trick** works for any size: clear the top bit of the block of trailing 1s.

## Approaches

### 1. Same as 3314 for bigger numbers: clear the highest bit of the block of trailing 1s of x; x = 2 has no answer

**Complexity.** O(n log x).

<!-- code: trailing_ones -->

## The general form

See [problem 3314](../3314-construct-the-minimum-bitwise-array-i/README.md).

- 3315 Construct the Minimum Bitwise Array II.
- 3314 Construct the Minimum Bitwise Array I.

## Edge cases

- `x = 2` (−1).

## Related problems

- 3314.
