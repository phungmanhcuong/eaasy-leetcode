## The task

Write `n²` in base 16 and `n³` in base 36 (digits `0–9`, then `A–Z`), in capital letters, and join the two.

## Background

**Changing base.** Divide by the base again and again; the remainders are the digits from the lowest up.

## Approaches

### 1. Write n squared in base 16 and n cubed in base 36 (digits 0-9 then A-Z) and join the two strings

**Complexity.** O(log n).

<!-- code: two_bases -->

## The general form

*Base conversion: repeated division, remainders as digits.*

- 3602 Hexadecimal and Hexatrigesimal Conversion.
- 504 Base 7.

## Edge cases

- `n = 1`.

## Related problems

- 504.
