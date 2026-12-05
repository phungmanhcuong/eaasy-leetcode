## The task

`nums` is strictly increasing. From index `x` you can jump to any index `y` for `|nums[x] − nums[y]|`, or to `closest(x)` (the neighbour with the
nearer value; the smaller index on a tie) for 1. For each query, return the cheapest cost from `l` to `r`.

## Background

**Think of gaps.** Between each pair of neighbouring indices there is a gap. Going from `l` to `r` (say `l < r`) must cross every gap in between,
moving right, at least once.

- A jump across several gaps costs the sum of their sizes.
- The cheap move crosses one gap for 1, but only where `closest` points that way.

So crossing a gap rightwards costs at least 1 if the cheap move exists there, and otherwise at least the gap. Stepping one index at a time pays exactly
that, so it is the best route. The same holds going left.

**Prefix sums** of the step costs in each direction answer every query in O(1).

## Approaches

### 1. Any route from l to r must cross every gap between neighbouring indices in that direction, and crossing one gap costs at least 1 if that cheap 'closest' move exists there, otherwise the gap itself; stepping one index at a time achieves exactly this, so prefix sums of the rightward and leftward step costs answer each query

**Complexity.** O(n + q).

<!-- code: step_costs -->

## The general form

*Shortest paths on a line where long jumps cost their length: they never beat stepping, so prefix sums of step costs suffice.*

- 3919 Minimum Cost to Move Between Indices.
- 1029 Two City Scheduling.

## Edge cases

- `l = r` (0).
- A tie in `closest` (the smaller index wins).

## Related problems

- 1306.
