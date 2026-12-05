## The task

Rearrange the numbers to make `a0² − a1² + a2² − a3² + …` as large as possible.

## Background

**Only the signs matter.** About half the spots are added (`⌈n/2⌉` of them) and the rest are subtracted. Put the largest squares on the added spots.

## Approaches

### 1. Order does not matter except which squares get a plus sign; ceil(n / 2) spots are added, so give them the largest squares and subtract the rest

**Complexity.** O(n log n).

<!-- code: big_squares_on_plus -->

## The general form

*Free rearrangement with fixed signs: biggest values on the plus spots.*

- 3727 Maximum Alternating Sum of Squares.
- 1913 Maximum Product Difference Between Two Pairs.

## Edge cases

- Negative numbers (their squares are positive).

## Related problems

- 1913.
