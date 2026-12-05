## The task

You may swap any two characters (not only neighbours). Return the fewest swaps to make the binary string
alternating, or −1.

## Background

**Only two targets:** `0101…` and `1010…`. Each needs a specific number of ones; if the string has the wrong count,
that target is impossible.

**Swaps for a target = (wrong positions) / 2.** The wrong positions are half "should be 0" and half "should be 1",
and one swap fixes one of each.

## Approaches

### 1. Check the counts allow an alternating string; for each possible pattern (starting with 0 or 1) the swaps needed are half the wrong positions; take the smaller valid one

**Complexity.** O(n).

<!-- code: count_wrong_spots -->

## The general form

*Few possible targets: count the changes for each valid one.*

- 1864 Minimum Number of Swaps to Make the Binary String Alternating.
- 1758 Minimum Changes To Make Alternating Binary String.

## Edge cases

- Counts too uneven (−1).
- Odd length (only one target is possible).

## Related problems

- 1758.
