## The task

Two moves on `s1`: turn a `0` into a `1` (a *set*), or turn two neighbouring `1`s into `0`s (a *clear*). Return the fewest moves that turn `s1` into
`s2`, or −1.

## Background

**Count the 1s.** Each set adds one `1`; each clear removes two. So

`(1s in s2) = (1s in s1) + sets − 2 · clears`,

which gives `sets = (1s in s2) − (1s in s1) + 2 · clears`. The total number of moves is therefore

`sets + clears = (1s in s2) − (1s in s1) + 3 · clears`.

So we only need the fewest clears.

**Which clears are needed?** A `1` can only become `0` through a clear. So every spot that goes from `1` to `0` must be touched by at least one clear.
Any choice of clears that touches all those spots works: set the two spots to `1` first if needed, clear them, and set a spot again afterwards if it
must end as `1`. A spot may be cleared more than once (for example, `101 → 010` clears the middle spot twice).

**Fewest pairs covering the spots.** This is covering points on a line with pairs of neighbours. Greedy from the left: at the first spot not covered
yet, clear it together with the spot to its right (or its left, at the very end). With a single spot there is no neighbour, so a `1 → 0` there is
impossible.

## Approaches

### 1. A set adds one 1 and a clear removes two, so total moves = (1s in s2) - (1s in s1) + 3 * (clears); every spot that must go from 1 to 0 needs a clear touching it, so cover those spots with as few neighbouring pairs as possible, greedily from the left

**Complexity.** O(n).

<!-- code: fewest_clears -->

## The general form

*Count how each move changes a simple total; that often turns "fewest moves" into "fewest moves of one kind".*

- 3980 Minimum Operations to Transform Binary String.
- 2546 Apply Bitwise Operations to Make Strings Equal.

## Edge cases

- One spot that must go from `1` to `0` (−1).
- Spots cleared twice (allowed and sometimes needed).

## Related problems

- 2546.
