## The task

Buses leave at given times, each with room for `capacity` people. Passengers arrive at given (distinct) times and board
the first bus that has room, earliest arrivals first. You want to arrive as late as possible and still catch a bus, at a
time when no other passenger arrives. Return that time.

## Background

**Simulate the boarding** with buses and passengers sorted.

**The best moment is on the last bus.** If it left with an empty seat, you could arrive right at its departure time. If it
was full, you must arrive before its last passenger (taking their seat). Either way, if that exact time is already some
passenger's arrival time, step back one minute at a time until it is free. Stepping back past a passenger also lets you
board ahead of them, so the reasoning still holds.

## Approaches

### 1. Sort buses and passengers and simulate who boards; on the last bus, you can arrive at its departure time if it has room, otherwise just before the last passenger who boarded it; then step back past any time already taken

**Complexity.** O(n log n + m log m).

<!-- code: simulate_boarding -->

## The general form

*"Latest moment that still works": simulate, find the critical spot, then step back past conflicts.*

- 2332 The Latest Time to Catch a Bus.
- 2187 Minimum Time to Complete Trips.

## Edge cases

- The last bus is empty.
- Several passengers arrive in the minutes just before.

## Related problems

- 2187.
