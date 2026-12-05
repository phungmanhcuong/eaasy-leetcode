## The task

Find the longest substring whose letters follow the alphabet one by one, like `"abc"` or `"xyz"`.

## Background

**Count the current run.** If a letter is exactly one after the letter before it, the run grows. Otherwise a new run
starts.

## Approaches

### 1. Walk the string; the run grows while each letter is the next letter of the alphabet after the one before, otherwise it starts again at 1

**Complexity.** O(n).

<!-- code: alphabet_runs -->

## The general form

*Longest stretch with a rule between neighbours: keep the length of the current run.*

- 2414 Length of the Longest Alphabetical Continuous Substring.
- 1446 Consecutive Characters.

## Edge cases

- One letter (1).

## Related problems

- 1446.
