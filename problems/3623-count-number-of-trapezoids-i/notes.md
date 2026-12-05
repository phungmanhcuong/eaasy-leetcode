## The task

Count the quadrilaterals made of 4 given points that have at least one pair of horizontal sides (a "horizontal trapezoid"), modulo 10⁹ + 7.

## Background

**Two points from one height, two from another.** The two horizontal sides lie on two different heights. A height with `c` points offers
`c · (c − 1) / 2` sides. Every pair of heights combines its options.

**Adding up fast.** Go through the heights keeping the total number of sides seen so far; each new height pairs with all of them.

## Approaches

### 1. Group the points by height; a trapezoid takes 2 points from one height and 2 from another, so add up (pairs at height a) * (pairs at height b) over all pairs of heights, using a running sum

**Complexity.** O(n).

<!-- code: pairs_per_row -->

## The general form

*Count pairs of groups: a running sum of what came before.*

- 3623 Count Number of Trapezoids I.
- 3625 Count Number of Trapezoids II.

## Edge cases

- All points on one height (0).

## Related problems

- 3625.
