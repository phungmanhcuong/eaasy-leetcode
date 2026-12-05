## The task

Build a ride system: riders and drivers join over time; a match pairs the earliest waiting driver with the earliest waiting rider (or returns
`[-1, -1]`); a waiting rider can cancel.

## Background

**Two queues.** Riders and drivers each wait in arrival order. A set holds the riders still waiting. Cancelling only removes the rider from the set;
the queue entry is skipped when it reaches the front.

## Approaches

### 1. Keep riders and drivers in two queues in arrival order; a cancelled rider is marked and skipped when it reaches the front

**Complexity.** O(1) amortised per call.

<!-- code: two_queues -->

## The general form

*First-come-first-served with cancellations: a queue plus lazy removal.*

- 3829 Design Ride Sharing System.
- 933 Number of Recent Calls.

## Edge cases

- Cancelling a rider who was already matched (no effect).
- A driver with no rider waiting (stays in the queue).

## Related problems

- 3815.
