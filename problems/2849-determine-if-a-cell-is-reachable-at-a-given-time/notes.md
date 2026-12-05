## The task

Each second you must move to one of the 8 neighbouring cells. Can you be at `(fx, fy)` after exactly `t` seconds?

## Background

**Fewest steps.** A diagonal step moves both coordinates at once, so the fewest steps is `max(|dx|, |dy|)`.

**Spending extra time.** Extra seconds can be wasted by walking a small detour, so any `t` at least that big works.

**The one exception.** If start and target are the same cell, `t = 1` fails: you must move away and cannot come back in a
single step. (`t = 0` works; `t ≥ 2` works by stepping out and back.)

## Approaches

### 1. Moving one step in any of 8 directions, the fewest steps is max(|dx|, |dy|); any later time also works by wasting steps, except that standing still for exactly 1 second is impossible

**Complexity.** O(1).

<!-- code: chebyshev -->

## The general form

*Grid moves in 8 directions: the distance is `max(|dx|, |dy|)`.*

- 2849 Determine if a Cell Is Reachable at a Given Time.
- 1266 Minimum Time Visiting All Points.

## Edge cases

- Same cell with `t = 1` (false).

## Related problems

- 1266.
