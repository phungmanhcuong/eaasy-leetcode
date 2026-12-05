## The task

A strange printer prints a solid rectangle of one colour, covering what was there; each colour can be used
only **once**. Can it produce the given grid?

## Background

**Each colour printed exactly one rectangle.** Since a colour is used once, its rectangle must cover every
cell where that colour shows: at least the smallest rectangle (bounding box) around them. Using exactly that
box is never worse.

**Other colours inside a box were printed later.** If colour `b` shows up inside colour `a`'s box, then `b`
covered `a` there, so `b` came after `a`. Collect all these "a before b" facts.

**Printable exactly when these facts do not contradict each other**, that is, when the "before" graph has
no cycle. A topological sort (repeatedly take a colour with nothing required before it) succeeds for every
colour exactly when there is no cycle.

**Size.** 60 colours, each box at most 60 × 60: about 216,000 cell visits.

**Related:** 664 (strange printer), 207 (course schedule: cycle detection).

## Approaches

### 1. Each colour was printed as its bounding rectangle; any other colour seen inside that rectangle was printed later; the grid is printable when this 'must come before' graph has no cycle

**Complexity.** O(colours · m · n + colours²).

<!-- code: rectangles_and_order -->

## The general form

*Work out an order from "this covers that" facts: build a graph and check it has no cycle.*

- 1591 Strange Printer II.
- 207 Course Schedule.
- 664 Strange Printer.

## Edge cases

- One colour.
- Two colours that each cover part of the other (impossible).

## Related problems

- 207, 664.
