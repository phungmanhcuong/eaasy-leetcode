## The task

Write the fraction `numerator / denominator` as a decimal string. If the fractional part repeats, put the
repeating part in parentheses: `1/3 → "0.(3)"`, `1/6 → "0.1(6)"`.

## Background

**Long division is a state machine whose state is the remainder.** After the integer part, each step of school
division is:

```text
remainder × 10  →  next digit = (remainder × 10) / denominator,  new remainder = (remainder × 10) mod denominator
```

The next digit and everything after it depend **only on the current remainder**. A remainder is one of
`0, 1, …, denominator − 1`:

- if it becomes 0, the decimal ends;
- otherwise, after at most `denominator` steps some remainder must appear a **second time** (pigeonhole), and
  from that point the digits repeat exactly as they did after its first appearance.

So every fraction has a terminating or eventually periodic decimal expansion, and the period starts at the digit
produced by the **first** occurrence of the repeated remainder. Record, for each remainder, the position of the
digit it produced; when a remainder returns, insert `(` at that position and append `)`.

This is cycle detection in a sequence defined by `xₙ₊₁ = f(xₙ)` using a "first seen" map, the same shape as 202
Happy Number and 141 Linked List Cycle (which use a set or two pointers).

**The details that fail submissions.**

- **Sign.** The result is negative when exactly one operand is negative, *and the numerator is not 0*
  (`0 / −5` is `"0"`, not `"-0"`). Decide the sign once, then work with absolute values.
- **Overflow.** `abs(−2³¹)` does not exist in 32 bits, and `−2³¹ / −1 = 2³¹` does not fit either; `remainder × 10`
  can also pass 2³¹. Convert to 64-bit **before** taking absolute values.
- **Where the period starts.** In `1/6 = 0.1(6)` the digit 1 is not part of the period: the map must store
  positions, a mere set of seen remainders is not enough.

## Approaches

### 1. Long division, remembering where each remainder first appeared

**Complexity.** At most `denominator` distinct remainders, so at most that many digits: O(denominator) time and
memory in the worst case (the period of `1/p` can be as long as `p − 1`).

<!-- code: long_division -->

## The general form

*A process whose next step depends only on a bounded state must end or cycle; record states to find the cycle.*

- 166 Fraction to Recurring Decimal: state = remainder; the map gives the start of the period.
- 202 Happy Number: state = the number; a set, or slow/fast pointers.
- 141 / 142 Linked List Cycle, 287 Find the Duplicate Number: Floyd's two pointers, O(1) memory.
- 957 Prison Cells After N Days, 1015 Smallest Integer Divisible by K: skip ahead using the cycle length.
- 592 Fraction Addition and Subtraction, 972 Equal Rational Numbers: the reverse direction and comparisons.

## Edge cases

- Numerator 0 (no sign, no fraction).
- Negative operands, one or both.
- The extreme 32-bit values.
- A period that does not start right after the decimal point.
- No fractional part at all.

## Related problems

- 202 Happy Number, 29 Divide Two Integers, 142 Linked List Cycle II, 972 Equal Rational Numbers.
