## The task

Find the shortest number made only of the digit 1 that is divisible by `k`. Return its number of digits, or −1.

## Background

**Only the remainder matters.** Adding a 1 at the end turns remainder `r` into `(10r + 1) mod k`. There are only `k` remainders, so within `k` steps we
either reach 0 or repeat forever.

**Quick no.** A number of 1s ends in 1, so it is never even and never a multiple of 5.

## Approaches

### 1. Build 1, 11, 111, ... only as remainders mod k; if a remainder repeats before reaching 0, it never will (and multiples of 2 or 5 never work)

**Complexity.** O(k).

<!-- code: grow_remainder -->

## The general form

*Huge numbers built digit by digit: keep only the remainder.*

- 3790 Smallest All-Ones Multiple.
- 1015 Smallest Integer Divisible by K.

## Edge cases

- `k = 1` (the answer is 1).

## Related problems

- 1015.
