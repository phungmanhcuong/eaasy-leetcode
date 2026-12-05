## The task

Divide two 32-bit integers **without** `*`, `/` or `%`. The quotient is truncated towards zero and clamped to the
32-bit range. The statement adds: assume the machine has only 32-bit integers.

## Background

**Division is repeated subtraction, made fast by doubling.** Subtracting the divisor one at a time takes up to
2³¹ steps. Long division, as taught in school, subtracts the divisor *times a power of the base* instead. In base
2 the multiples are `b·2ᵏ`, obtained by shifting or by adding a number to itself, and each quotient digit is 0 or
1: *does `b·2ᵏ` fit into what is left?* This is exactly how hardware dividers work, and it is the same idea as
binary exponentiation (50) and "Russian peasant" multiplication: express the unknown in binary and build it from
doubled pieces.

**The asymmetric range again.** A 32-bit `int` covers −2³¹ … 2³¹ − 1.

- One division overflows: `−2³¹ / −1 = 2³¹`. It is handled first.
- `abs(−2³¹)` does not exist. Converting both operands to **negative** numbers is always possible, so the Java
  versions compute with negatives throughout (comparisons flip: "fits" becomes `>=`).
- Doubling can overflow too, so each doubling is guarded by a test made *before* it.

Python integers are unbounded, so the Python versions use absolute values and only clamp the one special case.

## Approaches

### 1. Long division in base 2, highest bit first

For `shift` from 31 down to 0: if `b·2^shift` fits into the remainder, subtract it and set that bit of the
quotient.

**Complexity.** Exactly 32 steps: O(1) for fixed-width integers (O(log n) in general). Space O(1).

**Choose it when** asked this question: constant number of steps and no nested loop.

> [!NOTE]
> Java, negative arithmetic: `b << shift` stays in range exactly when `b >= Integer.MIN_VALUE >> shift` (an
> arithmetic shift of the lower limit). The test runs before the shift is used.

<!-- code: bit_shift -->

### 2. Subtract doubled divisors

Double the divisor while it still fits, subtract the largest such chunk, add its multiplier to the quotient, and
start again with what is left.

**Complexity.** The outer loop runs once per 1-bit of the quotient, the inner one up to 31 times:
O(log² n). Space O(1).

**Choose it when** you want the version that uses only addition and comparison (no shifts), or as the easier one
to derive from "repeated subtraction".

<!-- code: doubling -->

## The general form

*Build an answer bit by bit from doubled pieces:*

- **Division (29):** largest multiple that fits.
- **Power (50 Pow(x, n)), modular power (372):** square the base, multiply when the bit is set.
- **Multiplication without `*`**, Fibonacci by matrix powers (509, 70): the same doubling.
- **Binary lifting on trees (1483 Kth Ancestor):** jump 2ᵏ steps at a time.
- **Square root (69):** decide the bits of the root from high to low, or binary search.

## Edge cases

- `−2³¹ / −1` (clamped) and every other pairing of the extreme values with ±1 and with each other.
- Truncation towards zero for mixed signs (`7 / −3 = −2`, not −3).
- A divisor larger than the dividend; a dividend of 0.

## Related problems

- 50 Pow(x, n), 69 Sqrt(x), 7 Reverse Integer, 8 String to Integer (atoi), 371 Sum of Two Integers.
