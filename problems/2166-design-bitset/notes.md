## The task

Design a bitset with `fix(i)` (set bit `i` to 1), `unfix(i)` (set it to 0), `flip()` (change every bit), and `all()`,
`one()`, `count()`, `toString()`.

## Background

**Do not flip every bit.** Flipping all bits on each call would be slow. Instead keep a single "flipped" flag: the real
value of bit `i` is the stored bit XOR the flag. Flipping just toggles the flag.

**Keep the number of 1s up to date.** `fix` and `unfix` change it by one when they really change a bit. `flip` turns it
into `size − count`. Then `all`, `one` and `count` are O(1).

## Approaches

### 1. Store the bits and a 'flipped' flag; a bit's real value is stored XOR flipped; keep the count of 1s, so flip just swaps the count with size - count

**Complexity.** O(1) per call, O(size) for `toString`.

<!-- code: flip_flag -->

## The general form

*An operation on everything at once: store it as a flag and apply it when reading.*

- 2166 Design Bitset.
- 1622 Fancy Sequence.

## Edge cases

- `fix` on a bit that is already 1.
- Several flips in a row.

## Related problems

- 1622.
