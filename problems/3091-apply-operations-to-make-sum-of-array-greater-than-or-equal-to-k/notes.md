## The task

Start with the array `[1]`. One operation either adds 1 to a number or copies a number to the end. Return the fewest operations to make the
sum at least `k`.

## Background

**Raise first, then copy.** Raising a number before copying it makes every copy bigger, so all the raises should happen first, on the
single starting number. If it is raised to `v`, that costs `v − 1`, and we then need `ceil(k / v) − 1` copies.

**Try every `v`** from 1 to `k` (the best `v` is near `√k`).

## Approaches

### 1. It is best to first raise the single 1 to some value v (v - 1 steps), then copy it until the total reaches k (ceil(k / v) - 1 copies); try every v up to k

**Complexity.** O(k).

<!-- code: grow_then_copy -->

## The general form

*"Grow then copy": try each growth level; the best is near the square root.*

- 3091 Apply Operations to Make Sum of Array Greater Than or Equal to k.
- 650 2 Keys Keyboard.

## Edge cases

- `k = 1` (0).

## Related problems

- 650.
