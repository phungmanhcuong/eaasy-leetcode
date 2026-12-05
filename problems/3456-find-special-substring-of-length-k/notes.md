## The task

Is there a substring of length `k` made of one repeated letter, where the letters just before and just after it (if any) are different from it?

## Background

**That is a whole run.** The substring cannot be part of a longer run, since a neighbour would be the same letter. So the question is: does some
run of equal letters have length exactly `k`?

## Approaches

### 1. The wanted substring is exactly a run of one letter whose length is k (its neighbours must be different letters); check the run lengths

**Complexity.** O(n).

<!-- code: run_lengths -->

## The general form

*Questions about blocks of equal letters: split the string into runs.*

- 3456 Find Special Substring of Length K.
- 1446 Consecutive Characters.

## Edge cases

- A run longer than `k` (does not count).

## Related problems

- 1446.
