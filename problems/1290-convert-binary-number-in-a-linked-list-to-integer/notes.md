## The task

A linked list holds the bits of a binary number, most significant bit first. Return the number.

## Background

**Read the bits left to right, doubling as you go.** Adding a bit at the right end of a binary number
doubles the number and adds the bit:

```text
value = value · 2 + bit
```

This is the same rule as reading a decimal number digit by digit (`value · 10 + digit`). It works without
knowing the length of the list in advance.

**Related:** 1018 (prefixes divisible by 5: the same rule with a remainder), 1022 (root-to-leaf binary
numbers), 67 (add binary).

## Approaches

### 1. Walk the list; each node doubles the value so far and adds its bit

**Complexity.** O(n) time, O(1) space.

<!-- code: shift_and_add -->

## The general form

*Read a number one digit at a time: value = value · base + digit.*

- 1290 Convert Binary Number in a Linked List to Integer.
- 1018 Binary Prefix Divisible By 5.
- 1022 Sum of Root To Leaf Binary Numbers.

## Edge cases

- A single 0.
- Leading zeros.
- 30 bits (still fits in an int).

## Related problems

- 1018, 1022.
