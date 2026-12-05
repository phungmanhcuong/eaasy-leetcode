## The task

Houses stand in a row, each with some money. Robbing two **adjacent** houses sets off the alarm. Return the
largest amount that can be taken.

## Background

**The take-or-skip DP.** Problem 70 (climbing stairs) counted with `f(n) = f(n−1) + f(n−2)`. This problem
**optimises** with the same dependence on the previous two states, and it is the standard first example of a
decision DP.

Consider the last house of a prefix. Either it is skipped, and the answer is the best for the houses before it;
or it is robbed, and then the house before it cannot be:

```text
best[i] = max( best[i−1],  best[i−2] + money[i] )
```

The two cases are exhaustive, and each leaves a smaller instance that must itself be solved optimally (optimal
substructure). Only two earlier values are needed: two rolling variables.

**Why the simple greedy rules fail.**

- "Every other house": `[2, 1, 1, 2]` → the best is 2 + 2, skipping **two** houses in a row.
- "Richest house first": `[60, 100, 60]` → taking 100 blocks both 60s, which together are worth more.

A local rule cannot know whether giving up a neighbour pays off; the DP compares both futures at every step.

**The abstract problem.** Choosing elements of a sequence with no two adjacent, maximising the sum, is the
**maximum-weight independent set on a path graph**. On a path (and on trees, problem 337) it is solved by this
DP; on general graphs the same question is NP-hard. Many problems reduce to it after a transformation (740
Delete and Earn: bucket the values, then rob houses).

## Approaches

### 1. Best loot up to each house, two rolling values

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: two_variables -->

### 2. Recursion from each house with memo

"From house `i` on: skip it, or rob it and continue from `i + 2`." Without the memo the recursion repeats work
exponentially (it is the Fibonacci recursion).

**Complexity.** Time O(n), space O(n).

**Choose it when** deriving the recurrence; write this first, then convert to the loop.

<!-- code: memo_recursion -->

## The general form

*Pick items from a structure so that no two picked items conflict, maximising value:*

| Problem | Structure | Change to the recurrence |
|---|---|---|
| 198 House Robber | a row | `max(skip, take + two back)` |
| 213 House Robber II | a circle | solve twice: without the first house, without the last |
| 337 House Robber III | a tree | per node: (best if robbed, best if not) |
| 740 Delete and Earn | values on a number line | bucket by value first |
| 2140 Solving Questions With Brainpower | a row with variable skips | `max(skip, take + best[i + 1 + skip])` |
| 1388 Pizza With 3n Slices | a circle, exactly n picks | add a count dimension |
| 309 Stock with Cooldown | days | the same "cannot act on adjacent days" constraint |

## Edge cases

- One house; two houses.
- All zeros.
- A best plan that skips two neighbouring houses.

## Related problems

- 213 House Robber II, 337 House Robber III, 740 Delete and Earn, 70 Climbing Stairs, 53 Maximum Subarray.
