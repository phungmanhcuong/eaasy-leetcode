## The task

Add two non-negative integers given as decimal strings and return the sum as a string, without converting the
whole strings to integers and without a big-integer library.

## Background

**School addition.** Add column by column from the right, carrying into the next column:

```text
column sum = digit₁ + digit₂ + carry        digit written = sum mod 10        new carry = sum div 10
```

This is the loop of problem 2 (digits in a linked list) and problem 67 (binary strings); only the container and
the base change.

**One loop for all cases.** The condition

```text
while i >= 0 or j >= 0 or carry > 0
```

treats a finished number as contributing 0 and keeps going for a final carry. It replaces three separate loops
(both numbers, the rest of the longer one, the last carry) and handles unequal lengths and `999 + 1` without
special code.

**Building the result.** Digits are produced lowest first: append them and reverse once at the end. Inserting at
the front of a string each time would cost O(n²).

**Why not convert?** The inputs can have 10⁴ digits: far beyond any fixed-width integer type. A character's
numeric value is `c − '0'`; nothing larger than 19 is ever computed.

This routine is a building block: multiplication of strings (43) adds shifted partial products, problem 306
adds terms of an additive sequence, and base conversion or factorial computations on huge numbers use the same
digit array arithmetic.

## Approaches

### 1. Add from the last digits with a carry

**Complexity.** O(max(m, n)) time and space.

<!-- code: digit_by_digit -->

## The general form

*Positional arithmetic on digit sequences:*

| Problem | Container | Base |
|---|---|---|
| 415 Add Strings | strings | 10 |
| 67 Add Binary | strings | 2 |
| 2 Add Two Numbers | linked lists, lowest digit first | 10 |
| 445 Add Two Numbers II | linked lists, highest digit first (use stacks or reverse) | 10 |
| 66 Plus One, 989 Add to Array-Form of Integer | arrays | 10 |
| 43 Multiply Strings | strings | 10, with a result array of m + n cells |

## Edge cases

- Different lengths.
- A carry out of the highest digit.
- Zero as one or both operands.

## Related problems

- 2 Add Two Numbers, 67 Add Binary, 43 Multiply Strings, 989 Add to Array-Form of Integer.
