## The task

You take trains one after another; train `i` covers `dist[i]` km. Every train leaves only on a whole hour, so you
may have to wait. All trains go at the same whole-number speed. Return the smallest speed that gets you there
within `hour` hours, or −1.

## Background

**Check one speed.** Each train except the last takes `dist / speed` hours, rounded **up** (the waiting); the
last one is not rounded. Compare the total with `hour`.

**Faster trains are never late if slower ones are on time**, so binary search the speed. The problem promises the
answer is at most 10⁷.

**Floating point:** `hour` has at most two decimals; a tiny tolerance avoids rounding trouble.

## Approaches

### 1. Binary search the speed; every train but the last leaves on a whole hour, so round its time up; check the total fits in `hour`

**Complexity.** O(n · log 10⁷).

<!-- code: search_speed -->

## The general form

See [problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md): binary search on the answer.

- 1870 Minimum Speed to Arrive on Time.
- 875 Koko Eating Bananas.

## Edge cases

- Too many trains for the time (−1: each needs at least one hour but the last).

## Related problems

- 875, 1011.
