## The task

Every `book(start, end)` adds the event `[start, end)` (never rejected) and returns the **maximum number of
events that overlap at any moment** so far.

## Background

**Maximum overlap = the peak of a running count.** Put `+1` at each start and `−1` at each end; walking the
time line in order and accumulating gives the number of active events at every moment; its maximum is the
answer (problem 253, meeting rooms, asked online).

**Sweep line with an ordered map.** Keep the changes in a map sorted by time; after each booking, sweep all
keys. O(n) per booking (plus sorting in Python), O(n²) in total: fine for 400 calls. Half-open intervals need
no special care: an end and a start at the same time cancel in the same key.

**A segment tree with range add and global maximum.** The operation "add 1 to every moment in
`[start, end)`, then report the maximum over everything" is a textbook lazy segment tree. Two adaptations:

- **Dynamic nodes.** Coordinates go up to 10⁹: allocate nodes only when a booking reaches them (a hash map
  keyed by node id, or node objects with child pointers). Each booking touches O(log C) nodes.
- **Lazy tags that are never pushed down.** For "range add / global max" a node can simply remember how much
  was added to its whole range:

```text
best[node] = added[node] + max(best[left child], best[right child])
```

  A fully covered node increments both numbers and stops; ancestors recompute from their children. Since only
  the root is ever queried, no push-down is needed.

**Discretisation alternative.** If all bookings were known in advance, compressing the coordinates would allow
a plain array-based tree; online, the dynamic tree avoids that.

## Approaches

### 1. Ordered map of +1 / -1 changes; after each booking sweep for the maximum running count

**Complexity.** O(n log n) per booking, because the points are sorted again each time.

**Choose it when** asked this question.

<!-- code: sweep_line_counts -->

### 2. Segment tree over [0, 10^9] created on demand: add 1 on a range, read the global maximum

**Complexity.** O(log C) per booking, O(n log C) nodes.

**Choose it when** there are many bookings.

<!-- code: dynamic_segment_tree -->

## The general form

See the difference-map list in [problem 731](../0731-my-calendar-ii/README.md).

*Range add + maximum on a huge coordinate range: dynamic or compressed lazy segment tree.*

- 732 My Calendar III.
- 699 Falling Squares (range assign + range max).
- 253 Meeting Rooms II (offline: sort the endpoints).
- 2251 Number of Flowers in Full Bloom (offline: two sorted arrays and binary search).
- 218 The Skyline Problem.

## Edge cases

- Events that touch (no overlap).
- Identical events (they stack).
- Nested events.
- Coordinates at 0 and 10⁹.

## Related problems

- 731 My Calendar II, 253 Meeting Rooms II, 699 Falling Squares, 1094 Car Pooling.
