## The task

Return any string of length `n` (lowercase letters) in which every letter that appears, appears an **odd**
number of times.

## Background

- If `n` is odd: one letter `n` times.
- If `n` is even: `n − 1` copies of one letter (odd) plus one copy of another (1 is odd).

**Checking.** Many answers work: the tests check the length and that every count is odd.

## Approaches

### 1. Odd n: n copies of one letter; even n: n - 1 copies of one letter and one of another

**Complexity.** O(n).

<!-- code: one_letter_or_two -->

## The general form

*Construct any valid answer with a simple pattern.*

- 1374 Generate a String With Characters That Have Odd Counts.
- 1304 Find N Unique Integers Sum up to Zero.

## Edge cases

- `n = 1`.
- Even `n`.

## Related problems

- 1304.
