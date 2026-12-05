## The task

In an `n × n` grid of 0s and 1s, you may swap two neighbouring rows. The grid is *valid* when every cell above
the main diagonal is 0. Return the fewest swaps to make it valid, or −1.

## Background

**Each row only needs enough zeros at its end.** Row `i` (from the top) must have at least `n − 1 − i`
zeros at its right end. So reduce every row to one number: its count of trailing zeros.

**Fill the rows from the top, greedily.** For row 0, take the **nearest** row (from the top) that has enough
zeros and slide it up; that costs one swap per row it passes. Then do the same for row 1 with what is left,
and so on.

**Why the nearest one?** The top row has the strictest need. Any row that is good enough for it is also good
enough for every row below. Taking the nearest such row costs the fewest swaps and keeps the order of the
other rows, which can only help later.

## Approaches

### 1. Row i needs at least n - 1 - i zeros at its end; for each row from the top, bring up the nearest row below that has enough, counting the swaps

**Complexity.** O(n²) time, O(n) space.

<!-- code: trailing_zeros_bubble -->

## The general form

*Sorting by neighbour swaps with a "good enough" condition: greedily pull up the nearest item that fits.*

- 1536 Minimum Swaps to Arrange a Binary Grid.
- 1505 Minimum Possible Integer After at Most K Adjacent Swaps On Digits.

## Edge cases

- Already valid (0).
- Impossible (−1).

## Related problems

- 1505.
