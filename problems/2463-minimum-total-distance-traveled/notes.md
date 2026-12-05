## The task

Robots and factories sit on a line. Each factory can repair a limited number of robots. Send every robot to some factory so
the total distance walked is as small as possible. (A solution always exists.)

## Background

**Sort both.** In a best plan, robots never cross each other's paths: if two robots swapped factories, the total would not
get smaller. So, in sorted order, each factory repairs a **consecutive group** of robots.

**DP over factories.** `best[i]` = the least distance to repair the first `i` robots using the factories seen so far. For a
new factory, try every group size `t` up to its limit: the last `t` robots go there. Adding up the walking distance as the
group grows keeps each step O(1).

## Approaches

### 1. Sort both; in a best plan, each factory fixes a consecutive group of robots; best[j][i] = least distance to fix the first i robots with the first j factories, trying every group size up to the factory's limit

**Complexity.** O(m · n · limit).

<!-- code: dp_over_factories -->

## The general form

*Match two sorted lists with capacities: matches do not cross, so DP over consecutive groups.*

- 2463 Minimum Total Distance Traveled.
- 2037 Minimum Number of Moves to Seat Everyone.

## Edge cases

- A factory far away.
- Factories with limit 0.

## Related problems

- 2037.
