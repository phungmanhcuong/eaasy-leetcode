## The task

Pick three indexes whose `x` values are all different. Return the largest possible sum of their `y` values, or −1.

## Background

**One index per `x` value, the best one.** From each group of equal `x` values, only the largest `y` can be worth taking. Then take the three
largest of those.

## Approaches

### 1. Keep the largest y for each x value; if there are at least 3 different x values, add the three largest of those

**Complexity.** O(n log n).

<!-- code: top_three_groups -->

## The general form

*"Pick items from different groups": keep the best item of each group, then pick the best groups.*

- 3572 Maximize Y-Sum by Picking a Triplet of Distinct X-Values.
- 1636 Sort Array by Increasing Frequency.

## Edge cases

- Fewer than 3 different `x` values (−1).

## Related problems

- 1636.
