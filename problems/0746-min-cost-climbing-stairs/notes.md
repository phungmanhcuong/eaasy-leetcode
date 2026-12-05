## The task

`cost[i]` is paid to leave step `i`, after which you may climb one or two steps. You may start on step 0 or
step 1. Return the minimum cost to reach the **top**, the position just past the last step.

## Background

[Problem 70](../0070-climbing-stairs/README.md) (count the ways) turned into an optimisation: the same
"one or two steps" recurrence with `min` and costs instead of a sum of counts.

**Define the state precisely.** Let `reach[i]` be the cheapest cost to **arrive** at position `i` (not yet
having paid `cost[i]`). Position `n` is the top.

```text
reach[0] = reach[1] = 0                                   free starting positions
reach[i] = min(reach[i−1] + cost[i−1],  reach[i−2] + cost[i−2])
answer   = reach[n]
```

The common mistakes come from blurring the definition: whether the cost of a step is paid on arrival or on
departure, and where the "top" is (index `n`, not `n − 1`). Either convention works if used consistently; the
alternative "cost including this step" gives `pay[i] = cost[i] + min(pay[i−1], pay[i−2])` with answer
`min(pay[n−1], pay[n−2])`.

**Two variables suffice**, since each value depends on the previous two.

**Top-down** says the same from the other side: the cheapest way to finish from step `i` is its cost plus the
cheaper of finishing from `i + 1` or `i + 2`.

**The DP recipe, in miniature:** (1) define the state in a sentence, (2) write the transition, (3) fix the base
cases, (4) decide where the answer is, (5) reduce the memory. This problem is the smallest instance on which
all five steps are visible.

## Approaches

### 1. DP on the cost to stand on each step, keeping the last two values

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_variables -->

### 2. Top-down: cheapest way to reach the top from a step

**Complexity.** O(n) time and space.

**Choose it when** deriving the recurrence.

<!-- code: memo_recursion -->

## The general form

*Linear DP where a state depends on the previous one or two states:*

| Problem | Transition |
|---|---|
| 70 Climbing Stairs | ways[i] = ways[i−1] + ways[i−2] |
| 746 Min Cost Climbing Stairs | min of the two predecessors plus their cost |
| 198 House Robber | max(skip, take + two back) |
| 91 Decode Ways | weighted sum of one and two back |
| 1137 N-th Tribonacci Number | three predecessors |

## Edge cases

- Two steps (start on the cheaper one).
- Costs of zero.
- An expensive step that should be jumped over.

## Related problems

- 70 Climbing Stairs, 198 House Robber, 509 Fibonacci Number, 1137.
