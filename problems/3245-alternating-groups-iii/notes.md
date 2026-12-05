## The task

Tiles form a circle. Queries either repaint one tile, or ask how many alternating groups of a given size there are (a group is `size`
neighbouring tiles where every two neighbours differ).

## Background

**Breaks split the circle into runs.** Call position `i` a *break* if tile `i` and tile `i + 1` have the same colour. Between two neighbouring
breaks, the tiles alternate: that is a run. A run of `L` tiles contains `L − size + 1` groups of the given size (if `L ≥ size`).

**Answer a question fast.** We need, over all runs with `L ≥ size`, the sum of `L − size + 1`. That is (total length of those runs) −
(size − 1) × (how many there are). Two Fenwick trees indexed by run length give both numbers.

**Repainting a tile** can only change the two breaks next to it. Adding a break splits one run into two; removing a break joins two runs into
one. A sorted set of breaks finds the neighbouring breaks.

**No breaks at all** means the whole circle alternates, so every one of the `n` starting tiles gives a group.

## Approaches

### 1. Mark the 'breaks' (two neighbours with the same colour); the circle splits into alternating runs between breaks, and a run of length L holds L - size + 1 groups; keep the breaks in a sorted set and the run lengths in two Fenwick trees (how many runs, and their total length) so each question and each repaint is fast

**Complexity.** O((n + q) log n).

<!-- code: break_points -->

## The general form

*Count windows inside runs, with updates: keep the run boundaries in a sorted set and the run lengths in Fenwick trees.*

- 3245 Alternating Groups III.
- 3208 Alternating Groups II.

## Edge cases

- No breaks (every start counts).
- Only one break (one run of all `n` tiles).

## Related problems

- 3208.
