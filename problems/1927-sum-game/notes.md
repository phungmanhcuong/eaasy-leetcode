## The task

A string of digits and `?` has even length. Alice and Bob take turns (Alice first) replacing a `?` by a digit. Bob
wins if, at the end, the left half and the right half have equal digit sums; otherwise Alice wins. Does Alice win?

## Background

**Odd number of `?`:** Alice makes the last move, and she can always choose a digit that breaks the balance. She
wins.

**Even number of `?`:** Bob answers every Alice move on the same side: if she writes `d`, he writes `9 − d`
next to it. So every pair of `?` on one side adds exactly 9, and `?` that can be paired across the two sides
cancel out. Bob wins exactly when the known digits already differ by that amount:

```text
left sum − right sum = 9/2 · (right '?' − left '?')
```

Otherwise Alice can push the sums apart and wins.

## Approaches

### 1. If the number of '?' is odd, Alice moves last and wins; otherwise Bob wins exactly when (left sum - right sum) equals 9/2 times (right '?' - left '?')

**Complexity.** O(n).

<!-- code: balance_rule -->

## The general form

*Two-player games with symmetric moves: find a pairing strategy for one player and the exact condition it needs.*

- 1927 Sum Game.
- 877 Stone Game.

## Edge cases

- No `?` at all (Alice wins unless the halves are already equal).

## Related problems

- 877.
