## The task

The elevator starts at floor `start` and moves one floor per second. Each request (a distinct floor) adds the time until the elevator first reaches its
floor. Return the smallest total.

## Background

**The served floors form an interval.** Whenever the elevator reaches a new floor it has passed everything between, so the served floors always form
one interval around the start, and the elevator stands at one of its two ends.

**Cost of moving.** Moving `d` floors adds `d` to the waiting time of every request not served yet. So the cost of a move is `d × (requests still
waiting)`.

**Interval DP.** Put the start among the sorted floors. For each interval containing the start and each end, keep the cheapest cost to finish. From
there, extend the interval by one floor to the left or to the right. Work from the full range back to the single start point, keeping only one
interval length in memory at a time.

## Approaches

### 1. The floors served so far always form an interval around the start, and the elevator stands at one end of it; moving d floors adds d times the number of requests still waiting; DP over intervals, from the full range back to the start, tells the cheapest way to finish from each end

**Complexity.** O(m²) for `m` requests.

<!-- code: grow_visited_interval -->

## The general form

*Visiting points on a line with a cost on waiting time: interval DP with "which end am I at".*

- 4023 Elevator Requests II.
- 1000 Minimum Cost to Merge Stones.

## Edge cases

- A request at the start floor (0 for it).
- All requests on one side.

## Related problems

- 4020, 4027.
