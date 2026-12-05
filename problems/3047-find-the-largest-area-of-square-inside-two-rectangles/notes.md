## The task

You are given `n` rectangles (bottom-left and top-right corners). Find the largest square that fits inside the overlap of at least two of
them. Return its area.

## Background

**Overlap of two rectangles.** Its width is (smaller right edge) − (larger left edge), and its height works the same way. If either is
negative or zero, they do not overlap. The biggest square inside has side `min(width, height)`.

**Try every pair** (at most 1000 rectangles). Overlapping more than two rectangles never helps, since that region is inside a two-way
overlap.

## Approaches

### 1. For every pair of rectangles, work out their overlap; a square inside it has side min(width, height); keep the biggest

**Complexity.** O(n²).

<!-- code: pair_overlaps -->

## The general form

*Overlap of two rectangles: min of the right/top edges minus max of the left/bottom edges.*

- 3047 Find the Largest Area of Square Inside Two Rectangles.
- 223 Rectangle Area.

## Edge cases

- No two rectangles overlap (0).

## Related problems

- 223.
