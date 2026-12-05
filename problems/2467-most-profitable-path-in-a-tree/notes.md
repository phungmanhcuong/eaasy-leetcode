## The task

A tree rooted at 0 has a gate at each node with a price (negative) or a reward (positive). Alice walks from node 0 down to
some leaf; Bob walks from node `bob` up to 0, both one step per second. At a gate, whoever arrives first pays or collects
the full amount; if they arrive together, they split it. Return Alice's best possible total.

## Background

**Bob's route is fixed.** He walks straight up the tree to the root. Record the second at which he reaches each node on
that route.

**Alice's arrival time is her depth.** At each node she gets the full amount if she is earlier than Bob, half if they
arrive together, and nothing if Bob was there first. Add these up along every root-to-leaf path and keep the best at a
leaf.

## Approaches

### 1. Bob's route to the root is fixed: record when he reaches each node on it; then walk Alice from the root, taking the full amount where she arrives first, half where they arrive together, nothing where Bob was earlier; keep the best total at a leaf

**Complexity.** O(n).

<!-- code: bob_times_then_alice_dfs -->

## The general form

*Two walkers where one path is fixed: record its timings, then search for the other.*

- 2467 Most Profitable Path in a Tree.
- 2246 Longest Path With Different Adjacent Characters.

## Edge cases

- They meet at the same node (split the amount).
- All amounts negative.

## Related problems

- 2246.
