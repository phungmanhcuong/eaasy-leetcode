## The task

Return the index of the smallest box that can hold the item (the first one on a tie), or −1.

## Background

**One pass.** Keep the best fitting box; replace it only by a strictly smaller one, so ties keep the earlier index.

## Approaches

### 1. Scan the boxes and keep the one with the smallest capacity that still fits the item (the first one on a tie)

**Complexity.** O(n).

<!-- code: smallest_fitting_box -->

## The general form

*Best item under a filter with a tie-break: one pass with a strict comparison.*

- 3861 Minimum Capacity Box.
- 1475 Final Prices With a Special Discount in a Shop.

## Edge cases

- No box fits (−1).

## Related problems

- 3809.
