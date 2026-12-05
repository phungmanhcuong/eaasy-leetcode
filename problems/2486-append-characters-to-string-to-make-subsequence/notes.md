## The task

Return the fewest letters to add to the end of `s` so that `t` becomes a subsequence of `s`.

## Background

**Match greedily from the start of `t`.** Walk through `s`; whenever a letter matches the next needed letter of `t`, take
it. Taking the earliest match never hurts. Whatever part of `t` is still missing must be added at the end.

## Approaches

### 1. Walk s and match as much of t as possible from its start (a subsequence); the letters of t not matched must be added at the end

**Complexity.** O(n + m).

<!-- code: match_prefix -->

## The general form

See [problem 392](../0392-is-subsequence/README.md): subsequence checks with two pointers.

- 2486 Append Characters to String to Make Subsequence.
- 392 Is Subsequence.

## Edge cases

- `t` already a subsequence (0).

## Related problems

- 392.
