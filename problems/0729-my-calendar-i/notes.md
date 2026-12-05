## The task

Implement a calendar. `book(start, end)` adds the half-open event `[start, end)` and returns true if it does
not overlap any existing event (a double booking); otherwise it returns false and adds nothing.

## Background

**The overlap test.** Two half-open intervals `[s₁, e₁)` and `[s₂, e₂)` overlap exactly when each starts before
the other ends:

```text
s₁ < e₂  and  s₂ < e₁
```

Derive it from the negation: they are disjoint iff one ends at or before the other starts
(`e₁ ≤ s₂` or `e₂ ≤ s₁`). Touching events (`[10, 20)` and `[20, 30)`) are disjoint: half-open intervals make
this natural.

**O(n) per booking.** Compare the new event with every stored one. With at most 1000 calls this is 10⁶
comparisons: the expected solution.

**O(log n) with an ordered structure.** The stored events are pairwise disjoint, so sorted by start they are
also sorted by end. A new event can only collide with its **two neighbours** in that order:

- the event that starts last at or before the new start (it overlaps if its end is after the new start);
- the event that starts first at or after the new start (it overlaps if its start is before the new end).

A balanced tree (`TreeMap` with `floorEntry` / `ceilingKey`) finds both in O(log n) and inserts in O(log n).
In Python, `bisect` finds the position in O(log n); inserting into a list is O(n) (a `SortedList` from the
`sortedcontainers` package would make it logarithmic).

**The family.** Calendar I rejects any overlap; II (731) allows double but not triple bookings; III (732)
reports the maximum overlap: the last two are natural sweep-line / segment-tree problems.

## Approaches

### 1. Keep all bookings in a list; a new one is rejected if it overlaps any of them

**Complexity.** O(n) per booking.

**Choose it when** asked this question.

<!-- code: linear_scan -->

### 2. Keep bookings sorted by start; only the neighbours before and after can overlap

**Complexity.** O(log n) per booking with a balanced tree.

**Choose it when** there are many bookings.

<!-- code: sorted_starts -->

## The general form

See [problem 715](../0715-range-module/README.md): a set of disjoint intervals under updates.

| Problem | Rule |
|---|---|
| 729 My Calendar I | reject any overlap |
| 731 My Calendar II | reject a triple overlap |
| 732 My Calendar III | report the maximum overlap |
| 252 Meeting Rooms | are given intervals pairwise disjoint (sort, compare neighbours) |
| 253 Meeting Rooms II | maximum overlap of a static set |
| 57 Insert Interval | merge instead of rejecting |

## Edge cases

- Events that touch at an endpoint (allowed).
- An event inside an existing one, or containing one.
- A rejected event must not be stored.
- Booking in decreasing time order.

## Related problems

- 731 My Calendar II, 732 My Calendar III, 252 Meeting Rooms, 715 Range Module.
