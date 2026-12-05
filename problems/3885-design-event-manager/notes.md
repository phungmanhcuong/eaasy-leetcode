## The task

Manage events with priorities: change an active event's priority, or remove and return the active event with the highest priority (smallest id on a
tie), or −1 if none is left.

## Background

**One heap, lazy removal.** A map holds each active event's current priority. Every change pushes a new `(priority, id)` entry. Old entries stay in
the heap; a poll pops entries until one matches the map, and that event is removed.

## Approaches

### 1. Keep each active event's current priority in a map and push (priority, id) into one max-heap on every change; a poll pops entries until one matches the map, then removes that event

**Complexity.** O(log n) per call, amortised.

<!-- code: lazy_heap -->

## The general form

*A priority queue with changing keys: push new entries and skip stale ones when popping.*

- 3885 Design Event Manager.
- 3815 Design Auction System.

## Edge cases

- Polling when nothing is active (−1).
- Equal priorities (smallest id first).

## Related problems

- 3815, 3408.
