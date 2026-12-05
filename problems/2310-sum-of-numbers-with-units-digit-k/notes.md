## The task

Return the fewest positive integers whose last digit is `k` that add up to `num` (repeats allowed), or −1. The empty set
adds up to 0.

## Background

**Only the last digit is fixed.** Each number is `k` plus some multiple of 10. With `c` numbers, the sum is `c · k` plus a
multiple of 10. So `c` works when `c · k ≤ num` and `num − c · k` is divisible by 10 (the extra tens can go on any number).

**Small counts are enough.** `c · k` mod 10 repeats every 10 steps, so if no `c` from 1 to 10 works, none does.

## Approaches

### 1. Only the last digits matter: with c numbers, their sum ends in the last digit of c * k, and the rest can be made up with tens; try c = 1..10 (the last digits repeat after 10) and check c * k <= num

**Complexity.** O(1).

<!-- code: count_by_last_digit -->

## The general form

*Sums with a fixed last digit: reason modulo 10, try a few counts.*

- 2310 Sum of Numbers With Units Digit K.
- 1015 Smallest Integer Divisible by K.

## Edge cases

- `num = 0` (0 numbers).
- `k = 0` (multiples of 10).

## Related problems

- 1015.
