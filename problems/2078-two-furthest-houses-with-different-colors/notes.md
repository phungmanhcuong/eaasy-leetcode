## The task

Houses in a row have colors (at least two colors appear). Return the largest distance between two houses with
different colors.

## Background

**One house of the best pair is at an end.** If the first and last houses differ, that pair is the answer. If they are
the same color, any house with a different color is farther from one of the ends than from anything else. So it is
enough to pair every house with the first house and with the last house.

## Approaches

### 1. The farthest pair always uses the first or the last house: take the farthest house with a different color from the first, and from the last

**Complexity.** O(n).

<!-- code: from_the_ends -->

## The general form

*Max distance with a "different" rule: one end of the best pair is an end of the array.*

- 2078 Two Furthest Houses With Different Colors.
- 1855 Maximum Distance Between a Pair of Values.

## Edge cases

- Two houses.

## Related problems

- 1855.
