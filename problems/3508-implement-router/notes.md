## The task

Build a router that holds at most `memoryLimit` packets `(source, destination, timestamp)`:

- `addPacket`: refuse an exact duplicate of a packet still inside; if full, drop the oldest first.
- `forwardPacket`: send out the oldest packet (or return an empty list).
- `getCount`: count packets inside with a given destination and a timestamp in `[startTime, endTime]`.

Packets arrive with timestamps that never go down.

## Background

**A queue for the order, a set for duplicates.**

**Counting fast.** Keep, per destination, the timestamps in arrival order. They are already sorted. Packets leave in arrival order too, so the
ones that left are always at the front of that list: just count them. A count is then two binary searches past that point.

## Approaches

### 1. A queue holds the packets in arrival order and a set catches duplicates; for counting, each destination keeps its timestamps in arrival order (already sorted), with a pointer past the ones that left, so a count is two binary searches

**Complexity.** O(log n) per call.

<!-- code: queue_and_lists -->

## The general form

*FIFO plus range counts: append-only sorted lists with a "removed so far" pointer.*

- 3508 Implement Router.
- 933 Number of Recent Calls.

## Edge cases

- A duplicate of a packet that already left (allowed).
- Forwarding when empty.

## Related problems

- 933.
