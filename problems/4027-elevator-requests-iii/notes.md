## The task

The elevator starts at floor `start` and each second moves up, moves down, or stays. A request `[arrival, floor]` is done the first time the elevator is
on that floor at or after `arrival`. Return the earliest time all requests are done.

## Background

**Earlier is always better.** Being somewhere earlier is never worse, because the elevator can just wait. So, for a fixed order of requests, go
straight to the next floor and wait there if the request has not arrived yet.

**Try all orders with a bitmask.** With at most 16 requests, keep `earliest[mask][last]` = the earliest time the requests in `mask` are done, standing
on `last`'s floor. Passing a floor on the way can also finish a request, but the order "that one first" already gives the same time, so nothing is
missed.

## Approaches

### 1. With at most 16 requests, try orders with a bitmask DP: earliest[mask][last] = the earliest time all requests in mask are done, standing at the last one's floor; going to the next request takes the floor distance, and if it has not arrived yet the elevator waits

**Complexity.** O(2^r · r²).

<!-- code: order_by_bitmask -->

## The general form

*Best order to visit at most ~16 places with time rules: bitmask DP over (visited set, last place).*

- 4027 Elevator Requests III.
- 847 Shortest Path Visiting All Nodes.

## Edge cases

- A request at the start floor that has already arrived (time 0).
- A request that arrives long after the others.

## Related problems

- 4023, 847.
