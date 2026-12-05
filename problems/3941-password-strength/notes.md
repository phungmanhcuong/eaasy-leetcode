## The task

Score a password: 1 point per different lowercase letter, 2 per different uppercase letter, 3 per different digit, and 5 per different symbol from
`!@#$`.

## Background

**Count each character once.** Use a set (or a seen-array), then add points by the character's kind.

## Approaches

### 1. Put the characters in a set, then add 1, 2, 3 or 5 points for each distinct character depending on its kind

**Complexity.** O(n).

<!-- code: score_distinct -->

## The general form

*Scoring by distinct items: a set first, then a sum.*

- 3941 Password Strength.
- 2299 Strong Password Checker II.

## Edge cases

- Repeated characters (counted once).

## Related problems

- 2299.
