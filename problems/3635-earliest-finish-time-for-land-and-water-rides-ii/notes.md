## The task

Same as [problem 3633](../3633-earliest-finish-time-for-land-and-water-rides-i/README.md), with up to 5 · 10⁴ rides of each kind.

## Background

**Only the first ride's end time matters.** If land goes first, the second ride starts at `max(land end, water opens)`. Ending the first ride
earlier is never worse, so just use the land ride that ends earliest. Then try every water ride after it. Do the same with water first.

## Approaches

### 1. For the order 'land then water', the best land ride is simply the one that ends earliest; then try every water ride after it; do the same for 'water then land' and keep the better result

**Complexity.** O(n + m).

<!-- code: earliest_first_ride -->

## The general form

*When only one number of the first choice matters, take its best value first, then scan the second choice.*

- 3635 Earliest Finish Time for Land and Water Rides II.
- 3633 Earliest Finish Time for Land and Water Rides I.

## Edge cases

- One ride of each kind.

## Related problems

- 3633.
