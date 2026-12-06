## The task

A grid holds bricks (1). A brick is **stable** if it is in the top row or adjacent (4 directions) to a stable
brick. Bricks are erased one by one (`hits`); after each erasure, every brick that is no longer stable falls
and vanishes. Return, for each hit, how many bricks fall (the erased brick itself does not count).

## Background

**Deletions are hard for union-find; insertions are easy.** Union-find can merge components but cannot split
them. The standard remedy for a sequence of deletions is to **process it backwards**: start from the final
state and *add* the deleted elements back in reverse order. Each reversed step is a union.

**Time reversal for this problem.**

1. Remove **all** hit bricks from a copy of the grid: this is the wall after the last hit.
2. Build a union-find over the remaining bricks, with a **virtual "roof" node** joined to every brick of the
   top row. The size of the roof's component (minus the roof itself) is the number of stable bricks.
3. Go through the hits in reverse. Restoring a brick may connect dangling groups to the roof:

```text
fallen at this hit = (roof component after restoring) − (roof component before) − 1
```

   The `− 1` is the restored brick itself; `max(0, …)` covers the case where the restored brick is not
   attached to the roof at all (nothing changes).

**Two details that matter.**

- A hit on a cell that **never** held a brick must be skipped when restoring (check the *original* grid): the
  copy has 0 there both before and after.
- Bricks that are unattached in the final wall simply stay outside the roof's component; they are counted when
  the brick whose removal released them is restored.

**Why the count is right.** In forward time, the bricks that fall at hit `i` are exactly those connected to the
roof just before the hit and not after it. In reverse time, these are the bricks that *join* the roof's
component when the brick is put back.

**The direct simulation** (after each hit, flood-fill from the top row and delete everything unreached) costs
O(m·n) per hit: 1.6 · 10⁹ steps at the limits; it is the reference for small cases.

## Approaches

### 1. Remove all hit bricks first, then add them back in reverse order; the growth of the roof's component is what fell

**Complexity.** O((m·n + hits) · log(m·n)) time, because the union-find shortens paths but does not join by size (with union by size it would be O((m·n + hits)·α)). O(m·n) space.

**Choose it when** asked this question.

<!-- code: reverse_union_find -->

### 2. After every hit, flood-fill from the top row and drop whatever is not reached

**Complexity.** O(hits · m · n) time (marked slow). Bricks that are loose before the first hit fall first and are not counted.

**Choose it when** a reference is needed.

<!-- code: simulate_each_hit -->

## The general form

*Answer deletion queries offline by reversing time, so that deletions become unions:*

- 803 Bricks Falling When Hit.
- 1970 Last Day Where You Can Still Cross (add land cells backwards until top and bottom connect).
- 2382 Maximum Segment Sum After Removals (add elements back, track the best segment sum).
- 305 Number of Islands II (forward additions).
- 1697 Checking Existence of Edge Length Limited Paths (sort queries and edges; add edges as the limit grows).

## Edge cases

- A hit on an empty cell, or on a brick that has already fallen (0).
- A brick held from two sides (removing one support drops nothing).
- A hit in the top row.
- Several hits whose bricks are neighbours (restored bricks join each other).

## Related problems

- 1970 Last Day Where You Can Still Cross, 2382, 305 Number of Islands II, 695.
