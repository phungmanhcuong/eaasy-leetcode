## The task

A field from (1, 1) to (m, n) has some horizontal and vertical fences (the borders are fences too). You may remove any of the inner
fences. Return the area of the largest square field you can make, modulo 10⁹ + 7, or −1.

## Background

**A square needs the same gap both ways.** Its side must be the distance between two horizontal fences **and** between two vertical
fences. Removing the fences in between makes that gap.

**List every gap.** There are at most 600 fences each way, so all pairs give at most about 180,000 distances. Put the horizontal ones in
a set, then find the biggest vertical distance that is also in it.

## Approaches

### 1. A square's side must be a distance between two horizontal fences and also between two vertical fences (the borders count); put all horizontal distances in a set and find the biggest vertical distance that is also in it

**Complexity.** O(h² + v²).

<!-- code: common_gaps -->

## The general form

*"Same size both ways": list all options in one direction, then intersect.*

- 2975 Maximum Square Area by Removing Fences From a Field.
- 2943 Maximize Area of Square Hole in Grid.

## Edge cases

- No common gap (−1).
- Huge sides (square modulo 10⁹ + 7).

## Related problems

- 2943.
