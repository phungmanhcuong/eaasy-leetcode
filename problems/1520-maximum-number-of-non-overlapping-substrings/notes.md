## The task

Choose as many non-overlapping substrings as possible, where each chosen substring must contain **every copy**
of each letter it contains. Among the choices with the most substrings, take the one with the smallest total
length (it is unique). Return the substrings in any order.

## Background

**A candidate piece for each letter.** Start from the first and last copy of letter `c`. Inside that range,
other letters may appear; their copies must be included too, so stretch the end to cover them, and keep
going. If some letter inside has a copy **before** the start, this piece would have to reach further left;
that larger piece is already the candidate of an earlier letter, so skip this one.

**Pieces never partly overlap.** Two valid pieces are either separate, or one lies fully inside the other.
That makes the choice simple.

**Greedy by earliest end.** As in interval scheduling ([problem 435](../0435-non-overlapping-intervals/README.md)),
taking the piece that ends first, then the next one that starts after it, gives the most pieces. Since a
nested piece always ends no later than the piece around it, this greedy also prefers the smaller pieces,
which gives the smallest total length.

There are at most 26 candidate pieces, one per letter.

## Approaches

### 1. For each letter build the smallest substring that contains every copy of every letter inside it; keep the valid ones and pick them greedily by earliest end

**Complexity.** O(26 · n) time, O(26) space.

<!-- code: letter_intervals_greedy -->

## The general form

*Most non-overlapping intervals: sort by end, take each one that fits.*

- 1520 Maximum Number of Non-Overlapping Substrings.
- 763 Partition Labels (the same "every copy inside" rule).
- 435 Non-overlapping Intervals.

## Edge cases

- One letter.
- All letters linked into one piece.
- A small piece nested inside a big one (take the small one).

## Related problems

- 763, 435.
