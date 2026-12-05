## The task

Squares are dropped one at a time onto the x-axis; square `i` has its left edge at `left` and side length
`side`. A square falls until it lands on the axis or on top of an earlier square (touching only at a side does
not count as landing). After each drop, report the height of the tallest stack.

## Background

**What one drop needs.** A square covering `[left, left + side)` lands at height

```text
base = the maximum current height over that interval;       new top = base + side
```

and afterwards the whole interval has height `new top`. So the skyline supports two operations on an interval:
**query the maximum** and **set to a value** (which is at least the old maximum everywhere in the interval).

**O(n²): compare with every earlier square.** Remember each landed square's interval and top. A new square's
base is the highest top among earlier squares whose interval **overlaps** it. With n ≤ 1000 this is the
intended solution.

*Overlap of half-open intervals:* `[l₁, r₁)` and `[l₂, r₂)` overlap iff `l₁ < r₂` and `l₂ < r₁`. Strict
inequalities are what make "touching sides" not count.

**O(n log n): a segment tree.** Range-maximum query plus range assignment with lazy propagation.

- **Coordinate compression.** Coordinates reach 10⁸, but only 2n of them matter. Represent each square by the
  closed range of unit columns `[left, left + side − 1]` and compress those endpoints. Two squares overlap
  exactly when their closed ranges share a column, and the shared part's endpoints are among the compressed
  points, so nothing is lost; squares that merely touch (`[1, 2]` and `[3, 4]`) share no column.
- **Lazy assignment.** A node fully inside the update range stores the value and a pending tag for its
  children; the tag is pushed down before descending. Heights are positive, so 0 can mean "no tag".

Alternatives: an ordered map of intervals (splitting and merging pieces of the skyline), or a dynamic segment
tree without compression.

## Approaches

### 1. For each square, rest it on the highest earlier square that overlaps it

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question (n ≤ 1000).

<!-- code: compare_with_earlier_squares -->

### 2. Coordinate compression and a segment tree with range-maximum query and range assignment

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** `n` is large.

<!-- code: segment_tree -->

## The general form

*Interval updates and interval queries on a line with huge coordinates: compress, then a lazy segment tree.*

- 699 Falling Squares (max query, assign).
- 218 The Skyline Problem (offline: sweep line with a heap).
- 715 Range Module, 729-732 My Calendar I-III (interval bookkeeping; counts of overlaps).
- 307 Range Sum Query - Mutable (point update, range sum).
- 2158 Amount of New Area Painted Each Day.

## Edge cases

- Squares that touch only at their sides (no stacking).
- A wide square landing on a narrow tall one (it rests on the highest point only).
- A square bridging two stacks of different heights.
- Coordinates up to 10⁸ (compression).

## Related problems

- 218 The Skyline Problem, 715 Range Module, 732 My Calendar III, 307.
