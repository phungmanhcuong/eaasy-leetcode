## The task

Letters A–Z are laid out on a keyboard with 6 columns (A at row 0, column 0; G at row 1, column 0; …).
Type a word with **two fingers**. Moving a finger from one key to another costs the grid distance
(rows + columns). Each finger starts wherever you like at no cost. Return the least total movement.

## Background

**What do we need to remember?** After typing letter `i`, one finger is **on letter `i`** (it just typed
it). The only unknown is where the **other** finger is. So the state is a single key (26 options, plus "not
placed yet").

**Two choices for the next letter.**

- The finger on the last letter moves to the new letter: the other finger stays where it is.
- The other finger moves to the new letter: now the finger that typed the last letter becomes "the other
  finger", sitting on the last letter.

A finger that has not been placed yet can start on the new letter for free.

```text
best[f] = least distance so far with the free finger on key f
```

**Size.** 27 states per letter: O(27 · n).

**The trick "one finger is always on the last letter"** shrinks the state from two keys (27²) to one. It is
the same idea as in the two-robot or two-worker problems: only the "lagging" part needs to be stored.

## Approaches

### 1. One finger is always on the last typed letter; DP keeps, for each position of the other finger, the least distance so far

**Complexity.** O(27 · n) time, O(27) space.

<!-- code: dp_free_finger -->

## The general form

*Two agents serving a sequence of requests: one of them is always at the last request, so store only the
other.*

- 1320 Minimum Distance to Type a Word Using Two Fingers.
- 1463 Cherry Pickup II (two robots moving together).
- 741 Cherry Pickup.

## Edge cases

- Two letters (0: one finger each).
- Repeated letters (0 extra).
- Words where one finger alone would be worse.

## Related problems

- 1463, 741.
