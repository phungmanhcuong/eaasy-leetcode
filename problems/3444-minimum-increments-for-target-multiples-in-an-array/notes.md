## The task

You may add 1 to any number, as often as you like. Make sure every number in `target` (at most 4) divides at least one number in `nums`. Return
the fewest additions.

## Background

**One number can cover several targets.** It then has to be a multiple of their lcm. The cheapest way is to raise it to the next multiple of that
lcm: `(lcm − x mod lcm) mod lcm` additions.

**Bitmask DP.** There are at most 16 sets of targets. Go through the numbers; `best[mask]` is the least cost so far to cover the targets in
`mask`. Each number either covers nothing or covers some set `sub`.

## Approaches

### 1. There are at most 4 targets; for each number and each set of targets, the cost to make the number a multiple of all of them is the step up to the next multiple of their lcm; a DP over the numbers keeps the least cost for every set of targets already covered

**Complexity.** O(n · 4^t) as written (t ≤ 4).

<!-- code: subset_lcm_dp -->

## The general form

*Cover a few requirements with items, each item covering a set: bitmask DP over the covered set.*

- 3444 Minimum Increments for Target Multiples in an Array.
- 1125 Smallest Sufficient Team.

## Edge cases

- Already covered (0).
- One number must cover every target.

## Related problems

- 1125.
