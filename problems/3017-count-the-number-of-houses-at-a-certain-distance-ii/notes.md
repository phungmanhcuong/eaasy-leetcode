## The task

Same as [problem 3015](../3015-count-the-number-of-houses-at-a-certain-distance-i/README.md), but with up to 10⁵ houses: count the
ordered pairs of houses at each distance, on a street with one extra road between `x` and `y`.

## Background

**Look at the shape.** With `x < y`, the extra road closes a loop: houses `x … y` form a **cycle**. Houses `1 … x − 1` hang off `x` as a
**left tail**, and houses `y + 1 … n` hang off `y` as a **right tail**. (If `y − x ≤ 1`, the extra road does not help: it is just a
street.)

**Count each kind of pair:**

- **Inside a tail of `m` houses:** a straight line, so `m − d` pairs at distance `d`.
- **Inside the cycle of `L` houses:** every house has 2 others at each distance below `L/2` (1 at exactly `L/2`).
- **Tail house and cycle house:** a tail house `p` steps from `x` and a cycle house `q` steps from `x` are `p + q` apart. For each `q`, all
  `p` from 1 to the tail length give a whole **range** of distances.
- **Left tail and right tail:** `p` steps to `x`, the extra road, `r` steps from `y`: distance `p + 1 + r`. Again a range for each `p`.

**Adding ranges fast.** A difference array adds "+c to every distance from `lo` to `hi`" in O(1); one pass of running sums at the end
gives the counts. Every pair is counted once, so double it for ordered pairs.

## Approaches

### 1. The street plus the extra road is a cycle (houses x..y) with a tail on each side; count pairs inside each tail, inside the cycle, between a tail and the cycle, and between the two tails, adding whole ranges of distances with a difference array

**Complexity.** O(n).

<!-- code: cycle_and_tails -->

## The general form

*Count pairs by distance in a simple shape: split it into parts, count each pair type as ranges, add ranges with a difference array.*

- 3017 Count the Number of Houses at a Certain Distance II.
- 3015 Count the Number of Houses at a Certain Distance I.

## Edge cases

- `x = y` or neighbours (a plain street).
- `x > y` (swap them).

## Related problems

- 3015.
