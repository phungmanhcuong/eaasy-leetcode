## The task

Return the Hamming distance between two non-negative integers: the number of bit positions in which they
differ.

## Background

**XOR is "differs".** `x ^ y` has a 1 exactly in the positions where `x` and `y` have different bits. The
Hamming distance is therefore the number of 1 bits of `x ^ y`: a **population count** (problem 191).

**Counting the ones.** `d & (d − 1)` clears the lowest set bit of `d`; repeating until `d` is 0 takes one step
per set bit (Kernighan's method). Languages also offer a built-in: `Integer.bitCount(x ^ y)` in Java,
`(x ^ y).bit_count()` or `bin(x ^ y).count("1")` in Python, usually compiled to a single processor
instruction.

Two tiny facts carry the whole solution, and both recur constantly: *XOR isolates differences* (136, 268, 389,
421) and *n & (n − 1) removes one bit* (191, 231, 338).

**Why it matters.** Hamming distance measures how different two bit strings are: the number of single-bit
errors that turn one into the other. It underlies error-correcting codes (a code with minimum distance 3
corrects one error), similarity hashing, and the Gray code of problem 89 (consecutive codes at distance 1).

## Approaches

### 1. XOR marks the differing bits; count them by clearing the lowest set bit

**Complexity.** One iteration per differing bit (at most 31).

**Choose it when** asked this question.

<!-- code: xor_popcount -->

### 2. Compare the two numbers bit by bit

**Complexity.** 31 iterations.

**Choose it when** spelling out the definition.

<!-- code: bit_by_bit -->

## The general form

*Count differing positions:*

- 461 Hamming Distance (two integers).
- 477 Total Hamming Distance (all pairs: count per bit position, `ones × zeros`).
- 191 Number of 1 Bits, 338 Counting Bits (the popcount itself).
- 2220 Minimum Bit Flips to Convert Number (the same computation).
- 1318 Minimum Flips to Make a OR b Equal to c (per-bit case analysis).
- 72 Edit Distance (differences when insertions and deletions are allowed too).

## Edge cases

- Equal numbers (0).
- One number 0 (the popcount of the other).
- The largest inputs (31 differing bits).

## Related problems

- 191 Number of 1 Bits, 477 Total Hamming Distance, 2220 Minimum Bit Flips to Convert Number, 136 Single Number.
