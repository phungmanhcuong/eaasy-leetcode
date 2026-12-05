## The task

Place up to `introvertsCount` introverts and `extrovertsCount` extroverts in an `m × n` grid (at most 5 × 5;
nobody has to be placed). An introvert starts with 120 happiness and loses 30 for each neighbour (up, down,
left, right). An extrovert starts with 40 and gains 20 for each neighbour. Return the largest total
happiness.

## Background

**Fill the grid cell by cell**, left to right, top to bottom. When placing a person, only the cell **above**
and the cell to the **left** are already decided; the cells below and to the right are handled later, when
those cells are filled (each pair of neighbours is counted once, when its second person is placed).

**What must we remember?** Only the last `n` cells (one full row's width). The oldest of them is directly
above the current cell; the newest is to its left. Each cell is empty, introvert or extrovert, so the window
is a number in base 3: at most 3⁵ = 243 values. This "remember just the boundary" trick is called a
*broken-profile DP*.

**The state:** (cell index, introverts left, extroverts left, window). That is at most
25 · 7 · 7 · 243 ≈ 300,000 states, each with 3 choices.

**Score for a new pair of neighbours.** Both people change: an introvert loses 30 and an extrovert gains 20.
So placing a person next to someone adds `(change for me) + (change for them)`.

**Related:** 1349 (students in an exam room: row-by-row masks), 1411, 1931.

## Approaches

### 1. Fill the grid cell by cell, remembering the last n cells (empty / introvert / extrovert, base 3); the cell above is the oldest of them and the cell to the left the newest; add each new person's score and the change to its neighbours

**Complexity.** O(m · n · I · E · 3ⁿ) time and space.

<!-- code: cell_by_cell_profile -->

## The general form

*Grid DP where each cell only interacts with its neighbours: remember the last row's worth of cells (a
"profile").*

- 1659 Maximize Grid Happiness.
- 1349 Maximum Students Taking Exam.
- 1931 Painting a Grid With Three Different Colors.

## Edge cases

- Nobody to place (0).
- Placing fewer people than allowed is better.
- One-column grids (the cell above is also the newest cell).

## Related problems

- 1349, 1931.
