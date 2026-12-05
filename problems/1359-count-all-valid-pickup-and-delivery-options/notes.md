## The task

There are `n` orders; each has a pickup `P` and a delivery `D`, and every delivery must come after its own
pickup. Count the valid orderings of all `2n` events, modulo 10⁹ + 7.

## Background

**Build the sequence one order at a time.** Suppose the first `i − 1` orders are already in a valid sequence
of `2(i − 1)` events. Insert the `i`-th pickup and delivery.

- A sequence of `2(i − 1)` events has `2i − 1` gaps (including both ends).
- Place `P` and `D` in these gaps with `P` first. If they go into different gaps, choose 2 of the
  `2i − 1` gaps: `C(2i − 1, 2)`; if they go into the same gap, `P` directly before `D`: `2i − 1` ways.
- Together: `(2i − 1) · 2i / 2`.

Multiply these together for `i = 1 … n`.

**Check:** `n = 2`: `1 · (3 · 4 / 2) = 6`.

**Another view.** Of all `(2n)!` orderings, exactly half have `P₁` before `D₁`, half of those have `P₂`
before `D₂`, and so on: `(2n)! / 2ⁿ`.

**Related counting problems:** 1175 (prime arrangements), 920 (music playlists), 1569.

## Approaches

### 1. Adding order i to a valid sequence of 2(i-1) events: the pair can be placed in (2i-1) * 2i / 2 ways

**Complexity.** O(n).

<!-- code: insert_pair_count -->

## The general form

*Count arrangements by inserting one new item (or pair) at a time.*

- 1359 Count All Valid Pickup and Delivery Options.
- 1175 Prime Arrangements.
- 920 Number of Music Playlists.

## Edge cases

- `n = 1` (1).
- Large `n` (the modulus).

## Related problems

- 1175, 920.
