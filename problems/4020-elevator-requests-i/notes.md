## The task

An elevator starts at floor 0 and serves requests in order, moving one floor per second. Return the total time.

## Background

**Add the distances.** The time is the sum of `|next floor − current floor|` over the requests.

## Approaches

### 1. Start at floor 0 and add the distance to each requested floor in order

**Complexity.** O(r).

<!-- code: add_distances -->

## The general form

*Following a route: add up the step lengths.*

- 4020 Elevator Requests I.
- 1266 Minimum Time Visiting All Points.

## Edge cases

- A request for the current floor (0 seconds).

## Related problems

- 1266.
