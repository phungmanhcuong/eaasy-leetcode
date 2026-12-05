## The task

Decide whether an integer `n` is a power of three (`n = 3ˣ` for some integer `x ≥ 0`). The follow-up asks for a
solution without loops or recursion.

## Background

**The definition as a loop.** A power of three is what remains 1 after dividing out every factor 3. Divide while
the remainder is zero; the number was a power of three exactly when 1 is left. At most 19 divisions for a
32-bit input. Zero and negative numbers are excluded first (and for 0 the loop would never end).

**No bit trick.** For powers of two there is `n & (n − 1) == 0` (problem 231), because binary is base 2. Three
has no such shortcut in binary. Two loop-free alternatives exist:

**1. Divisibility by the largest power.** 3 is **prime**, so the only divisors of `3¹⁹` are `3⁰, 3¹, …, 3¹⁹`.
And `3¹⁹ = 1162261467` is the largest power of three that fits in a signed 32-bit integer. Therefore, for
`n > 0` in that range:

```text
n is a power of 3   ⟺   1162261467 mod n == 0
```

The trick needs the base to be prime: for base 4 it fails (2 divides every power of 4 without being one), and
for base 6 likewise.

**2. Logarithms** (`log₃ n` is an integer) work in principle and are a trap in practice: floating-point
rounding makes `log(243) / log(3)` come out as 4.999…; any such solution needs an explicit tolerance or a
verification by integer arithmetic. Prefer the integer methods.

## Approaches

### 1. Divide by 3 while the remainder is zero

**Complexity.** O(log₃ n) time, O(1) space.

**Choose it when** asked this question; it works for any base.

<!-- code: divide_loop -->

### 2. n divides the largest power of 3 that fits in 32 bits

**Complexity.** O(1).

**Choose it when** the follow-up is asked; say why the base must be prime.

<!-- code: largest_power_divisor -->

## The general form

| Problem | Method |
|---|---|
| 231 Power of Two | one set bit: `n > 0 and n & (n − 1) == 0` |
| 326 Power of Three | repeated division, or divisor of the largest power (prime base) |
| 342 Power of Four | power of two whose set bit is at an even position (`n & 0x55555555`), or `n mod 3 == 1` |
| 263 Ugly Number | strip a fixed set of prime factors, compare with 1 |
| 1780 Check if Number is a Sum of Powers of Three | base-3 digits are all 0 or 1 |

## Edge cases

- 1 is a power of three (`3⁰`).
- 0 and negative numbers are not.
- Multiples of 3 that contain another factor (45, 54).

## Related problems

- 231 Power of Two, 342 Power of Four, 263 Ugly Number, 1780.
