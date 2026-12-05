## The task

Flip every bit in the binary representation of a positive integer, **without its leading zeros**, and return the
result (`5 = 101₂ → 010₂ = 2`). Problem 1009 is the same task.

## Background

**Why `~num` is not the answer.** The bitwise NOT flips **all** 32 bits, including the leading zeros, which
become ones: `~5` is `−6`. The complement asked for covers only the bits from the highest set bit downwards.

**Mask and XOR.** Build a mask of ones exactly as wide as the number, and XOR with it:

```text
num  = 0000…0101
mask = 0000…0111          (2^k − 1, where k is the number of bits of num)
num ^ mask = 0000…0010
```

`x ^ 1` flips a bit and `x ^ 0` keeps it, so the mask selects which bits get flipped. Equivalent forms:
`mask − num`, or `~num & mask`.

**Building the mask.** Shift-and-or until it covers the number (`1, 11, 111, …`), or use the bit length:
`(1 << bitLength) − 1`. In Java, `Integer.highestOneBit(num)` gives the top bit, and
`(highestOneBit << 1) − 1` the mask (for the largest int this overflows conveniently to the right mask, but the
loop version avoids having to think about it).

**The identity behind it.** `num + complement = 2ᵏ − 1` (all ones): the complement is the distance to the next
"all ones" number.

## Approaches

### 1. XOR with a mask of ones as wide as the number

**Complexity.** O(number of bits).

**Choose it when** asked this question.

<!-- code: xor_with_mask -->

### 2. Rebuild the number, writing the opposite of every bit

**Complexity.** O(number of bits).

**Choose it when** spelling the definition out bit by bit.

<!-- code: flip_bit_by_bit -->

## The general form

See the bit-trick lists in problems 191 and 342. Masks that cover "the used part" of a number:

- 476 Number Complement, 1009 Complement of Base 10 Integer.
- 190 Reverse Bits, 693 Binary Number with Alternating Bits (`n ^ (n >> 1)` must be all ones).
- 201 Bitwise AND of Numbers Range (common prefix of the bits).
- 2595 Number of Even and Odd Bits (masks for positions).

## Edge cases

- 1 (the complement is 0).
- Numbers that are all ones (the complement is 0).
- Powers of two (the complement is all ones below).
- The largest 32-bit value.

## Related problems

- 1009 Complement of Base 10 Integer, 190 Reverse Bits, 461 Hamming Distance, 693.
