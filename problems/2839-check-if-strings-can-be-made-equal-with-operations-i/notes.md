## The task

Both strings have 4 letters. You may swap the letters at positions `i` and `i + 2` in `s1`, as often as you like. Can `s1`
become `s2`?

## Background

**Letters stay on their side.** Positions 0 and 2 can swap, and so can 1 and 3. A letter at an even position stays at an
even position. So the two even letters of `s1` must be the same pair as in `s2` (in any order), and the same for the odd
letters.

## Approaches

### 1. A swap of i and i + 2 never moves a letter between even and odd positions; so the even-position letters must match as a group, and the odd-position letters too

**Complexity.** O(1).

<!-- code: even_odd_letters -->

## The general form

*Swaps that keep parity: compare even positions and odd positions as separate groups.*

- 2839 Check if Strings Can be Made Equal With Operations I.
- 2840 Check if Strings Can be Made Equal With Operations II.

## Edge cases

- Already equal.

## Related problems

- 2840.
