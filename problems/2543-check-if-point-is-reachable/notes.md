## The task

From `(1, 1)` you can move to `(x, y − x)`, `(x − y, y)`, `(2x, y)` or `(x, 2y)`. Can you reach `(targetX, targetY)`?

## Background

**What the moves do to the gcd.** Subtracting one coordinate from the other keeps the gcd the same. Doubling a coordinate
can at most double it. Starting from gcd 1, the gcd can only ever be a power of 2.

**And every power of 2 is reachable.** Working backwards from the target: halve even numbers, and subtract the smaller
from the larger (Euclid's steps). This always gets down to `(g, g)` with `g` a power of 2, and from there to `(1, 1)`.

So the answer is: is `gcd(targetX, targetY)` a power of 2?

## Approaches

### 1. Doubling and subtracting can reach (x, y) from (1, 1) exactly when gcd(x, y) is a power of 2

**Complexity.** O(log max).

<!-- code: gcd_power_of_two -->

## The general form

*Reachability with arithmetic moves: find what the moves preserve (here, the gcd up to powers of 2).*

- 2543 Check if Point Is Reachable.
- 780 Reaching Points.

## Edge cases

- Equal coordinates.

## Related problems

- 780.
