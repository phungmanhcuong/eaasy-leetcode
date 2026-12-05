## The task

Packs of apples must go into boxes; a pack may be split between boxes. Return the fewest boxes that hold all the apples.

## Background

**Only the total matters,** since packs can be split. Use the biggest boxes first until they hold everything.

## Approaches

### 1. Apples can be split freely, so use the biggest boxes first until their total capacity holds all apples

**Complexity.** O(m log m).

<!-- code: biggest_boxes -->

## The general form

*Fewest containers for a splittable load: biggest containers first.*

- 3074 Apple Redistribution into Boxes.
- 1710 Maximum Units on a Truck.

## Edge cases

- One box is enough.

## Related problems

- 1710.
