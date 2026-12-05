## The task

Rearrange the numbers: first those smaller than `pivot`, then those equal to it, then those bigger. Inside each group,
keep the original order.

## Background

**Three passes, one per group.** Keeping the order rules out the usual in-place quicksort partition, which mixes the
order up.

## Approaches

### 1. Collect the numbers smaller than the pivot, equal to it, and bigger than it, each in their original order, and join the three groups

**Complexity.** O(n).

<!-- code: three_groups -->

## The general form

*Stable partition: write each group in order into a new array.*

- 2161 Partition Array According to Given Pivot.
- 86 Partition List.

## Edge cases

- No number equal to the pivot.

## Related problems

- 86.
