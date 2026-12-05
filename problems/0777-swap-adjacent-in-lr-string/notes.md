## The task

A string consists of `L`, `R` and `X`. One move replaces `XL` by `LX` or `RX` by `XR`. Decide whether `start`
can be transformed into `result` (the second parameter is named `result` in the signature).

## Background

**Read the moves physically.** `X` is an empty cell, `L` and `R` are pieces:

- `XL → LX`: an `L` steps one cell to the **left** into an empty cell;
- `RX → XR`: an `R` steps one cell to the **right** into an empty cell.

Pieces never jump over each other: they only move into empty cells.

**Invariants (what no sequence of moves can change).**

1. **The sequence of pieces** (the string with the `X`s removed) stays the same.
2. Each `L` can only end up at an index **≤** its starting index.
3. Each `R` can only end up at an index **≥** its starting index.

**These conditions are also sufficient.** If the k-th piece of `start` and the k-th piece of `result` are the
same letter and its target lies on the permitted side, the moves can be carried out (process the `L`s from left
to right and the `R`s from right to left: nothing is in the way, because neighbours of the same kind have made
room and neighbours of the other kind must stay on their own side by the same conditions).

**Checking with two pointers.** Advance `i` in `start` and `j` in `result` to the next non-`X` character;
compare the letters and the positions; repeat. When one string runs out of pieces, the other must too. O(n)
time, O(1) memory, no auxiliary strings.

**The method.** For "can A be transformed into B by these moves?" questions, simulating is hopeless; look for
**invariants** (quantities every move preserves) and **monotone quantities** (things that only move one way),
then show they are sufficient. The same reasoning solves 2337 (the same problem with `_`), 1247 and parity
puzzles.

## Approaches

### 1. Match the non-X characters of both strings in order; L may only move left, R only right

**Complexity.** O(n) time, O(1) space.

<!-- code: two_pointers -->

## The general form

*Reachability under local moves: invariants plus direction constraints.*

- 777 Swap Adjacent in LR String, 2337 Move Pieces to Obtain a String.
- 1247 Minimum Swaps to Make Strings Equal (counts of mismatch types).
- 1585 Check If String Is Transformable With Substring Sort Operations (smaller digits may only move left past
  larger ones).
- 859 Buddy Strings (exactly one swap).
- 773 Sliding Puzzle (parity invariant decides solvability).

## Edge cases

- Different numbers of pieces, or pieces left over at the end of one string.
- The same pieces in a different order (`RL` vs `LR`).
- An `L` that would have to move right; an `R` that would have to move left.
- Identical strings.

## Related problems

- 2337 Move Pieces to Obtain a String, 1585, 859 Buddy Strings.
