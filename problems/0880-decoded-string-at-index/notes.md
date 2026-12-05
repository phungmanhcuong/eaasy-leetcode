## The task

An encoded string is decoded onto a tape: a letter is written; a digit `d` means the whole tape so far is
repeated so that it appears `d` times in total. Return the k-th letter (1-indexed) of the decoded string,
which may be astronomically long.

## Background

**The decoded string cannot be built**: its length can exceed 2⁶³ even though `k ≤ 10⁹`. Only **lengths** are
tracked.

**Forward pass: the length.** `size` after each symbol: `size + 1` for a letter, `size · d` for a digit.

**Backward pass: undo the construction.** Walk the encoded string from the end, keeping the invariant *"the
answer is the k-th character of the decoded prefix of length `size`"*:

- **a digit `d`**: the prefix is `d` copies of a block of length `size / d`. Position `k` in it is the same as
  position `k mod (size / d)` in one block: reduce `k`, then set `size /= d`;
- **a letter**: it is the last character of the prefix. If `k` equals `size` (written as `k mod size == 0`),
  that letter is the answer; otherwise drop it: `size −= 1`.

Doing `k %= size` at the top of every step covers both cases at once: after the reduction, `k == 0` means "the
last character of the current prefix".

**Why backwards.** Going forwards one would have to know, when reaching a digit, which copy the target falls
into, and that depends on everything that comes later. Going backwards, every step either answers or shrinks
the problem to a smaller prefix: *reduce the index instead of expanding the data*. The same idea locates the
k-th symbol in 779 (k-th symbol in grammar), 1545 and 394-style encodings with huge outputs.

**Overflow.** In Java use `long` for `size`; with the given guarantee (decoded length < 2⁶³) it fits. Python
integers do not overflow.

## Approaches

### 1. Compute the decoded length, then walk the encoded string backwards reducing k modulo the block lengths

**Complexity.** O(n) time, O(1) space.

<!-- code: length_then_unwind -->

## The general form

See [problem 779](../0779-k-th-symbol-in-grammar/README.md): find one element of a generated sequence without
building it.

- 880 Decoded String at Index (undo repetitions with modulo).
- 779 K-th Symbol in Grammar, 1545 Find Kth Bit in Nth Binary String.
- 394 Decode String (when the output is small enough to build).
- 440 K-th Smallest in Lexicographical Order, 60 Permutation Sequence.
- 2222-style counting by lengths.

## Edge cases

- `k` equal to the full decoded length (the last letter).
- `k` falling exactly at the end of a repeated block (`k mod size == 0`).
- Several digits in a row (lengths multiply).
- A letter appended after a huge repetition.

## Related problems

- 394 Decode String, 779 K-th Symbol in Grammar, 1545, 900 RLE Iterator.
