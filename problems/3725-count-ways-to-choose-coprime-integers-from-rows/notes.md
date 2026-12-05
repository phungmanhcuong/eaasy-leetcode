## The task

Pick one number from each row of a matrix so that the gcd of all picked numbers is 1. Count the ways, modulo 10⁹ + 7.

## Background

**Only the gcd so far matters.** Numbers are at most 150, so there are few possible gcds. Go row by row: for each gcd `d` reached so far and each
number `x` in the next row, the new gcd is `gcd(d, x)`. The answer is the count for gcd 1.

## Approaches

### 1. Go row by row keeping, for each possible gcd so far, how many ways reach it; picking a number from the next row moves that count to gcd(old, number); the answer is the count for gcd 1

**Complexity.** O(m · n · V) for values up to `V`.

<!-- code: gcd_counts -->

## The general form

*Count choices by a running gcd: DP over the gcd value.*

- 3725 Count Ways to Choose Coprime Integers from Rows.
- 1819 Number of Different Subsequences GCDs.

## Edge cases

- Every number shares a factor (0).

## Related problems

- 3671.
