## The task

A dial shows 0 to 9 in a circle, starting at 0. Dial each digit of `s` in order, one step per rotation. Return the fewest rotations.

## Background

**Each move on its own.** Going from digit `a` to digit `b` takes `min(|a − b|, 10 − |a − b|)` steps (the shorter way around). Add them up.

## Approaches

### 1. Move the pointer from digit to digit, each time going the shorter way around the dial: min(d, 10 - d) steps

**Complexity.** O(n).

<!-- code: shorter_way_round -->

## The general form

*Distances on a circle: the shorter of the two ways around.*

- 4070 Minimum Rotations to Dial a Number I.
- 1974 Minimum Time to Type Word Using Special Typewriter.

## Edge cases

- Repeated digits (0 steps).

## Related problems

- 1974, 4071.
