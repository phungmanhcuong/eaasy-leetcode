## The task

In an m × n matrix, wherever a cell is 0, set its whole row and whole column to 0. Do it in place. The follow-up
asks for constant extra memory.

## Background

**Separate reading from writing.** The trap is to zero a row the moment a 0 is found: the new zeros are then
found later and spread to rows and columns that never had one. Any in-place transformation whose output cells
feed back into the decision needs two phases, *collect the facts*, then *apply them*.

**What must be remembered** is only "which rows" and "which columns": `m + n` bits, not `m · n`.

**Where to keep m + n bits without extra memory.** The matrix has a row of `n` cells and a column of `m` cells
that can be borrowed: the first row and the first column. Cell `matrix[0][c]` can hold "column `c` must be
zeroed" and `matrix[r][0]` "row `r` must be zeroed", because if that fact is true the cell will end up 0 anyway.
Writing a marker therefore never destroys information that is still needed, with one exception: the first row and
column **themselves**. Whether *they* contained a zero originally must be saved in two booleans before the
markers overwrite the evidence, and they must be processed last.

This "use part of the input as the bookkeeping area" idea also carried problem 41 (first missing positive) and
appears in every O(1)-space in-place problem.

## Approaches

### 1. Use the first row and column as marker storage

Order of work:

1. record whether the first row / first column contain a zero;
2. scan the inner cells and write markers into the first row and column;
3. zero the inner cells according to the markers;
4. zero the first row and/or column if step 1 said so.

**Complexity.** Time O(m·n), extra space O(1).

**Choose it when** the follow-up is asked.

<!-- code: first_row_col_markers -->

### 2. A flag per row and per column

**Complexity.** Time O(m·n), space O(m + n).

**Choose it when** in doubt: it is short and obviously correct, and the natural first answer before optimising.

<!-- code: row_col_flags -->

## The general form

*Update every cell from the original values of other cells, in place:* the new value must not be read as if it
were an old one.

- 73 Set Matrix Zeroes: markers in the first row and column.
- 289 Game of Life: encode "old state → new state" in spare bits of each cell, then decode in a second pass.
- 48 Rotate Image: follow cycles so that each value is read before it is overwritten.
- 238 Product of Array Except Self: prefix pass and suffix pass, output array as storage.

## Edge cases

- A zero in the first row but not in the first column, and the reverse.
- A zero at `[0][0]` (it must not be taken as a marker for both unless both really need it).
- A single row or a single column.
- No zeros at all.

## Related problems

- 289 Game of Life, 41 First Missing Positive, 48 Rotate Image, 2022 Convert 1D Array Into 2D Array.
