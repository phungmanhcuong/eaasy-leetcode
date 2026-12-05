## The task

Packages on a conveyor belt must be shipped **in the given order** within `days` days; each day the ship
takes a prefix of the remaining packages whose total weight does not exceed its capacity. Return the smallest
capacity that works.

## Background

**Binary search on the answer.** Two facts make it applicable:

1. **Monotonicity:** if capacity `C` suffices, every larger capacity suffices.
2. **A cheap feasibility test:** for a fixed `C`, load greedily: keep adding packages until the next one does
   not fit, then start a new day. Greedy uses the fewest days possible for that capacity (delaying a split
   never helps), in O(n).

So search the smallest `C` with `daysNeeded(C) ≤ days`.

**Bounds.**

```text
low  = max(weights)        any smaller ship cannot carry the heaviest package
high = sum(weights)        everything in one day
```

Starting `low` at `max(weights)` also guarantees the greedy check never meets a package that fits on no day.

**Loop form (smallest feasible value).**

```text
while lo < hi:  mid = (lo + hi) // 2
                if feasible(mid): hi = mid   else: lo = mid + 1
```

**The family "minimise the maximum load of contiguous groups"** is the same problem under other names: 410
(split array largest sum), 875 (Koko eating bananas), 1482, 1283, 2064, 1231 (maximise the minimum, the
mirrored search).

## Approaches

### 1. Binary search the capacity; a capacity is feasible if loading greedily in order needs at most the given number of days

**Complexity.** O(n log(sum of weights)) time, O(1) space.

<!-- code: binary_search_capacity -->

## The general form

See the table in [problem 875](../0875-koko-eating-bananas/README.md): search the smallest parameter for
which a monotone check passes.

- 1011 Capacity To Ship Packages Within D Days.
- 410 Split Array Largest Sum (identical with "subarrays" for "days").
- 875 Koko Eating Bananas, 1283 Find the Smallest Divisor Given a Threshold.
- 1482 Minimum Number of Days to Make m Bouquets.
- 2064 Minimized Maximum of Products Distributed to Any Store.

## Edge cases

- `days = 1` (the total).
- `days ≥ n` (the heaviest package).
- One package.
- A single very heavy package among light ones.

## Related problems

- 410 Split Array Largest Sum, 875 Koko Eating Bananas, 1482.
