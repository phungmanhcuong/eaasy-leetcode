## The task

Same dial as [4070](../4070-minimum-rotations-to-dial-a-number-i/), but first you may reverse one ending part `s[k..n − 1]` of the string. Return the
fewest rotations.

## Background

**Only one move changes.** Inside the reversed part, the same neighbours meet (in the other direction), and a dial distance is the same both ways. So
the only change is the move into that part: it used to go from `s[k − 1]` (or the start, 0) to `s[k]`, and now goes to `s[n − 1]`. Compute the plain
cost once, then each `k` costs O(1).

## Approaches

### 1. Reversing the end of the string keeps all moves inside the reversed part (distances are symmetric); only the move into it changes, from s[k-1] -> s[k] to s[k-1] -> s[n-1]; try every k in O(1) each

**Complexity.** O(n).

<!-- code: one_pair_changes -->

## The general form

*An operation that changes only one boundary: update the total by that one term.*

- 4071 Minimum Rotations to Dial a Number II.
- 4070 Minimum Rotations to Dial a Number I.

## Edge cases

- Reversing the whole string (`k = 0`).

## Related problems

- 4070.
