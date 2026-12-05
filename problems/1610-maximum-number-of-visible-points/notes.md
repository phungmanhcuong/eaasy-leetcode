## The task

You stand at `location` and can turn to face any direction. You see every point within `angle` degrees of
view (the edges included). Return the most points you can see at once. Points on your own spot are always
seen.

## Background

**Only the direction of each point matters.** Turn each point into an angle around you with `atan2`
(from −180° to 180°). Now the question is: what is the largest number of angles that fit into a window of
width `angle`?

**Sort, then slide a window.** Move the right end forward; while the window is wider than `angle`, move the
left end forward.

**Directions wrap around.** A view facing left covers both 179° and −179°. Add a copy of every angle plus
360° so a window can run past 180°. A window can never hold more than all the points, so cap the count at
the number of points.

**Floating-point care.** Compare with a tiny tolerance (`1e-9`), so points exactly on the edge are counted.

## Approaches

### 1. Turn every point into its angle from your location, sort, add each angle + 360 to handle wrapping, and slide a window of width `angle`; points on your own spot are always visible

**Complexity.** O(n log n) time, O(n) space.

<!-- code: angle_window -->

## The general form

*Things around a circle: sort by angle, add a second lap, slide a window.*

- 1610 Maximum Number of Visible Points.
- 539 Minimum Time Difference (another circle with a wrap).

## Edge cases

- Points on your own spot.
- A view that crosses the 180° / −180° line.
- `angle = 0` (points in exactly the same direction).

## Related problems

- 539.
