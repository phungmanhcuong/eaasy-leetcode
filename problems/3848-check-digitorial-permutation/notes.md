## The task

A number is *digitorial* if the sum of the factorials of its digits equals the number. Is some reordering of `n`'s digits (not starting with 0)
digitorial?

## Background

**The sum does not depend on the order.** Every reordering of `n` has the same digit-factorial sum `S`. So a reordering works exactly when that
reordering equals `S`, which means `S` uses the same digits as `n`. `S` is a normal number, so it never starts with 0.

## Approaches

### 1. The sum of digit factorials is the same for every reordering of n; so compute it once and check whether it uses exactly the same digits as n

**Complexity.** O(digits log digits).

<!-- code: compare_digit_multisets -->

## The general form

*"Does some reordering satisfy X?" when X's value is the same for all reorderings: compute it once and compare digit counts.*

- 3848 Check Digitorial Permutation.
- 869 Reordered Power of 2.

## Edge cases

- Zeros in `n` (0! = 1).

## Related problems

- 869.
