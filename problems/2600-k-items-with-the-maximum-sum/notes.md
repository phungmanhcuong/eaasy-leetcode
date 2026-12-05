## The task

A bag has `numOnes` items marked 1, `numZeros` marked 0 and `numNegOnes` marked −1. Pick exactly `k` items. Return the
largest possible sum.

## Background

**Best items first:** all the 1s, then 0s, and −1s only if `k` is still not reached.

## Approaches

### 1. Take the 1s first, then the 0s, and only then the -1s

**Complexity.** O(1).

<!-- code: ones_then_zeros -->

## The general form

*Pick k items for the best sum: take the best ones first.*

- 2600 K Items With the Maximum Sum.
- 1005 Maximize Sum Of Array After K Negations.

## Edge cases

- `k` larger than the 1s and 0s together.

## Related problems

- 1005.
