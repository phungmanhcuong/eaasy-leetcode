## The task

Each task uses `actual` energy, but you can only start it if you have at least `minimum` energy. You may do
the tasks in any order. Return the smallest starting energy that lets you finish all of them.

## Background

**Do the tasks with the biggest gap first.** The gap `minimum − actual` is how much energy a task needs "on
hand" beyond what it uses up. Tasks with a big gap are hard to start late, when energy is low. So do them
early, while energy is high.

(Why this order is best: if two neighbouring tasks are in the wrong order, swapping them never raises the
energy needed. So the sorted order is at least as good as any other.)

**Computing the energy for this order.** Walk through the tasks keeping the energy spent so far. Task `i`
needs `spent + minimum` starting energy. The answer is the largest of these.

**Related:** 630 (course schedule III), 1029 (sort by a difference).

## Approaches

### 1. Do tasks with the biggest gap (minimum - actual) first; walk through them keeping the energy spent so far and the highest start energy any task demands

**Complexity.** O(n log n).

<!-- code: sort_by_slack -->

## The general form

*Best order for tasks: find a key where swapping two neighbours in the wrong order never helps, then sort by
it.*

- 1665 Minimum Initial Energy to Finish Tasks.
- 1029 Two City Scheduling.
- 630 Course Schedule III.

## Edge cases

- One task (its minimum).
- Equal gaps (any order).

## Related problems

- 1029, 630.
