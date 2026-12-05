## The task

In an array every value appears exactly twice, except one that appears once. Find it in linear time and constant
extra memory.

## Background

**XOR (exclusive or)** compares two numbers bit by bit: the result bit is 1 when the bits differ. Three
properties do all the work:

| Property | Meaning |
|---|---|
| `x ^ x = 0` | a value cancels itself |
| `x ^ 0 = x` | zero is neutral |
| commutative and associative | the order of the operands does not matter |

XOR all the numbers together. Because order does not matter, the pairs can be imagined next to each other; each
pair cancels to 0, and what is left is the single value.

**Another way to see it: parity per bit.** XOR is addition modulo 2 in every bit position, with no carries. In
each position, the paired values contribute an even number of 1s, which is 0 modulo 2. So each bit of the result
is the corresponding bit of the single value. This view generalises: for "every value appears three times except
one" (137), count each bit position modulo 3.

**Why not arithmetic?** `2 · (sum of distinct values) − (sum of all values)` also gives the answer, but needs a
set (O(n) memory) and can overflow. XOR needs one variable and cannot overflow.

## Approaches

### 1. XOR of everything

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: xor -->

### 2. Hash set: add on first sight, remove on second

Keep the set of values seen an odd number of times. At the end it contains exactly the single value. This is the
XOR idea carried out on a set instead of on bits (it computes the "symmetric difference").

**Complexity.** Time O(n), space O(n). It breaks the memory requirement; it is the reference version, and the one
that still works when the repeat count is not exactly two for values other than the answer… as long as it is
even.

<!-- code: hash_set -->

## The general form

*Find what is unpaired, using an operation in which pairs cancel:*

| Problem | Tool |
|---|---|
| 136 Single Number | XOR of all |
| 268 Missing Number | XOR of all values and all indices |
| 389 Find the Difference | XOR of all characters of both strings |
| 260 Single Number III (two singles) | XOR of all = `a ^ b`; split the numbers by one bit where `a` and `b` differ |
| 137 Single Number II (others appear three times) | count each bit modulo 3 |
| 1720 Decode XORed Array, 1310 XOR Queries of a Subarray | prefix XORs: `x ^ y ^ y = x` |

## Edge cases

- A single element.
- Negative numbers and zero (XOR works on the two's-complement bits unchanged).
- Pairs that are not adjacent.

## Related problems

- 137 Single Number II, 260 Single Number III, 268 Missing Number, 389 Find the Difference.
