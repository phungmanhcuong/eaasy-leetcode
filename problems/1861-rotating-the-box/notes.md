## The task

A box seen from the side holds stones `#`, obstacles `*` and empty cells `.`. Turn the box 90° clockwise; stones
fall down (toward what was the right side) until they hit an obstacle, another stone or the bottom. Return the
result.

## Background

**Let the stones fall first, then rotate.** After turning clockwise, "down" is the old right side. So in each row,
slide stones to the right: walk from the right end keeping the position where the next stone will land; an
obstacle resets that position to just left of it.

**Rotating clockwise** sends cell `(r, c)` to `(c, m − 1 − r)`.

## Approaches

### 1. In each row, slide stones right until an obstacle or another stone (track the lowest free spot from the right); then rotate the grid clockwise

**Complexity.** O(m · n).

<!-- code: slide_then_rotate -->

## The general form

*Gravity in a grid: per line, keep the next free landing spot.*

- 1861 Rotating the Box.
- 48 Rotate Image.

## Edge cases

- Obstacles splitting a row.

## Related problems

- 48.
