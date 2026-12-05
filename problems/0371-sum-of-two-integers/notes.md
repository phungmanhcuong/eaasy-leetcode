## The task

Return the sum of two integers without using the operators `+` and `-`.

## Background

**How a machine adds.** Adding one column of two binary digits gives a sum digit and a carry (a *half adder*):

```text
0 + 0 = 0, carry 0        0 + 1 = 1, carry 0        1 + 1 = 0, carry 1
sum digit = a XOR b                  carry = a AND b   (into the next position: shift left by one)
```

Applied to whole words at once:

```text
a ^ b            the sum of every column, ignoring carries
(a & b) << 1     all the carries, moved to the columns that must receive them
```

The true sum is "sum without carries" **plus** "carries": the same problem again with two new numbers. Repeat
until there is no carry. Each round pushes the lowest carry at least one position to the left, so at most 32
rounds are needed for 32-bit numbers.

```text
 5 = 0101,  3 = 0011
 round 1:  xor = 0110, carry = 0010      round 2:  xor = 0100, carry = 0100
 round 3:  xor = 0000, carry = 1000      round 4:  xor = 1000, carry = 0000     →  8
```

**Negative numbers need no special case** in a fixed-width **two's complement** representation: the same
circuit adds signed numbers, with the carry out of the top bit discarded. Java's `int` behaves this way, so the
loop is complete as written.

**Python is the hard case.** Its integers have unlimited width, and a negative number behaves like an infinite
string of leading 1 bits: the carry would move left forever. The fix is to **simulate 32 bits**: mask both
values and every intermediate result with `0xFFFFFFFF`, and at the end reinterpret a value with bit 31 set as
negative (`~(a ^ mask)` flips the low 32 bits and then all bits, which extends the sign).

Subtraction follows from addition: `a − b = a + (~b + 1)`.

## Approaches

### 1. XOR adds without carrying; AND shifted left is the carry; repeat until no carry

**Complexity.** At most 32 rounds: O(1).

<!-- code: xor_and_carry -->

## The general form

*Arithmetic rebuilt from bit operations:*

- 371 Sum of Two Integers (ripple of carries).
- 67 Add Binary, 2 Add Two Numbers, 415 Add Strings (the same sum digit + carry, one position at a time).
- 29 Divide Two Integers (division from shifts and subtraction).
- 50 Pow(x, n), 372 Super Pow (exponentiation from squaring).
- 136 Single Number (XOR as addition without carry in every column).

## Edge cases

- A negative and a positive number that cancel (the carry runs through all 32 bits).
- Two negative numbers.
- Zero as one operand (no round is executed).

## Related problems

- 67 Add Binary, 29 Divide Two Integers, 136 Single Number, 191 Number of 1 Bits.
