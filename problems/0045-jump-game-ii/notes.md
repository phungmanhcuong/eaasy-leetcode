## The task

Standing on index 0 of an array, each cell tells the maximum jump length from there. The last index is guaranteed
reachable. Return the smallest number of jumps to get there.

## Background

**Fewest steps = breadth-first search.** Think of indices as nodes and "can jump from i to j" as edges. The
fewest jumps to an index is its BFS level. In this graph the levels have a special shape: **each level is a
contiguous range of indices**. If index `j` is reachable in `k` jumps, so is every index before it (jump shorter
on the last jump). So level `k` is the range `(end of level k−1, end of level k]`, and a BFS needs no queue: two
numbers describe the frontier.

```text
nums:   2  3  1  1  4
level:  0 |1  1 |2  2          level 1 = indices 1..2, level 2 = indices 3..4
```

While scanning a level, `farthest = max(i + nums[i])` is the end of the next level. When the scan reaches the end
of the current level, a jump is counted and the next level begins.

This is also a greedy statement: *among all cells reachable now, it never hurts to jump from the one that reaches
furthest*, because reach is all that matters for the next step.

## Approaches

### 1. Greedy: jump when the current reach is used up

**The loop bound.** The loop stops before the last index. If it included it and the last index were exactly the
end of a level, a jump out of the goal would be counted.

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: greedy_levels -->

### 2. Fewest jumps to each index

`best[j] = min(best[i] + 1)` over all `i` that can reach `j`: the plain shortest-path relaxation.

**Complexity.** O(n · max jump), up to O(n²); with n = 10⁴ and jumps up to 1000 it is about 10⁷ steps: accepted in
Java, slow in Python. Space O(n).

**Choose it when** the levels are not contiguous, for example when each cell allows only *exactly* `nums[i]` or a
set of specific jumps (1306 Jump Game III, 1345 Jump Game IV); then it is real BFS or DP and the greedy shortcut
is gone.

<!-- code: dp -->

## The general form

*Cover a line with the fewest intervals, each start lying inside what is already covered:* scan left to right,
track the furthest end among intervals that start inside the covered part, and "spend" one interval whenever the
covered part runs out.

- 45 Jump Game II: interval `[i, i + nums[i]]` at every index.
- 1024 Video Stitching: clips as intervals.
- 1326 Minimum Number of Taps to Open to Water a Garden: tap `i` covers `[i − r, i + r]`.
- 55 Jump Game: only "is the end covered at all?".

## Edge cases

- One cell: 0 jumps.
- A jump that overshoots the end.
- The level boundary falling exactly on the last index.

## Related problems

- 55 Jump Game, 1024 Video Stitching, 1326 Minimum Number of Taps, 1306 Jump Game III.
