## The task

A calendar in which an event `[start, end)` may be added as long as it does not cause a **triple booking**
(three events sharing some moment). `book` returns whether the event was added.

## Background

[Problem 729](../0729-my-calendar-i/README.md) with one more level allowed.

**Idea 1: remember where two events already overlap.** Keep two collections:

- `bookings`: all accepted events;
- `doubles`: the regions already covered twice (intersections of pairs of events).

A new event is rejected iff it overlaps a region in `doubles` (that would be the third layer). Otherwise it is
accepted, and its intersection with every existing booking is added to `doubles`:

```text
intersection of [s₁, e₁) and [s₂, e₂) = [max(s₁, s₂), min(e₁, e₂))        (non-empty iff they overlap)
```

Regions in `doubles` never overlap each other (that would have been a triple booking), so nothing needs
merging. The order of the two steps matters: **check first, then record**, so that a rejected event leaves no
trace.

**Idea 2: sweep line over a difference map.** Record `+1` at each start and `−1` at each end in an ordered
map. The number of simultaneous events at any time is the running sum of the changes in time order. To book:
add the two changes tentatively, sweep, and if the running sum ever reaches 3, **undo** the two changes and
reject. This generalises directly to "at most k overlapping events" and to problem 732 (report the maximum).

Why `+1` at the start and `−1` at the end work for half-open intervals: an event ending at `t` and another
starting at `t` produce `−1 + 1 = 0` at the same key, so touching events never stack.

**Cost.** Both are O(n) per booking, O(n²) in total for n ≤ 1000. A segment tree with lazy propagation
(range add, range max) brings a booking to O(log C).

## Approaches

### 1. Two lists: all bookings, and the regions that are already double-booked

**Complexity.** O(n) per booking.

**Choose it when** asked this question.

<!-- code: bookings_and_overlaps -->

### 2. Ordered map of +1 / -1 changes; add the booking, sweep, and undo it if the count reaches 3

**Complexity.** O(n) per booking (O(n log n) in Python for sorting the keys).

**Choose it when** the limit may change from 2 to k.

<!-- code: sweep_line_counts -->

## The general form

See the table in [problem 729](../0729-my-calendar-i/README.md).

*Counting overlapping intervals with a difference map:*

- 731 My Calendar II (limit 2), 732 My Calendar III (maximum).
- 253 Meeting Rooms II, 1094 Car Pooling (capacity check).
- 1109 Corporate Flight Bookings, 370 Range Addition (difference array).
- 2406 Divide Intervals Into Minimum Number of Groups.

## Edge cases

- Events that touch (never counted as overlapping).
- The same event three times.
- A rejected event must not affect later bookings.
- A long event crossing several double-booked regions.

## Related problems

- 729 My Calendar I, 732 My Calendar III, 253 Meeting Rooms II, 1094 Car Pooling.
