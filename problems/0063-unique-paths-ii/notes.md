## The task

As in problem 62, a robot walks from the top-left to the bottom-right cell of a grid moving only right or down,
but some cells hold obstacles (marked 1) and cannot be entered. Count the paths.

## Background

The recurrence of [problem 62](../0062-unique-paths/README.md) survives with one added rule:

```text
ways[r][c] = 0                                  if the cell is an obstacle
ways[r][c] = ways[r-1][c] + ways[r][c-1]        otherwise
```

What does **not** survive is the binomial formula: obstacles destroy the symmetry it counts. This is the usual
relation between the two tools: a closed formula covers the regular case, dynamic programming absorbs irregular
constraints with no change of structure.

**The first row and column are no longer all 1.** In problem 62 the border cells were initialised to 1. Here an
obstacle in the first row blocks everything to its right (there is no other way to get there). Initialising
borders by hand is the classic source of bugs; a cleaner setup makes them ordinary cells:

- start with `ways = [1, 0, 0, …]` (one way to be at the start, nothing else known);
- process **every** row, including the first, with the same rule; for column 0 there is no left neighbour, so
  only "obstacle → 0" applies.

A blocked start then yields 0 without a special test, because the first cell is cleared like any other obstacle.

## Approaches

### 1. Count paths row by row, obstacles count 0

**Complexity.** Time O(m·n), space O(n).

**Choose it when** asked this question.

<!-- code: dp_row -->

### 2. Recursion from the goal with memo

Ask "how many paths reach (r, c)?" recursively; outside the grid and on obstacles the answer is 0, at the start
it is 1. The memo makes each cell cost O(1) after its first evaluation.

**Complexity.** Time and space O(m·n) (grid up to 100 × 100; recursion depth up to m + n).

**Choose it when** you think top-down first; the base cases read exactly like the rules. It also only explores
cells from which the goal side is reachable.

<!-- code: memo_recursion -->

## The general form

See the table in problem 62. The same "blocked cells contribute nothing" rule turns up as:

- 1463 Cherry Pickup II, 741 Cherry Pickup: two walkers at once, state = both positions.
- 980 Unique Paths III: every free cell must be visited exactly once: no DP over cells exists, backtracking.
- 2435 Paths in Matrix Whose Sum Is Divisible by K: an extra state dimension (the remainder).

## Edge cases

- Start or goal blocked: 0.
- A 1 × 1 grid, free or blocked.
- An obstacle in the first row or first column.
- No path at all.

## Related problems

- 62 Unique Paths, 64 Minimum Path Sum, 980 Unique Paths III.
