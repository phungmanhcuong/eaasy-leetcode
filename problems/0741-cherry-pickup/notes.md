## The task

In an `n × n` grid a cell is empty (0), holds a cherry (1) or is a thorn (−1, impassable). Walk from the
top-left to the bottom-right moving right or down, then back to the top-left moving left or up, picking every
cherry passed (a cherry can be picked once). Return the maximum number of cherries, or 0 if no round trip
exists.

## Background

**Why "best path, then best path again" fails.** Taking the best forward path greedily and then the best
return path on what is left is not optimal: the first path may take cherries in a way that leaves the rest
uncollectable in a single second pass (the 7 × 7 test case: greedy gives 14, the optimum is 15). The two trips
must be optimised **together**.

**Reformulation: two walkers going forward.** The return trip reversed is just another path from the top-left
to the bottom-right. So: *two walkers start at (0, 0) and both go to (n − 1, n − 1), moving right or down;
cherries on cells visited by either are counted once*.

**Synchronise them by step count.** Let both walkers move one step at a time. After `t` steps each is on the
anti-diagonal `row + column = t`. Two consequences:

- the state is `(t, r1, r2)`: the columns follow as `c = t − r`: **O(n³) states** instead of O(n⁴);
- the walkers can only share a cell **at the same time step** (a cell lies on exactly one anti-diagonal), so
  "count a shared cherry once" is a local rule: add `grid[r1][c1]`, and add `grid[r2][c2]` only if `r1 ≠ r2`.
  No memory of which cherries were taken earlier is required: this is what makes the DP possible.

**Transition.** Each walker arrived from above or from the left: four combinations of predecessors.

```text
dp[t][r1][r2] = max over (p1 ∈ {r1−1, r1}, p2 ∈ {r2−1, r2}) of dp[t−1][p1][p2]
                + grid[r1][t−r1] + (grid[r2][t−r2] if r1 ≠ r2)
```

Unreachable states carry −∞; thorns are skipped. If the final state is unreachable the answer is 0.

**Symmetry.** The walkers are interchangeable: restricting to `r1 ≤ r2` halves the work.

**The same trick** solves 1463 (Cherry Pickup II: two robots moving down row by row, state = row and the two
columns) and the classical "two disjoint paths" grid problems.

## Approaches

### 1. Two walkers go from the start together; DP over (step, row of walker 1, row of walker 2)

**Complexity.** O(n³) time, O(n²) space (one layer per step).

**Choose it when** asked this question.

<!-- code: two_walkers_bottom_up -->

### 2. The same recurrence top-down from the start

**Complexity.** O(n³) time and space.

**Choose it when** the recursive statement is easier to derive first.

<!-- code: two_walkers_memo -->

## The general form

*Two paths optimised jointly: advance both in lock-step and make the state the pair of positions.*

- 741 Cherry Pickup (steps along anti-diagonals).
- 1463 Cherry Pickup II (rows; two columns).
- 64 Minimum Path Sum, 62 Unique Paths (one walker).
- 2267 Check if There Is a Valid Parentheses String Path (one walker with an extra state).
- 1937 Maximum Number of Points with Cost (row by row with prefix maxima).

## Edge cases

- The end is unreachable (0).
- A 1 × 1 grid.
- Both walkers forced through the same cells (counted once).
- Inputs where the best first path alone is not part of the optimum.

## Related problems

- 1463 Cherry Pickup II, 64 Minimum Path Sum, 63 Unique Paths II.
