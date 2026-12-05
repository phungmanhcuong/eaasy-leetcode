## The task

Write each number as 16 digits (leading zeros added) and fill a 4 × 4 grid row by row. Walk from the top-left cell following the given 3 downs and 3
rights. The number is *good* if the 7 digits on the walk never go down. Count the good numbers from `l` to `r`.

## Background

**The path follows the digit order.** Moving right or down always goes to a later cell in row-by-row order. So the path digits are 7 fixed positions
of the 16-digit string, read from left to right.

**Digit DP.** Count good numbers from 0 to `x`, digit by digit. The state is the position, the last digit seen on the path, and whether the number so
far still equals `x`'s first digits. At a path position, a digit is allowed only if it is at least the last path digit. The answer is
`count(r) − count(l − 1)`.

## Approaches

### 1. A right/down path visits grid cells in increasing row-major order, so the 7 path digits are just 7 of the 16 digit positions, read left to right; count numbers up to x whose digits at those positions never go down, with a digit DP that remembers the last path digit

**Complexity.** O(16 · 10 · 10).

<!-- code: path_digit_dp -->

## The general form

*Count numbers in a range by a rule on some digit positions: digit DP up to `x`, then subtract.*

- 3906 Count Good Integers on a Grid Path.
- 2376 Count Special Integers.

## Edge cases

- Small numbers (mostly leading zeros, which are fine: 0 ≤ anything).

## Related problems

- 2376, 3869.
