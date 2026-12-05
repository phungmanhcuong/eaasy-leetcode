## The task

Flip every bit of the binary representation of `n` (without leading zeros) and return the resulting number.

## Background

**Complement within a fixed width = XOR with all ones of that width.** The language's `~n` flips all 32 (or
infinitely many) bits, including the leading zeros. Restrict the flip to the length `L` of `n`:

```text
mask = 2^L − 1 = 111…1 (L ones)          answer = n XOR mask = mask − n
```

**Finding the mask.** Grow `1, 11, 111, …` until it is at least `n`; or use the bit length
(`(1 << n.bit_length()) − 1`, `Integer.highestOneBit(n) * 2 − 1`).

**The special case 0.** Zero is written `"0"`: one digit, complement `1`. Starting the mask at 1 handles it
(a mask of 0 would give 0).

**Same problem:** 476 (number complement, for `n ≥ 1`). Related bit-mask idioms: `n & (n − 1)` clears the
lowest set bit (191, 231), `n & −n` isolates it, `n ^ (n >> 1)` gives the Gray code (89).

## Approaches

### 1. Build the mask of ones as long as n's binary form and XOR

**Complexity.** O(log n) time, O(1) space.

<!-- code: xor_with_mask -->

## The general form

*Bit manipulation with a width-limited mask:*

- 1009 Complement of Base 10 Integer, 476 Number Complement.
- 190 Reverse Bits, 191 Number of 1 Bits.
- 693 Binary Number with Alternating Bits.
- 231 Power of Two, 342 Power of Four.

## Edge cases

- `n = 0` (answer 1).
- All ones (`7 → 0`).
- Powers of two (`8 → 7`).

## Related problems

- 476 Number Complement, 191, 231.
