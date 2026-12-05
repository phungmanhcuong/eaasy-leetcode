## The task

A 9 × 9 Sudoku board is partly filled. Decide whether the filled cells break a rule: no digit twice in a row, in
a column, or in one of the nine 3 × 3 boxes. Whether the board can be *solved* is not asked.

## Background

**"No duplicates in a group" = a "seen" set per group.** Each filled cell belongs to three groups (its row, its
column, its box). Visit every cell once and ask each of its three groups "have you seen this digit?" One pass,
27 small sets.

**Mapping a cell to its box.** `r / 3` and `c / 3` (integer division) are the box's row and column, each 0–2;
`r / 3 * 3 + c / 3` numbers the boxes 0–8. Mapping 2-D coordinates to a group index with division and modulo is a
routine step in grid problems.

**A set of small integers is a bitmask.** A set over the digits 1–9 fits in the bits of one integer:

| Set operation | Bit operation |
|---|---|
| is `d` in the set? | `mask & (1 << d) != 0` |
| add `d` | `mask \|= 1 << d` |
| remove `d` | `mask &= ~(1 << d)` |
| union / intersection | `a \| b`, `a & b` |

Bitmasks are faster and smaller than hash sets, and they become essential in the solver (problem 37), where "which
digits are still free for this cell?" is `~(rows[r] | cols[c] | boxes[b])`.

## Approaches

### 1. One pass, a bitmask per row, column and box

**Complexity.** The board has a fixed size: 81 cells, O(1). In general, for an n × n board, O(n²) time and O(n)
integers.

**Choose it when** asked this question, and as preparation for the solver.

<!-- code: bitmasks -->

### 2. One pass, one set of tagged entries

Put three entries per filled cell into a single hash set: *"5 in row 0"*, *"5 in column 0"*, *"5 in box 0-0"*. A
duplicate entry is a broken rule.

**Complexity.** The same order; strings or tuples are hashed, so it is slower by a constant factor.

**Choose it when** you want the most readable version: the code reads like the rules.

<!-- code: one_set -->

## The general form

*Check a constraint "all different" over overlapping groups in one pass:* map each item to the ids of its groups
and keep a seen-structure per group.

- 37 Sudoku Solver: the same three masks, updated while placing and removing digits.
- 51 N-Queens: groups are columns, diagonals (`r − c`) and anti-diagonals (`r + c`).
- 2133 Check if Every Row and Column Contains All Numbers: rows and columns only.
- 1001 Grid Illumination: counters instead of sets, because lamps are added and removed.

## Edge cases

- An empty board is valid.
- A duplicate that is visible only in a box (the two cells share neither row nor column).
- A board that is valid by these rules may still have no solution; that is not the question.

## Related problems

- 37 Sudoku Solver, 51 N-Queens, 73 Set Matrix Zeroes.
