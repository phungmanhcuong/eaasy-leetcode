## The task

Count the steps to reach 0 if you halve an even number and subtract 1 from an odd number.

## Background

**Just follow the rule.** The number at least halves every two steps, so there are at most about 2 · log₂ n
steps.

**A bit view.** In binary, halving drops the last bit, and subtracting 1 from an odd number turns its last
bit from 1 to 0. So the step count is (number of bits) + (number of 1-bits) − 1 for `num > 0`.

**Related:** 991 (broken calculator), 397 (integer replacement), 1404.

## Approaches

### 1. Halve when even, subtract one when odd, and count the steps

**Complexity.** O(log n).

<!-- code: simulate -->

## The general form

*Halve / subtract processes: think in binary.*

- 1342 Number of Steps to Reduce a Number to Zero.
- 397 Integer Replacement.
- 991 Broken Calculator.

## Edge cases

- 0 (no steps).
- Powers of two.

## Related problems

- 397, 991.
