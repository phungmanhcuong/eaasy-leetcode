## The task

On a number line starting at 0, queries either place an obstacle at `x`, or ask: can a block of length `sz` be placed somewhere in
`[0, x]` without any obstacle inside it (touching an obstacle is fine)?

## Background

**What a question needs.** The biggest free gap between neighbouring obstacles up to `x`, and also the free space from the last obstacle
up to `x`. A block fits if either is at least `sz`.

**Adding obstacles splits gaps; removing them merges gaps.** Merging is easier, so answer the queries **backwards**: start with all
obstacles in place and remove them one at a time.

**Storing gaps.** At each obstacle, store the free space just before it. A segment tree gives the largest stored value among positions up
to `x`. Removing obstacle `x` sets its value to 0 and gives the next obstacle the merged gap.

## Approaches

### 1. Answer the queries backwards, so obstacles are removed instead of added; store at each obstacle the free space just before it, keep a segment tree for the largest such space up to x, and add the space between the last obstacle and x

**Complexity.** O(q log X).

<!-- code: reverse_segment_tree -->

## The general form

*Adds that split things are hard; removals that merge are easy: process the queries in reverse.*

- 3161 Block Placement Queries.
- 2382 Maximum Segment Sum After Removals.

## Edge cases

- A question before any obstacle (the space is just `x`).

## Related problems

- 2382.
