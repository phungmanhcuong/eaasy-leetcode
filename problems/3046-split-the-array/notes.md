## The task

Split the array (even length) into two halves of equal size, each with all-different numbers. Is it possible?

## Background

**Each value can go once into each half.** So it works exactly when no value appears more than twice. (Then the copies can always be
shared out evenly.)

## Approaches

### 1. Each half must have different numbers, so no value can appear more than twice

**Complexity.** O(n).

<!-- code: at_most_two -->

## The general form

*Split into k groups of distinct items: no value may appear more than k times.*

- 3046 Split the Array.
- 2610 Convert an Array Into a 2D Array With Conditions.

## Edge cases

- All values different.

## Related problems

- 2610.
