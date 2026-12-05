## The task

An array of `n` cells starts with no colour. Each query colours one cell. After each query, return how many neighbouring
cells have the same colour (uncoloured cells never count).

## Background

**One cell only touches two pairs.** When a cell changes colour, only the pairs with its left and right neighbour can
change. So subtract those two pairs before the change, recolour, and add them back after. Padding the array with an
uncoloured cell at each end saves edge checks.

## Approaches

### 1. Keep the number of equal coloured neighbour pairs; recolouring one cell only affects its two neighbours, so remove their pairs before the change and add them back after

**Complexity.** O(n + q).

<!-- code: neighbour_pairs -->

## The general form

*Keep a total up to date: remove the old effect of the changed part, then add the new one.*

- 2672 Number of Adjacent Elements With the Same Color.
- 2671 Frequency Tracker.

## Edge cases

- Recolouring with the same colour.
- A single cell.

## Related problems

- 2671.
