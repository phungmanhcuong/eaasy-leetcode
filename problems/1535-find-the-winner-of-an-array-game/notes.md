## The task

The first two numbers play a round; the larger stays in front and the smaller goes to the end of the array.
The game ends when one number wins `k` rounds in a row. Which number wins?

## Background

**You never need to go around the array.** Walk through it once: the front number (the champion) meets each
later number in turn. Count its wins in a row; a bigger number becomes the new champion with 1 win.

**If nobody reaches `k` wins in one pass**, the champion at the end is the **largest** number, and it will
win every round from then on. So it is the answer, even for huge `k`.

## Approaches

### 1. Walk the array once keeping the current champion and its win streak; once the maximum becomes champion nobody can beat it

**Complexity.** O(n) time, O(1) space.

<!-- code: one_pass_champion -->

## The general form

*Simulations that settle down: find the point after which the outcome cannot change.*

- 1535 Find the Winner of an Array Game.
- 1823 Find the Winner of the Circular Game.

## Edge cases

- `k` larger than the array (the maximum wins).
- `k = 1`.

## Related problems

- 1823.
