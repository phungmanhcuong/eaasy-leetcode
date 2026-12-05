## The task

A car starts at position 0 with `startFuel` litres and uses one litre per mile. Stations (sorted by position)
each hold some fuel, all of which is taken when stopping. The tank is unlimited. Return the minimum number of
stops needed to reach `target`, or −1.

## Background

**Postpone the decision: greedy with regret.** While driving there is no way to know which stations will be
needed. So do not decide when passing a station: just **remember its fuel**. When the car would run dry before
the next point of interest, *go back in time* and declare that it stopped at the **largest** station passed so
far. Repeat until the car can move on.

```text
reach = startFuel                                   farthest reachable position
while reach < target:
    add to a max-heap the fuel of every station with position ≤ reach
    if the heap is empty: return −1
    reach += pop the largest;  stops += 1
```

**Why this is optimal.** Every stop must be at a station already within reach, and among those the largest
adds the most range, which can only help with all later decisions; a stop is taken only when unavoidable.
Formally, an exchange argument: any solution with `s` stops can be transformed to use the `s` largest
reachable stations in this order without losing feasibility.

A max-heap gives "the largest passed so far": O(n log n).

**The DP view.** Let `far[j]` be the farthest position reachable with exactly `j` stops. Process the stations
in order; station `i` can extend a plan with `j` stops if `far[j] ≥ position[i]`:

```text
far[j + 1] = max(far[j + 1], far[j] + fuel[i])          for j from i down to 0
```

The answer is the smallest `j` with `far[j] ≥ target`. O(n²): fine for n = 500, and the direct statement of
"fewest items to reach a threshold": a knapsack over the count of items.

**Family (retroactive greedy with a heap):** 630 (drop the longest course), 1642 (ladders for the largest
climbs), 2599, 1167; and 45 Jump Game II is this problem with every station giving a fixed range.

## Approaches

### 1. Drive on; whenever the tank cannot reach the next point, refuel retroactively at the largest station passed

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: max_heap_of_passed_stations -->

### 2. DP: the farthest position reachable with exactly j refuelling stops

**Complexity.** O(n²) time, O(n) space.

**Choose it when** the greedy needs to be justified or checked.

<!-- code: dp_farthest_with_stops -->

## The general form

See the table in [problem 630](../0630-course-schedule-iii/README.md): greedy with a heap of past choices.

- 871 Minimum Number of Refueling Stops (take the largest passed station when stuck).
- 45 Jump Game II (extend the reach in rounds).
- 1642 Furthest Building You Can Reach.
- 630 Course Schedule III.
- 134 Gas Station (a circular feasibility question).

## Edge cases

- Enough fuel from the start (0), including no stations.
- The first station already out of reach.
- All stations reachable but the total fuel insufficient.
- A large station that becomes reachable only after a small stop.

## Related problems

- 45 Jump Game II, 1642 Furthest Building You Can Reach, 630, 134 Gas Station.
