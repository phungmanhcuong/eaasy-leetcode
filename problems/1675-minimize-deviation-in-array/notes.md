## The task

You may double any odd number and halve any even number, as often as you like. The *deviation* is the largest
number minus the smallest. Return the smallest possible deviation.

## Background

**Each number has a fixed range of values.** An odd number `x` can be `x` or `2x` (doubling makes it even,
and halving brings it back). An even number can be halved until it is odd. So each number can only go **down**
from its largest possible value.

**Start everyone at their largest value.** Double every odd number. Now numbers can only be halved.

**Only shrinking the maximum can help.** Halving any other number cannot lower the maximum and might lower the
minimum, making things worse. So repeatedly halve the current maximum (keeping all numbers in a max-heap),
and track the best `max − min`. Stop when the maximum is odd: it cannot shrink any more.

**Size.** Each number is halved at most about 30 times: O(n log n log max).

## Approaches

### 1. Double every odd number (it can never get bigger than that); then repeatedly halve the current maximum while it is even, tracking the smallest max - min seen

**Complexity.** O(n · log n · log max) time, O(n) space.

<!-- code: heap_halve_max -->

## The general form

*Minimise max − min when each item can only move one way: start every item at one extreme, then keep moving
the item at the other extreme.*

- 1675 Minimize Deviation in Array.
- 632 Smallest Range Covering Elements from K Lists.

## Edge cases

- All numbers equal (0).
- Only odd numbers.

## Related problems

- 632.
