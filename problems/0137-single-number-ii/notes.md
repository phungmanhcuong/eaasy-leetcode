## The task

In an array every value appears exactly **three** times, except one that appears once. Find it in linear time and
constant extra memory.

## Background

In problem 136 (pairs) XOR made equal values cancel, because XOR is **addition modulo 2 in every bit position**.
With triples the same idea needs **addition modulo 3 in every bit position**.

**Per-bit counting.** Fix a bit position and count how many numbers have a 1 there. Each tripled value
contributes 0 or 3 to that count; the single value contributes its own bit. So `count mod 3` is the single
value's bit at that position. Doing this for all 32 positions rebuilds the answer. This works for "every value
appears k times except one" with any k.

**Negative numbers.** The bits in question are the 32 bits of the two's-complement representation. In Java,
`(x >> bit) & 1` reads them and `res |= 1 << bit` rebuilds an `int` with the right sign. In Python, integers are
unbounded: `x >> bit & 1` still reads the two's-complement bits of a negative number correctly, but the rebuilt
value is non-negative, so bit 31 must be re-read as a sign bit at the end.

**The counter as two bit masks.** Counting modulo 3 needs two bits per position. Keep them in two integers:
`ones` (positions currently at count 1) and `twos` (positions at count 2); count 0 is "neither". Each incoming
number advances the positions where it has a 1 through the cycle `0 → 1 → 2 → 0`:

| state before (`twos`, `ones`) | incoming bit | state after |
|---|---|---|
| 0 0 | 1 | 0 1 |
| 0 1 | 1 | 1 0 |
| 1 0 | 1 | 0 0 |
| any | 0 | unchanged |

The two lines `ones = (ones ^ x) & ~twos; twos = (twos ^ x) & ~ones;` implement exactly this table for all 32
positions at once (the second line uses the *new* `ones`). At the end the positions at count 1 are the bits of
the answer: `ones`. This is a tiny digital circuit, a modulo-3 counter replicated per bit; deriving such formulas
from a truth table is the reliable method.

## Approaches

### 1. Count each bit position modulo 3

**Complexity.** 32 passes over the array: O(32·n) time, O(1) space.

**Choose it when** asked this question: easy to derive and to generalise to any repeat count.

<!-- code: count_bits_mod3 -->

### 2. Two bit masks as a per-bit counter modulo 3

**Complexity.** One pass, a handful of bit operations per element.

**Choose it when** the fastest version is wanted, and you can show the state table behind it.

<!-- code: ones_twos -->

### 3. Count with a hash map

**Complexity.** O(n) time and O(n) memory: it breaks the memory requirement and is the reference version.

<!-- code: hash_map -->

## The general form

See the table in [problem 136](../0136-single-number/README.md). The step from 136 to 137 is the step from "an
operation in which pairs cancel" to "a counter modulo k per bit"; 260 Single Number III (two singles among pairs)
goes a different way: split the numbers into two groups by a bit in which the two singles differ.

## Edge cases

- Negative values, including the single one.
- The single value 0 or −1 (no bits / all bits).
- The extreme 32-bit values.

## Related problems

- 136 Single Number, 260 Single Number III, 191 Number of 1 Bits, 201 Bitwise AND of Numbers Range.
