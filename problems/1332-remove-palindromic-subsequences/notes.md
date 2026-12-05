## The task

A string contains only the letters `a` and `b`. In one step you may delete any **subsequence** (letters taken
in order, not necessarily next to each other) that is a palindrome. Return the fewest steps to delete
everything.

## Background

**Never more than two steps.** All the `a`'s together form a palindrome (`aaa…a`), and so do all the `b`'s.
Delete one group, then the other: 2 steps.

**One step when the whole string is a palindrome.** Then delete it at once.

So the answer is 1 or 2. Watch the word *subsequence*: if it said *substring* (letters next to each other),
the problem would be much harder.

**Related:** 125 (valid palindrome), 1328.

## Approaches

### 1. If the string is a palindrome remove it in one step; otherwise remove all a's, then all b's: two steps

**Complexity.** O(n).

<!-- code: one_or_two -->

## The general form

*Look for a structural reason why the answer is tiny before searching.*

- 1332 Remove Palindromic Subsequences.
- 1217 Minimum Cost to Move Chips.
- 1025 Divisor Game.

## Edge cases

- One letter (1).
- All the same letter (1).

## Related problems

- 125, 1217.
