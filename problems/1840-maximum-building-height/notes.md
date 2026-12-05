## The task

Buildings `1 … n` stand in a row. Building 1 has height 0, neighbours differ by at most 1, and some buildings
have a maximum height. Return the tallest building possible.

## Background

**First, make the limits honest.** A limit may be impossible to reach because of a nearby, lower limit: a
building at distance `d` from a limit `h` can be at most `h + d` tall. So sort the limits (adding "building 1 has
height 0") and tighten them: once from left to right, then once from right to left.

**Then find the best peak between each pair of neighbouring limits.** Between limits `h1` at `x1` and `h2` at
`x2`, climb up from both ends at slope 1. The two slopes meet at height `(h1 + h2 + (x2 − x1)) / 2` (rounded
down). That is the tallest building in that stretch.

**After the last limit**, nothing stops the climb: `h + (n − x)`.

**Related:** 135 (candy: two passes over neighbour rules), 2945.

## Approaches

### 1. Add the rule for building 1 (height 0), sort the limits, tighten each by its neighbours in a forward and a backward pass, then find the highest peak between each pair of neighbouring limits

**Complexity.** O(r log r) for `r` limits (no loop over all `n` buildings, which can be 10⁹).

<!-- code: limits_both_ways -->

## The general form

*Neighbour rules plus caps: tighten the caps in two passes, then find the best point between neighbouring caps.*

- 1840 Maximum Building Height.
- 135 Candy.

## Edge cases

- No limits (`n − 1`).
- A limit made lower by a close neighbour.

## Related problems

- 135.
