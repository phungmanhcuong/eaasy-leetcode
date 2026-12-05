## The task

You may add or subtract `value` from any number, any number of times. Return the largest possible MEX (the smallest
non-negative integer missing from the array).

## Background

**Only the remainder mod `value` matters.** A number can become any other number with the same remainder. So count how many
numbers have each remainder.

**Build 0, 1, 2, … in order.** To make `m`, use one unused number with remainder `m mod value`. The first `m` you cannot make
is the answer. Negative numbers need a non-negative remainder.

## Approaches

### 1. Adding or subtracting value keeps a number's remainder mod value, and that is all that matters; count the remainders, then build 0, 1, 2, ... while a number with the needed remainder is still free

**Complexity.** O(n + answer), which is O(n).

<!-- code: remainder_counts -->

## The general form

*"Shift by k as often as you like": numbers are only their remainder mod k.*

- 2598 Smallest Missing Non-negative Integer After Operations.
- 2453 Destroy Sequential Targets.

## Edge cases

- Negative numbers.
- `value = 1` (every number can become anything).

## Related problems

- 2453.
