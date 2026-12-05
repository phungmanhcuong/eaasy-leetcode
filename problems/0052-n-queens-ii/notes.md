## The task

Return the **number** of ways to place `n` queens on an n × n board so that no two attack each other.

## Background

The search is the one of [problem 51](../0051-n-queens/README.md); read its background first. Only the leaf
action changes: return 1 instead of building a board, and add up the returns.

**Counting versus listing.** When only the count is wanted, a backtracking function is naturally written to
*return* the number of solutions below the current node. Nothing is recorded, so no board, path or copy is
needed, and the bitmask version has no undo step at all because its state is passed by value.

**Is there a formula?** No closed formula for the number of n-queens placements is known; the values
(1, 0, 0, 2, 10, 4, 40, 92, 352, 724, …) have been computed by search up to n = 27. That is a useful sanity fact
in an interview: if a question's answer has no known formula, enumeration with pruning is the expected solution.

**A symmetry speed-up.** The mirror image of a solution is a solution. Placing the first queen only in the left
half of the first row and doubling (with the middle column counted once for odd n) halves the work.

## Approaches

### 1. Count with three bitmasks

**Complexity.** Bounded by O(n!); a few machine operations per node.

**Choose it when** asked this question.

<!-- code: bitmask -->

### 2. Count with column and diagonal flags

**Complexity.** The same tree, with array or set operations per node.

**Choose it when** you want the version closest to problem 51's first approach.

<!-- code: backtracking_sets -->

## The general form

*Count the solutions of a constraint problem:* make the recursive function return a count.

- If the remaining sub-problem depends only on a **small state** (not on the whole path), add a memo and the
  search becomes dynamic programming over states (526 Beautiful Arrangement, 1986 Minimum Number of Work
  Sessions: bitmask DP). For n-queens the state (three masks) is nearly as varied as the paths, so a memo does
  not help.
- If the solutions are too many to visit, a formula or DP is needed (62 Unique Paths, 96 Unique BSTs).

## Edge cases

- n = 1 → 1; n = 2, 3 → 0.

## Related problems

- 51 N-Queens, 526 Beautiful Arrangement, 37 Sudoku Solver.
