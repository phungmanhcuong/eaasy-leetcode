## The task

A crossword board has empty cells `' '`, letters, and blocked cells `'#'`. Can `word` be placed in a row or column
(left to right, right to left, top to bottom or bottom to top) so that it exactly fills a slot? A slot is bounded by
`#` or the board's edge on both ends; every cell must be empty or already hold the right letter.

## Background

**Cut every row and column at the `#` cells.** Each piece is a slot. The word fits a slot of the same length if each
cell is empty or matches; try the word forwards and backwards (backwards covers right-to-left and bottom-to-top).

## Approaches

### 1. Every maximal run of non-'#' cells in a row or column is a slot; the word fits a slot of the same length if each cell is empty or already the right letter, reading forwards or backwards

**Complexity.** O(m · n).

<!-- code: slots_both_ways -->

## The general form

*Fit a pattern into a grid: split rows and columns at the blockers, test each piece both ways.*

- 2018 Check if Word Can Be Placed In Crossword.
- 79 Word Search.

## Edge cases

- A slot longer than the word (no fit).
- Letters already on the board.

## Related problems

- 79.
