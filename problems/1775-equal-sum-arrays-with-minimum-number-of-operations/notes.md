## The task

Two arrays hold numbers from 1 to 6 (like dice). One operation changes any number to any value from 1 to 6.
Return the fewest operations to make the two sums equal, or −1.

## Background

**Close the gap from both sides.** The array with the bigger sum should come down; the other should go up. A
number `x` in the bigger array can lower the gap by up to `x − 1` (change it to 1); a number in the smaller
array by up to `6 − x` (change it to 6).

**Use the biggest changes first.** Each operation should close as much of the gap as possible. Count how many
numbers offer each possible change (1 to 5), then use them from 5 down to 1.

**Impossible** when even all the changes together cannot close the gap.

## Approaches

### 1. Let the array with the bigger sum come down and the other go up; each number can close the gap by at most (its value - 1) or (6 - its value); use the biggest possible changes first

**Complexity.** O(n) time, O(1) space.

<!-- code: biggest_gain_first -->

## The general form

*Close a gap with the fewest changes: list how much each change can help, use the biggest first.*

- 1775 Equal Sum Arrays With Minimum Number of Operations.
- 1648 Sell Diminishing-Valued Colored Balls.

## Edge cases

- Already equal (0).
- Impossible (−1).

## Related problems

- 1648.
