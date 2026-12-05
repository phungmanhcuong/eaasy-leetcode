## The task

Painted segments `[start, end)` each have a colour number (all different). Where segments overlap, the colours mix
and the mix is described by the **sum** of the colours. Describe the painting as a list of segments
`[left, right, sum]` without gaps in the painted parts (any order).

## Background

**A sweep line.** Add the colour at each start and subtract it at each end. Sorting the change points and keeping a
running sum gives the mix between every two neighbouring points.

**A subtle point.** Two neighbouring stretches can have the **same sum but a different mix** (for example, colours 5 and 7
on one stretch and colours 1 and 11 on the next: both sum to 12). They must stay separate. Using every start and end as a
boundary handles that automatically.

**Unpainted stretches** (sum 0) are left out.

## Approaches

### 1. Record +colour at each start and -colour at each end (a sorted map of change points); sweep, and between two change points with a non-zero total output a segment

**Complexity.** O(n log n).

<!-- code: sweep_changes -->

## The general form

*Overlapping intervals with values: +value at the start, −value at the end, sweep the sorted points.*

- 1943 Describe the Painting.
- 1854 Maximum Population Year.
- 253 Meeting Rooms II.

## Edge cases

- Equal sums on both sides of a boundary (still two segments).
- Gaps between painted parts.

## Related problems

- 1854, 253.
