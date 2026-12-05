## The task

Return the representation of a non-negative integer `n` in **base −2** (digits 0 and 1, no leading zeros
except for 0 itself).

## Background

**Base −2.** Position `i` has weight `(−2)^i`: `1, −2, 4, −8, 16, …`. Every integer, positive or negative,
has a unique representation with digits 0 and 1 and no sign.

```text
6 = 16 − 8 − 2 = 1·16 + 1·(−8) + 0·4 + 1·(−2) + 0·1 = "11010"
```

**Conversion = repeated division, as for any base.** `n = q · b + r` with a digit `r`; emit `r`, continue
with `q`. The only twist for a negative base: the remainder must be **0 or 1**, while the language's
division may return a negative remainder. Repair it:

```text
r = n % −2;  q = n / −2
if r < 0:  r += 2;  q += 1               because  q·(−2) + r = (q + 1)·(−2) + (r + 2)
```

This works whichever rounding the language uses (Java truncates toward zero; Python floors, giving
remainders 0 or −1 for a negative divisor).

**Bit form.** The last digit is the parity of `n` (`−2` is even): `d = n & 1`. Then
`(n − d) / (−2) = −(n >> 1)` with an arithmetic shift (which floors). Two operations per digit.

**Zero** needs a special case (the loop emits nothing).

**Related base problems.** 504 (base 7), 405 (hexadecimal with two's complement), 168 / 171 (Excel columns:
bijective base 26, another "digit range does not start at 0" twist), 1073 (adding two negabinary numbers:
carries can be −1).

## Approaches

### 1. Repeated division by -2, correcting a negative remainder (add 2, carry 1)

**Complexity.** O(log n) time.

**Choose it when** asked this question: it generalises to any negative base.

<!-- code: divide_with_fixed_remainder -->

### 2. Take the lowest bit, then replace n by -(n >> 1)

**Complexity.** O(log n) time.

<!-- code: bit_and_negated_shift -->

## The general form

*Radix conversion by repeated division, with the digit range enforced:*

- 1017 Convert to Base -2 (digits 0..1 with a negative base).
- 504 Base 7, 405 Convert a Number to Hexadecimal.
- 168 Excel Sheet Column Title (digits 1..26).
- 1073 Adding Two Negabinary Numbers.
- 67 Add Binary.

## Edge cases

- `n = 0` (`"0"`).
- Odd and even `n` (the remainder correction).
- Large `n` (about 31 digits).

## Related problems

- 1073 Adding Two Negabinary Numbers, 504 Base 7, 168.
