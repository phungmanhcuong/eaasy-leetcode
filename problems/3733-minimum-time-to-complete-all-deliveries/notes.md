## The task

Two drones must make `d[0]` and `d[1]` deliveries, one delivery per hour each. Drone `i` cannot deliver in hours that are multiples of `r[i]`
(recharging), and only one drone may deliver in any hour. Return the fewest hours to finish both.

## Background

**Binary search the time `T`.** In `T` hours:

- drone `i` has `T − T / r[i]` hours free;
- an hour is useless to both only if both are recharging: a multiple of `lcm(r[0], r[1])`.

`T` is enough when each drone has enough free hours and the two together have enough usable hours (they can share the hours where only one is free).

## Approaches

### 1. Binary search the time T; drone i can work in T - T / r_i of the hours, and the two drones together can use every hour except those when both are recharging (multiples of lcm(r1, r2)); T works if each drone has enough hours and together they have enough

**Complexity.** O(log answer).

<!-- code: search_hours -->

## The general form

*Scheduling two workers with blocked hours: binary search the time, count free hours per worker and together.*

- 3733 Minimum Time to Complete All Deliveries.
- 2513 Minimize the Maximum of Two Arrays.

## Edge cases

- Equal recharge intervals.

## Related problems

- 2513.
