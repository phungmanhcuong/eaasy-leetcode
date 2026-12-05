## The task

A chef cooks some of the dishes, one per time unit. A dish cooked at time `t` (1, 2, 3, …) adds
`t × satisfaction` to the total. The chef may skip dishes and choose the order. Return the largest total.

## Background

**Cook the best dishes last.** Higher times multiply more, so the chosen dishes should be cooked in
increasing order of satisfaction.

**Which dishes to choose?** Think about adding one more dish at the **start** of the schedule. Every dish
already chosen moves one slot later, so the total grows by the sum of all chosen dishes **including the new
one**:

```text
new total = old total + (sum of chosen dishes after adding the new one)
```

So go from the best dish to the worst, keeping that running sum. Add a dish while the running sum stays
positive; as soon as it would not, stop (worse dishes would not help either).

**Related greedy-after-sorting problems:** 1029, 1383, 455.

## Approaches

### 1. Sort from most satisfying to least; keep adding dishes while the running sum stays positive (each new dish pushes all chosen ones one step later)

**Complexity.** O(n log n).

<!-- code: add_while_positive -->

## The general form

*Choose and order items when later positions count more: sort, then add items while they still help.*

- 1402 Reducing Dishes.
- 1029 Two City Scheduling.
- 1383 Maximum Performance of a Team.

## Edge cases

- All negative (cook nothing: 0).
- A negative dish that still helps because it pushes good dishes later.

## Related problems

- 1029, 1383.
