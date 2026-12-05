## The task

A password is strong if it has at least 8 characters, at least one lowercase letter, one uppercase letter, one digit and
one special character from `!@#$%^&*()-+`, and no two equal characters next to each other. Check it.

## Background

**Check each rule.**

## Approaches

### 1. Check each rule in turn: length at least 8, a lowercase letter, an uppercase letter, a digit, a special character, and no two equal characters next to each other

**Complexity.** O(n).

<!-- code: check_each_rule -->

## The general form

*Several independent rules: check each one; all must pass.*

- 2299 Strong Password Checker II.
- 2047 Number of Valid Words in a Sentence.

## Edge cases

- Too short.
- Repeated neighbours.

## Related problems

- 2047.
