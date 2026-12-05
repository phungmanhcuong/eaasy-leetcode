## The task

100 bulbs start off. Each number in the list flips that bulb. Return the bulbs that end up on, in increasing order.

## Background

**A bulb is on when it was pressed an odd number of times.** Keep one on/off flag per bulb.

## Approaches

### 1. Flip a boolean per bulb for each press, then list the bulbs left on

**Complexity.** O(n + 100).

<!-- code: toggle_array -->

## The general form

*Toggles: only the parity of the count matters.*

- 3842 Toggle Light Bulbs.
- 319 Bulb Switcher.

## Edge cases

- Every bulb pressed twice (empty list).

## Related problems

- 319.
