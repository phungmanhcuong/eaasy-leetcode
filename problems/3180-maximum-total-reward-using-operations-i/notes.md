## The task

Start with total 0. You may take reward `v` only if it is bigger than your current total; then the total grows by `v`. Each reward can be
taken once. Return the largest possible total.

## Background

**Take rewards in increasing order.** Any valid set of rewards can be taken from small to large (each one is bigger than everything taken
before). Equal values can never both be taken.

**Track reachable totals.** For each value `v`, every reachable total `t < v` can grow to `t + v`. The final total is always below
`2 · max`, so a table of that size is enough.

## Approaches

### 1. Take rewards in increasing order; a reward v can be added only when the total so far is below v; keep the set of reachable totals and, for each v, add v to every reachable total smaller than v

**Complexity.** O(n · max).

<!-- code: reachable_totals -->

## The general form

*"Which totals can be reached?": a subset-sum table (a bitset makes it faster).*

- 3180 Maximum Total Reward Using Operations I.
- 3181 Maximum Total Reward Using Operations II.

## Edge cases

- All rewards equal (just one of them).

## Related problems

- 3181.
