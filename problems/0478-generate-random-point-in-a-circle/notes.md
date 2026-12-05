## The task

Given the radius and the centre of a circle, implement `randPoint()`, which returns a point chosen **uniformly
at random inside the circle** (the boundary counts as inside).

## Background

"Uniformly" means: the probability of landing in a region is proportional to its **area**.

**The classic mistake.** Choose an angle uniformly and a distance uniformly in `[0, R]`. The points bunch up
near the centre: half of them fall within distance `R/2`, although that inner disc has only a **quarter** of the
area. A ring at distance `d` has circumference `2πd`, so points at larger distances must be more likely, in
proportion to `d`.

**Fix 1: rejection sampling.** Choose a point uniformly in the **bounding square** `[−R, R]²` (two independent
uniform coordinates: trivially uniform by area) and accept it only if it lies inside the circle; otherwise draw
again. Accepted points are uniform on the circle because a uniform distribution restricted to a subset is
uniform on that subset. The acceptance probability is the area ratio `π/4 ≈ 0.785`: about 1.27 attempts on
average.

**Fix 2: the square root (inverse transform).** For a uniform point, `P(distance ≤ d) = (πd²)/(πR²) = (d/R)²`.
To sample a distance with this distribution, set it equal to a uniform number `u`: `(d/R)² = u`, hence

```text
d = R · √u            angle = 2π · v          (u, v uniform in [0, 1))
```

One attempt, no loop. Inverting the cumulative distribution function is the general method for sampling from a
non-uniform one-dimensional distribution.

**Which to prefer.** Rejection uses only additions and multiplications and generalises to any shape with a
membership test (ellipses, polygons, higher dimensions with care); the polar formula is specific to the disc
but always takes exactly two random numbers.

## Approaches

### 1. Draw points in the bounding square until one falls inside the circle

**Complexity.** O(1) expected: 4/π ≈ 1.27 attempts.

**Choose it when** asked this question; easiest to justify.

<!-- code: rejection_in_square -->

### 2. Polar coordinates: a uniform angle and radius = R * sqrt(uniform)

**Complexity.** O(1), no loop.

**Choose it when** you can explain why the square root is needed.

<!-- code: polar_sqrt -->

## The general form

See [problem 470](../0470-implement-rand10-using-rand7/README.md) (rejection sampling) and the selection table
in [problem 398](../0398-random-pick-index/README.md).

- 478 Generate Random Point in a Circle (continuous, by area).
- 497 Random Point in Non-overlapping Rectangles (choose a rectangle by its number of points, then a point).
- 528 Random Pick with Weight (the discrete inverse-transform method: prefix sums + binary search).
- 519 Random Flip Matrix (uniform without replacement).

## Edge cases

- Points on the circumference (allowed).
- A centre far from the origin (add the offset after sampling around zero).
- Very small or very large radii.
- Sampling the distance without the square root (not uniform: the tests detect it).

## Related problems

- 470 Implement Rand10() Using Rand7(), 497 Random Point in Non-overlapping Rectangles, 528, 384.
