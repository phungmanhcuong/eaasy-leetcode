## The task

Seats are numbered `0 … n − 1` (n up to 10⁹). `seat()` places a student in the seat that **maximises the
distance to the closest person**, choosing the lowest-numbered seat on ties (an empty room gives seat 0), and
returns the seat number. `leave(p)` frees seat `p`.

## Background

The repeated, online version of [problem 849](../0849-maximize-distance-to-closest-person/README.md): the best
seat is determined by the **gaps** between occupied seats.

**Candidates for the new seat.** With occupied seats `s₁ < s₂ < … < s_m`:

| Gap | Best seat in it | Distance |
|---|---|---|
| before `s₁` | seat 0 | `s₁` |
| between `s_i` and `s_{i+1}` | `s_i + (s_{i+1} − s_i) / 2` (rounded down) | `(s_{i+1} − s_i) / 2` |
| after `s_m` | seat `n − 1` | `n − 1 − s_m` |

The **end gaps count in full**, inner gaps by half. Scanning the candidates from left to right and replacing
the best only on a **strictly** larger distance implements "lowest seat number on ties" (rounding the midpoint
down does the same inside a gap).

**Data structure.** `n` is huge but at most 10⁴ calls are made, so only the **occupied seats** are stored, in
sorted order: a balanced set in Java, a sorted list with `bisect.insort` in Python. `seat()` scans all gaps:
O(m); `leave()` removes one seat. With 10⁴ calls this is at most ~5 · 10⁷ elementary steps in the worst case,
typically far fewer.

**O(log n) per operation.** Keep the gaps themselves in a max-heap or ordered set, keyed by (distance, −start),
with maps from each seat to its neighbouring gaps; `seat` pops the best gap and pushes its two halves; `leave`
merges the two gaps around the freed seat. More bookkeeping (lazy deletion from the heap), the same decision
rule.

## Approaches

### 1. Keep the occupied seats sorted; to seat someone, scan the gaps (the two ends count in full, inner gaps by half)

**Complexity.** O(m) per `seat` for `m` occupied seats; `leave` O(log m) in Java, O(m) in Python.

<!-- code: sorted_seats_scan -->

## The general form

*Maintain a sorted set of occupied positions and reason about the gaps:*

- 855 Exam Room (largest gap, with end rules).
- 849 Maximize Distance to Closest Person (one query).
- 729 My Calendar I, 715 Range Module (intervals instead of points).
- 352 Data Stream as Disjoint Intervals.
- 1845 Seat Reservation Manager (smallest free seat: a heap).

## Edge cases

- The first student (seat 0); a room with one seat.
- The left end free again after `leave(0)`.
- Ties between an inner gap and an end gap (the lower seat number).
- `n` = 10⁹ (no array of seats).

## Related problems

- 849 Maximize Distance to Closest Person, 729 My Calendar I, 1845 Seat Reservation Manager.
