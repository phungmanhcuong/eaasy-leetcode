## The task

A set starts with all positive integers. `popSmallest()` removes and returns the smallest; `addBack(num)` puts a number
back if it is missing.

## Background

**Two parts.** Everything from some number `next` upwards is still in the set; track only `next`. Numbers below `next`
that were added back go into a min-heap, with a set so the same number is not stored twice.

- `popSmallest`: a returned number (if any) is smaller than `next`, so take the heap's smallest; otherwise take `next`.
- `addBack`: only numbers below `next` can be missing.

## Approaches

### 1. Numbers from `next` upwards are all still in the set; numbers below it that were added back sit in a min-heap (with a set to avoid duplicates); pop takes the heap's smallest if any, else `next`

**Complexity.** O(log n) per call.

<!-- code: next_plus_returned -->

## The general form

*An infinite range with a few holes: a pointer for the untouched part plus a heap for the exceptions.*

- 2336 Smallest Number in Infinite Set.
- 1845 Seat Reservation Manager.

## Edge cases

- Adding back a number that is still in the set.
- Adding the same number back twice.

## Related problems

- 1845.
