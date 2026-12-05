## The task

You may pick some positions in `str1` and move each picked letter one step forward in the alphabet (`z` becomes `a`), all in
one go. Can `str2` then be a subsequence of `str1`?

## Background

**Each letter of `str1` can stay or move one step.** So a letter `c` can match `c` or the letter right after it.

**Match greedily.** Walk through `str1`, and match the next letter of `str2` as soon as possible. Using an earlier match never
hurts, because it leaves more of `str1` for the rest.

## Approaches

### 1. Walk through str1; match the next letter of str2 whenever the current letter equals it or is one step before it (z before a); taking the first chance is never worse

**Complexity.** O(n).

<!-- code: greedy_match -->

## The general form

*"Is it a subsequence (with some flexibility)?": one pointer per string, match as early as possible.*

- 2825 Make String a Subsequence Using Cyclic Increments.
- 392 Is Subsequence.

## Edge cases

- `z` matching `a`.

## Related problems

- 392.
