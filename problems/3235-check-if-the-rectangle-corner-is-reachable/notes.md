## The task

A rectangle has corners (0, 0) and (`xCorner`, `yCorner`). Some circles sit in the plane. Is there a path from (0, 0) to the far corner
that stays inside the rectangle, touches the rectangle only at the two corners, and never touches a circle?

## Background

**Think in walls.** The path is blocked exactly when the circles form a wall from the top or left side to the bottom or right side. (A wall
from top to bottom also blocks, and so do the other combinations: the start corner is between the left and bottom sides, the goal between the
top and right sides.)

**Build walls with union-find.**

- A circle that covers either corner blocks everything.
- A circle touching the top or left side joins the "top-left" group; one touching the bottom or right side joins the "bottom-right" group.
- Two circles that touch each other join, but only if they touch **inside** the rectangle (their touching point, which lies on the line
  between the centres, must be inside). Outside the rectangle they do not block anything.

Blocked exactly when the two groups meet. All checks use whole numbers, so there are no rounding problems.

## Approaches

### 1. A path is blocked exactly when some chain of touching circles links the top or left side to the bottom or right side (or a circle covers a corner); join touching circles with union-find, counting a touch only when it happens inside the rectangle

**Complexity.** O(n² · α(n)).

<!-- code: wall_groups -->

## The general form

*"Can I get through?": check whether obstacles connect the two "walls"; union-find over touching obstacles.*

- 3235 Check if the Rectangle Corner Is Reachable.
- 1970 Last Day Where You Can Still Cross.

## Edge cases

- A circle covering a corner.
- Circles that touch only outside the rectangle.

## Related problems

- 1970.
