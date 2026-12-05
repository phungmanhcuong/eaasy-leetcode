## The task

A mechanic of rank `r` needs `r · n²` minutes to repair `n` cars. All mechanics work at the same time. Return the least time
to repair all the cars.

## Background

**Binary search the time `T`.** In `T` minutes, a mechanic of rank `r` can repair `n` cars as long as `r · n² ≤ T`, so
`⌊√(T / r)⌋` cars. If all mechanics together reach the number of cars, `T` is enough; more time is also enough.

## Approaches

### 1. Binary search the time T; a mechanic of rank r repairs n cars in r * n^2 minutes, so in T minutes floor(sqrt(T / r)) cars; T works if all mechanics together reach the number of cars

**Complexity.** O(m log(max rank · cars²)).

<!-- code: search_minutes -->

## The general form

See [problem 2187](../2187-minimum-time-to-complete-trips/README.md): binary search a time with a counting check.

- 2594 Minimum Time to Repair Cars.
- 2187 Minimum Time to Complete Trips.

## Edge cases

- One mechanic.

## Related problems

- 2187.
