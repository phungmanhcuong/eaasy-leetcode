## The task

Delete the fewest numbers from `nums` so that its smallest remaining number divides every number in `numsDivide`. Return
the count, or −1.

## Background

**One gcd replaces many checks.** A number divides all of `numsDivide` exactly when it divides their greatest common
divisor.

**Delete from the bottom.** You can only change which number is smallest by deleting smaller ones. So sort `nums` and find
the first number that divides the gcd; everything before it must go (copies of a bad number go too).

## Approaches

### 1. A number divides every value of numsDivide exactly when it divides their gcd; sort nums and delete everything before the first number that divides the gcd

**Complexity.** O(n log n + m log max).

<!-- code: gcd_then_scan -->

## The general form

*"Divides all of them": compute the gcd once.*

- 2344 Minimum Deletions to Make Array Divisible.
- 1979 Find Greatest Common Divisor of Array.

## Edge cases

- No number works (−1).

## Related problems

- 1979.
