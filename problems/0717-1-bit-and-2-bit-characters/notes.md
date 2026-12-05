## The task

Two characters exist: a one-bit character `0`, and two-bit characters `10` and `11`. A bit array that ends
with `0` is given. Decide whether the **last character must be the one-bit character**.

## Background

**The code is a prefix code: decoding is forced.** Reading from the left, the first bit of a character decides
its length: `0` → one bit, `1` → two bits. There is never a choice, so the bit string has exactly one decoding
and "must be" simply means "is".

**Simulate the decoding.** Jump through the array: +1 on a `0`, +2 on a `1`, stopping before the last
position. If the scan lands **exactly on the last index**, the final `0` starts a character of its own. If it
jumps **over** it (to `n`), the final `0` was the second bit of `10`.

**The shortcut: only the ones just before the end matter.** Look at the maximal block of consecutive `1`s
directly before the final `0`. The bit before that block is a `0` (or the start of the array), which
necessarily *ends* a character (a `0` is either a complete character or the second bit of one). So the block of
ones starts a fresh character:

- an **even** number of ones pairs up as `11 11 …`, and the final `0` stands alone → true;
- an **odd** number leaves one `1` that takes the final `0` → false.

This reads only the tail of the array.

**The idea behind it.** Self-synchronising points: in this code every `0` marks a character boundary on its
right. UTF-8 is designed with the same property (continuation bytes are recognisable), which is why problem 393
can validate it with a single counter.

## Approaches

### 1. Decode from the left: a 1 consumes two bits, a 0 one; see where the scan lands

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: decode_scan -->

### 2. Count the ones directly before the final 0: an even count means the 0 stands alone

**Complexity.** O(length of the trailing block of ones).

**Choose it when** you can justify the parity argument.

<!-- code: trailing_ones_parity -->

## The general form

*Decoding a prefix code by a forced left-to-right scan:*

- 717 1-bit and 2-bit Characters.
- 393 UTF-8 Validation (the lead byte gives the length).
- 91 Decode Ways (not a prefix code: choices, hence DP).
- 271 Encode and Decode Strings (length prefixes).
- 55 Jump Game (jumps forced or chosen).

## Edge cases

- A single `0`.
- `[1, 0]`: the 0 belongs to the two-bit character.
- A long block of ones before the end (parity).
- Ones separated from the end by a zero (irrelevant).

## Related problems

- 393 UTF-8 Validation, 91 Decode Ways, 55 Jump Game.
