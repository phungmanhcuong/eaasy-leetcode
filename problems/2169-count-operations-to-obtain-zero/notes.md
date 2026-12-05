## The task

While both numbers are positive, subtract the smaller from the larger (if equal, either one). Count the operations.

## Background

**Many subtractions at once.** Subtracting `b` from `a` again and again until `a < b` happens `a / b` times and leaves
`a % b`. This is Euclid's algorithm for the greatest common divisor, so it takes only O(log) rounds.

## Approaches

### 1. Subtracting the smaller from the larger again and again is Euclid's algorithm; do many subtractions at once with division and count them

**Complexity.** O(log max).

<!-- code: subtract_in_bulk -->

## The general form

*Repeated subtraction: replace it with division and remainder.*

- 2169 Count Operations to Obtain Zero.
- 1071 Greatest Common Divisor of Strings.

## Edge cases

- One number is already 0.

## Related problems

- 1071.
