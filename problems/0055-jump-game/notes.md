## The task

Standing on index 0 of an array, each cell tells the maximum jump length from there. Decide whether the last
index can be reached.

## Background

**The reachable cells form a prefix.** If index `j` can be reached, so can every index before it: the jump that
lands on `j` could have been shorter. So the whole state of the search is one number, the furthest reachable
index, and the scan is: *if I am standing inside the reachable prefix, my own jump may extend it*.

This is a **greedy** algorithm in its purest form: one pass, one variable, and a proof by invariant ("`reach` is
the furthest index reachable using cells `0..i`"). The same structure with a counter added solves problem 45
(fewest jumps).

**From DP to greedy.** The honest first formulation is a DP: `good[i]` = "the end is reachable from `i`", computed
from the back as "some `j` in `i+1 … i+nums[i]` is good". That is O(n²). The observation that only the
**leftmost** good index matters (if `i` can reach any good index it can reach the nearest one or beyond it)
collapses the table to a single number. Many greedy algorithms are found this way: write the DP, then notice
that only one extreme value of it is ever used.

## Approaches

### 1. Greedy: furthest index reachable so far

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: greedy_reach -->

### 2. From the back: move the goal to the last good index

Keep `goal`, the leftmost index from which the end is known to be reachable. Scanning right to left, an index
that can jump to `goal` or beyond becomes the new goal.

**Complexity.** Time O(n), space O(1).

**Choose it when** you want the version derived directly from the DP; it is the collapsed `good[]` table.

<!-- code: backward_goal -->

## The general form

See [problem 45](../0045-jump-game-ii/README.md) for the interval-covering family. Related "is the goal
reachable" variants need real graph search because the reachable set is no longer a prefix:

- 1306 Jump Game III (jump exactly ±arr[i]): BFS/DFS.
- 1871 Jump Game VII (jump between minJump and maxJump onto '0' cells): sliding window over reachable flags.
- 1696 Jump Game VI (maximise a score): DP with a monotonic deque.

## Edge cases

- A single cell (already at the goal, even if it holds 0).
- A zero that can be jumped over, and one that cannot.
- A zero in the last cell.

## Related problems

- 45 Jump Game II, 1306 Jump Game III, 1871 Jump Game VII, 134 Gas Station.
