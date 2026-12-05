## The task

Return the smallest subsequence of `s` (in dictionary order) of length `k` that contains `letter` at least
`repetition` times.

## Background

**The usual "smallest subsequence" stack** (as in
[problem 1673](../1673-find-the-most-competitive-subsequence/README.md)): when a smaller character arrives, pop bigger
characters from the top, as long as enough characters remain to still reach length `k`.

**Two extra rules for `letter`.**

- Do not pop a copy of `letter` if that would leave too few copies (in the stack plus still ahead) to reach
  `repetition`.
- When pushing a different character, leave enough free places for the copies of `letter` that are still needed.

## Approaches

### 1. Build the smallest subsequence with a stack; pop a bigger top only if enough letters remain to still reach length k and, if the top is `letter`, enough copies of `letter` remain; push the letter only when the room is right

**Complexity.** O(n).

<!-- code: stack_with_letter_budget -->

## The general form

See [problem 1673](../1673-find-the-most-competitive-subsequence/README.md): the smallest subsequence with a monotonic
stack, plus budget checks for required items.

- 2030 Smallest K-Length Subsequence With Occurrences of a Letter.
- 1673 Find the Most Competitive Subsequence.
- 316 Remove Duplicate Letters.

## Edge cases

- `letter` forced at the very end.
- `repetition = k`.

## Related problems

- 1673, 316.
