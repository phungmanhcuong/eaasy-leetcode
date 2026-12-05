## The task

Return the greatest letter (in the alphabet) that appears in `s` both as a lowercase and as an uppercase letter, written
in uppercase; or `""`.

## Background

**Mark the letters seen, then check from Z downwards.** The first letter found in both cases is the answer.

## Approaches

### 1. Record which letters appear; go from Z down to A and return the first letter that appears in both cases

**Complexity.** O(n).

<!-- code: check_from_z -->

## The general form

*Letter questions: a set of seen letters, then a scan in the order you need.*

- 2309 Greatest English Letter in Upper and Lower Case.
- 1832 Check if the Sentence Is Pangram.

## Edge cases

- No letter in both cases (`""`).

## Related problems

- 1832.
