## The task

Houses in a row have bags of metal (`M`), paper (`P`) and glass (`G`). Three trucks, one per kind, start at house 0 and
drive along the row (one at a time). Picking up a bag takes 1 minute; driving between houses takes the given times.
Return the total minutes.

## Background

**Pickup time is fixed:** one minute per bag, whichever truck takes it.

**Driving.** Each truck only needs to drive to the last house that has its kind. Prefix sums of the travel times give the
driving time to any house.

## Approaches

### 1. Picking up costs 1 minute per bag, whoever picks it; each of the three trucks only drives as far as the last house with its kind of garbage; add the pickups and the three drives

**Complexity.** O(total length).

<!-- code: last_house_per_type -->

## The general form

*Split a total into independent parts: fixed work, plus each worker's own route.*

- 2391 Minimum Amount of Time to Collect Garbage.
- 1094 Car Pooling.

## Edge cases

- A kind of garbage that never appears (its truck stays home).

## Related problems

- 1094.
