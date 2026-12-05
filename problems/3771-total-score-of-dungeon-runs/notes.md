## The task

You start a run in some room `j` with `hp` health and walk through rooms `j, j + 1, …` to the end. Each room takes `damage[i]`; if your health after
that is at least `requirement[i]`, you score a point. Return the total points over all starting rooms.

## Background

**Count per room instead of per start.** Starting at `j`, after room `i` your health is `hp − (P[i + 1] − P[j])` with damage prefix sums `P`. You score
in room `i` when `P[j] ≥ P[i + 1] + requirement[i] − hp`.

**Damage is positive, so `P` only grows.** The starts that score in room `i` form a block ending at `i`; binary search finds where it begins.

## Approaches

### 1. Starting at room j, you score in room i when hp minus the damage from j to i is at least requirement[i]; with damage prefix sums P that means P[j - 1] >= P[i] + requirement[i] - hp, and P only grows, so binary search how many starts score in each room

**Complexity.** O(n log n).

<!-- code: count_starts_per_room -->

## The general form

*Sum over all (start, item) pairs: swap the loops and count starts per item, using a monotone prefix sum.*

- 3771 Total Score of Dungeon Runs.
- 2302 Count Subarrays With Score Less Than K.

## Edge cases

- Very high damage (some rooms never score).

## Related problems

- 2302.
