## The task

Build a spreadsheet with columns `A` to `Z` and a given number of rows, all starting at 0. Support setting a cell, resetting it to 0, and
evaluating a formula `=X+Y`, where `X` and `Y` are each a number or a cell name.

## Background

**Store only what was set.** A hash map from cell name to value; a missing cell is 0. No grid is needed, and the row count does not matter.

**Formulas.** Drop the `=`, split at `+`. A part that starts with a letter is a cell name; otherwise it is a number.

## Approaches

### 1. Keep only the cells that were set, in a hash map from cell name to value (a missing cell is 0); a formula is two parts joined by '+', each a number or a cell name

**Complexity.** O(1) per call.

<!-- code: cell_map -->

## The general form

*Sparse grids: a hash map from position to value, with a default for missing cells.*

- 3484 Design Spreadsheet.
- 2296 Design a Text Editor.

## Edge cases

- Reading a cell that was never set (0).
- Setting the same cell twice.

## Related problems

- 2296.
