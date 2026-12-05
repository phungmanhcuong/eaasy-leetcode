## The task

You climb a ladder from the floor (height 0) using rungs at the given heights; one step can climb at most `dist`.
Return the fewest rungs to add.

## Background

**Each gap is separate.** A gap of `g` needs `ceil(g / dist) − 1` extra rungs, which equals `(g − 1) / dist`
(rounded down).

## Approaches

### 1. For each gap between rungs (starting from the floor at 0), add (gap - 1) / dist new rungs

**Complexity.** O(n).

<!-- code: gap_division -->

## The general form

*Fill gaps so no step is too long: `(gap − 1) / step` per gap.*

- 1936 Add Minimum Number of Rungs.
- 1785 Minimum Elements to Add to Form a Given Sum.

## Edge cases

- A gap of exactly `dist` (no rung needed).

## Related problems

- 1785.
