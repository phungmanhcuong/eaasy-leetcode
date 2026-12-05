## The task

Pick `k` children one at a time. Each time you pick one, every child not yet picked loses 1 happiness (not below 0). Return the largest
total happiness of the picked children.

## Background

**Pick the happiest first.** The `i`-th child picked (from 0) has lost `i` points by then. Taking big values early loses the least.

## Approaches

### 1. Pick the happiest children first; the i-th child picked has lost i points (but never below 0)

**Complexity.** O(n log n).

<!-- code: happiest_first -->

## The general form

*Values that shrink while you wait: take the biggest first.*

- 3075 Maximize Happiness of Selected Children.
- 2611 Mice and Cheese.

## Edge cases

- Values that would go below 0.

## Related problems

- 2611.
