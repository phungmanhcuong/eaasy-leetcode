## The task

A car with `capacity` seats drives east only. Each trip `[passengers, from, to]` picks people up at `from`
and drops them at `to`. Decide whether all trips can be served without ever exceeding the capacity.

## Background

**The load is a sum of intervals: sweep it.** Each trip adds its passengers over the half-open interval
`[from, to)`: passengers leave at `to`, so their seats are free for people boarding there.

**Difference array.** Positions are small (≤ 1000). Record only the **changes**:

```text
change[from] += passengers;      change[to] −= passengers
```

The running sum of `change` is the load on each stretch of road; the answer is whether it ever exceeds the
capacity. O(n + D): each trip is two updates regardless of its length.

**Event sorting (when coordinates are large).** Make two events per trip, sort by position, and sweep. On
ties, process **leaving before boarding**; sorting the pairs `(position, ±passengers)` does this
automatically because negative changes sort first.

**Min-heap variant.** Sort trips by start and keep a heap of active trips ordered by end; pop the finished
ones before adding a new trip (the meeting-rooms technique, 253).

**The difference-array trick** (range update in O(1), read by prefix sum) is the standard tool for "add `v`
to every position of `[l, r)`" with all updates before all queries: 1109 (flight bookings), 370 (range
addition), 2381 (shifting letters), 995 (bit flips), 2251 with sorting.

## Approaches

### 1. Difference array over the stops: add passengers where they board, subtract where they leave, scan the running load

**Complexity.** O(n + D) time, O(D) space for positions up to `D`.

**Choose it when** asked this question.

<!-- code: difference_array -->

### 2. Sort the boarding and leaving events by position (leaving first on ties) and sweep

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** positions are large or not integers.

<!-- code: sorted_events -->

## The general form

*Maximum overlap of weighted intervals: +w at the start, −w at the end, prefix sum.*

- 1094 Car Pooling.
- 1109 Corporate Flight Bookings, 370 Range Addition.
- 253 Meeting Rooms II (unit weights).
- 732 My Calendar III (dynamic events).
- 2406 Divide Intervals Into Minimum Number of Groups.

## Edge cases

- A trip ending exactly where another starts (no conflict).
- Trips not sorted by start.
- A single trip larger than the capacity.
- Nested trips.

## Related problems

- 1109, 253 Meeting Rooms II, 370, 732.
