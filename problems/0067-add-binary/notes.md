## The task

Add two binary numbers given as strings of `0` and `1`, and return the sum as a binary string. The strings can
be thousands of digits long.

## Background

**The same loop in another base.** Problem 2 added decimal numbers column by column with `sum % 10` and
`sum / 10`. Replace 10 by 2 and the loop adds binary numbers; replace it by any base `b` and it adds in that
base. The three-way loop condition (`i`, `j`, `carry`) again covers different lengths and the final carry.

Strings are read from the **right** (lowest digit), and the result is built lowest digit first and reversed at
the end, because appending is cheap and prepending is not.

**How hardware adds.** In base 2 the column arithmetic is pure logic:

| a | b | sum without carry | carry |
|---|---|---|---|
| 0 | 0 | 0 | 0 |
| 0 | 1 | 1 | 0 |
| 1 | 0 | 1 | 0 |
| 1 | 1 | 0 | 1 |

The sum column is **XOR**, the carry column is **AND**. So for whole numbers, `x ^ y` adds all columns at once
without carries, and `(x & y) << 1` is every carry moved to where it belongs. Adding those two results is the
same problem again, with fewer carries; repeat until no carry is left. This is "addition without `+`" (371 Sum of
Two Integers).

## Approaches

### 1. Column by column from the right with a carry

**Complexity.** Time and space O(max(m, n)).

**Choose it when** asked this question. It works for any length and uses no big-number type.

<!-- code: carry_loop -->

### 2. Bitwise: XOR adds, AND finds the carries

Parse both strings into arbitrary-precision integers and iterate `x, y = x ^ y, (x & y) << 1`.

**Complexity.** Each round is O(length); the number of rounds is the longest carry chain, up to the length:
quadratic in the worst case. Parsing and printing are linear in base 2.

**Choose it when** the follow-up is "do it without addition", or to show how an adder circuit works. With
fixed-width integers the loop runs at most 32 or 64 times.

> [!NOTE]
> `Integer.parseInt(a, 2)` or `Long.parseLong` cannot be used: the inputs exceed 64 bits. `BigInteger` and
> Python's `int` are unbounded.

<!-- code: xor_and_shift -->

## The general form

See problem 2: *add two numbers given digit by digit, in any base and container.*

- 415 Add Strings (base 10), 67 (base 2), 1073 Adding Two Negabinary Numbers (base −2: the carry rule changes).
- 371 Sum of Two Integers: approach 2 on 32-bit integers.
- 43 Multiply Strings: the carry idea over a grid of products.

## Edge cases

- Different lengths.
- A carry that outlives both inputs (`1 + 1 = 10`, `1111 + 1111`).
- `0 + 0` (the result is "0", not an empty string).

## Related problems

- 2 Add Two Numbers, 415 Add Strings, 371 Sum of Two Integers, 66 Plus One.
