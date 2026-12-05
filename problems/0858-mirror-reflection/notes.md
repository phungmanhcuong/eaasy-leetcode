## The task

A square room of side `p` has mirrors on all four walls and receptors in three corners: **0** at the
bottom-right, **1** at the top-right, **2** at the top-left. A laser leaves the bottom-left corner and first
hits the right wall at height `q`. Return the number of the receptor it reaches first.

## Background

**Unfold instead of reflecting.** A reflection in a mirror is the same as continuing **straight** into a
mirror image of the room. Stack mirrored copies of the room upwards and sideways: the laser becomes a straight
line that climbs `q` for every room width `p` it crosses.

**When does it hit a corner?** After `k` wall-to-wall crossings the ray is at height `k · q`. It is in a corner
when that height is a multiple of `p`: `k · q = m · p`. The first time is the **least common multiple** of `p`
and `q`:

```text
k = p / gcd(p, q)        number of crossings
m = q / gcd(p, q)        number of room heights climbed
```

**Which corner?** Fold the picture back with parities:

- `k` even → an even number of crossings ends on the **left** wall; the only receptor there is **2**
  (top-left; the bottom-left corner is the source and cannot be reached first, since `k` and `m` are coprime
  and cannot both be even);
- `k` odd → the **right** wall: `m` even means the height folds back to the bottom → **0**; `m` odd means the
  top → **1**.

| k (crossings) | m (heights) | Receptor |
|---|---|---|
| even | odd | 2 |
| odd | even | 0 |
| odd | odd | 1 |

**The simulation variant** adds `q` until the height is a multiple of `p` (at most `p` steps) and then applies
the same parity table: no gcd needed.

**The unfolding trick** solves many billiard-style problems: shortest path with reflections, light bouncing
between parallel mirrors, a ball in a rectangle. It replaces a zig-zag path by a straight one in a tiled plane.

## Approaches

### 1. Divide p and q by their gcd; the parities of the reduced values name the receptor

**Complexity.** O(log p) for the gcd.

**Choose it when** asked this question.

<!-- code: reduce_and_check_parity -->

### 2. Unfold the room upwards: find the first multiple of q that is a multiple of p

**Complexity.** O(p / gcd) steps.

**Choose it when** you want to see the bounces counted.

<!-- code: extend_until_a_corner -->

## The general form

*Periodic motion in a box: unfold reflections into a straight line; the event happens at an lcm.*

- 858 Mirror Reflection.
- 365 Water and Jug Problem, 1071 Greatest Common Divisor of Strings (gcd reasoning).
- 780 Reaching Points (Euclid-like reduction).
- 1041 Robot Bounded In Circle (state after one period).
- 2543 Check if Point Is Reachable.

## Edge cases

- `q = p` (straight to receptor 1).
- `p` and `q` not coprime (reduce first).
- `q` much smaller than `p` (many crossings).

## Related problems

- 365 Water and Jug Problem, 1071, 780 Reaching Points.
