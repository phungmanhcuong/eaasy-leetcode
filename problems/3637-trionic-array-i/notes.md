## The task

Is the array *trionic*: strictly going up, then strictly going down, then strictly going up, with each part at least one step long?

## Background

**Walk the three parts.** Move forward while going up, then while going down, then while going up. Each part must have moved, and the walk must end
at the last number. Equal neighbours stop every part.

## Approaches

### 1. Walk while the numbers go up, then while they go down, then while they go up again; it is trionic if each part had at least one step and the walk reached the end

**Complexity.** O(n).

<!-- code: up_down_up -->

## The general form

*Shape checks on arrays: walk each run in order.*

- 3637 Trionic Array I.
- 941 Valid Mountain Array.

## Edge cases

- Equal neighbours.

## Related problems

- 3640, 941.
