## The task

One operation halves any number (fractions allowed). Return the fewest operations to bring the array's sum down by at
least half.

## Background

**Always halve the largest number.** Halving `x` removes `x / 2` from the sum, so the largest number removes the most.
A max-heap gives the current largest in O(log n).

## Approaches

### 1. Always halve the largest number (a max-heap), since that cuts the sum the most; stop once the sum is down by half

**Complexity.** O(n log n): each number is halved only a few dozen times at most.

<!-- code: halve_largest -->

## The general form

*"Repeatedly shrink the biggest": a max-heap.*

- 2208 Minimum Operations to Halve Array Sum.
- 1962 Remove Stones to Minimize the Total.

## Edge cases

- One number (one operation).

## Related problems

- 1962.
