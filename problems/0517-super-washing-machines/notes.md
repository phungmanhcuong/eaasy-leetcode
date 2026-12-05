## The task

Washing machines stand in a line, each holding some dresses. In one move you choose **any number of machines**,
and each chosen machine passes **one** dress to an adjacent machine, all at the same time. Return the minimum
number of moves after which all machines hold the same number of dresses, or −1 if that is impossible.

## Background

Simulation is hopeless; the answer comes from **lower bounds that turn out to be attainable**.

**Feasibility.** The total must be divisible by the number of machines; the target is the average.

**Bound 1: flow across a boundary.** Cut the line between machine `i` and machine `i + 1`. The machines on the
left hold `balance = Σ (machines[j] − target)` dresses too many (or, if negative, too few). Exactly `|balance|`
dresses must cross this cut, and **only one dress can cross a given cut per move** (the cut has one machine on
each side, and a machine passes one dress per move). So at least `|balance|` moves are needed.

**Bound 2: a machine that must give.** A machine with `surplus = machines[i] − target > 0` has to pass on at
least `surplus` dresses in total, and it can pass on **only one per move**, even if it gives to both sides.
So at least `surplus` moves are needed.

(A machine with a *deficit* does not give this second bound: it can **receive** from both neighbours in the same
move.)

**The answer is the largest of all these bounds:**

```text
moves = max over i of  max( |balance_i|, surplus_i )
```

That this maximum is achievable is the non-obvious half; a scheduling argument shows that the flows never have
to wait for one another beyond what the bounds already demand. The asymmetry between giving (one per move) and
receiving (two per move) is why `[0, 3, 0]` needs 2 moves (the middle machine must give 2, one at a time) while
`[1, 0, 5]` needs 3 (3 dresses must cross the last boundary).

**The method.** *Think about what must flow across each boundary*: the prefix sum of surpluses. The same view
solves 979 (Distribute Coins in Binary Tree: flow across each edge, summed), 1094 / 1109 (prefix balances) and
gas-station style problems (134).

## Approaches

### 1. Answer = max over machines of max(|flow across the boundary|, surplus of the machine)

**Complexity.** O(n) time, O(1) space.

<!-- code: prefix_balance -->

## The general form

*Redistribution problems solved by the flow across cuts (prefix sums of surplus):*

| Problem | Cost model | Answer |
|---|---|---|
| 517 Super Washing Machines | parallel moves, one dress per machine per move | max of the per-cut and per-machine bounds |
| 979 Distribute Coins in Binary Tree | one coin over one edge = one move | sum over edges of |flow| |
| 453 / 462 Minimum Moves to Equal Array Elements | change values, no neighbours | sum − n·min / distances to the median |
| 134 Gas Station | circular prefix balance | start after the lowest prefix |
| 2939-style equalising with adjacent transfers | sequential moves on a line | sum of |prefix balance| |

## Edge cases

- A total not divisible by `n` (−1).
- One machine holding everything in the middle (it gives to both sides, still one per move).
- Already balanced (0).
- A single machine.

## Related problems

- 979 Distribute Coins in Binary Tree, 134 Gas Station, 453 Minimum Moves to Equal Array Elements, 1094 Car
  Pooling.
