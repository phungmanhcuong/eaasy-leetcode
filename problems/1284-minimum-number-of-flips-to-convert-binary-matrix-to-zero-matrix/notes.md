## The task

In a small binary matrix (at most 3 × 3), one step picks a cell and flips it and its up / down / left /
right neighbours (0 ↔ 1). Return the fewest steps to make every cell 0, or −1 if impossible.

## Background

**Two key facts about flips (the "Lights Out" puzzle).**

1. **Order does not matter.** Flipping is XOR, and XOR operations can be done in any order.
2. **Pressing a cell twice does nothing.** The two flips cancel.

So a solution is just a **set of cells to press**, each at most once. With at most 9 cells there are at most
2⁹ = 512 sets. Try them all and keep the smallest set that clears the matrix.

**Bitmask encoding.** Store the matrix as a 9-bit number. Pressing cell `i` XORs the number with a fixed
mask `effect[i]` (the cell and its neighbours).

**BFS view.** Equivalently, BFS over the 512 possible matrices, where each press is an edge. It finds the
same answer and is the general method when the moves do **not** commute.

**For bigger boards** (Lights Out in general): solve a system of linear equations over XOR (Gaussian
elimination mod 2), or fix the first row's presses and let each next row be forced.

## Approaches

### 1. Pressing a cell twice cancels out, so try every set of cells to press (at most 2^9) and keep the smallest one that clears the matrix

**Complexity.** O(2^(mn) · mn), at most 512 · 9.

**Choose it when** asked this question.

<!-- code: try_all_press_sets -->

### 2. BFS over the matrix encoded as a bitmask; one move flips a cell and its neighbours

**Complexity.** O(2^(mn) · mn) time and space.

<!-- code: bfs_on_masks -->

## The general form

*Puzzles with flip moves: moves commute and cancel, so search over sets of moves (or BFS over states).*

- 1284 Minimum Number of Flips to Convert Binary Matrix to Zero Matrix.
- 995 Minimum Number of K Consecutive Bit Flips.
- 773 Sliding Puzzle (BFS over board states).
- 672 Bulb Switcher II.

## Edge cases

- Already all zeros (0).
- Impossible starting states (−1).
- A single row.

## Related problems

- 995, 773, 672.
