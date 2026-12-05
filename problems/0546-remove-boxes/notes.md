## The task

A row of coloured boxes is given. In each round you remove a group of `k ≥ 1` **adjacent boxes of the same
colour** and score `k · k` points; the remaining boxes close up. Return the maximum total score.

## Background

**Why the plain interval DP fails.** The natural state "best score for the interval `[l, r]`" is not
self-contained: boxes of the interval may be removed **together with boxes outside it** (after everything
between them has gone), and the score `k²` rewards exactly that. The value of an interval depends on what is
attached to it.

**Put the missing context into the state.** Let

```text
best(l, r, k) = maximum score for boxes[l … r], given that k boxes of the same colour as boxes[l]
                are already waiting immediately to the left of l (to be removed together with it)
```

The third parameter carries the only outside information that matters: how large a group the left box will
bring along.

**Transitions for the box at `l` (with its `k` companions):**

1. **Remove the group now:** `(k + 1)² + best(l + 1, r, 0)`.
2. **Save it for later:** pick a later box `m` of the same colour, first clear the boxes strictly between
   (`best(l + 1, m − 1, 0)`), after which the group meets box `m` and the problem becomes
   `best(m, r, k + 1)`.

Take the maximum over option 1 and every such `m`.

**An important shortcut.** A run of equal boxes at the left end should always be merged (splitting a run never
helps, since `(a + b)² > a² + b²`): advance `l` while the next box has the same colour, increasing `k`. This
shrinks the state space dramatically in practice.

**Complexity.** O(n³) states (l, r, k) and O(n) choices of `m`: O(n⁴) in the worst case, far less on real
inputs because most `(l, r, k)` combinations are unreachable; top-down memoisation computes only the reachable
ones.

**The lesson.** When a DP state is not enough because the future depends on something outside it, **add that
something as a dimension**. The same step turns "paint the range" into 664 (Strange Printer) and solves 1000
(merge stones, with the number of piles as the extra dimension) and 488-style elimination puzzles.

## Approaches

### 1. Memoised recursion on (left, right, k): k equal boxes already attached to the left box

**Complexity.** O(n⁴) time in the worst case, O(n³) memory.

<!-- code: memo_with_carry -->

## The general form

See the interval-DP table in [problem 312](../0312-burst-balloons/README.md). Interval DPs that need an extra
dimension:

| Problem | Extra state |
|---|---|
| 546 Remove Boxes | number of equal boxes attached to the left end |
| 664 Strange Printer | (implicit) merge equal end characters: one turn can serve both |
| 1000 Minimum Cost to Merge Stones | number of piles the interval is reduced to |
| 87 Scramble String | a second string's interval |
| 1039, 312 | none: the choice of the last operation separates the parts |

## Edge cases

- A single box.
- All boxes equal (remove them at once: n²).
- All boxes different (n points).
- Equal boxes separated by others, where clearing the middle first pays off.

## Related problems

- 664 Strange Printer, 312 Burst Balloons, 1000 Minimum Cost to Merge Stones, 488 Zuma Game.
