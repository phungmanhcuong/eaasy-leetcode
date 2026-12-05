## The task

A string of brackets comes with a `locked` string: where `locked` is `1`, the bracket cannot change; where it is `0`,
you may make it `(` or `)`. Can the string become a valid bracket string?

## Background

**The length must be even**, since brackets come in pairs.

**Left to right:** every locked `)` needs some earlier bracket that can be `(`. So the brackets that *can* be `(`
(unlocked ones and locked `(`) must never fall behind the locked `)` seen so far.

**Right to left:** the same check for locked `(`: each needs a later bracket that can be `)`.

If both passes succeed and the length is even, a valid choice exists.

## Approaches

### 1. The length must be even; left to right, the brackets that can be '(' (unlocked or locked '(') must never be fewer than the locked ')'; right to left, the same for ')' against locked '('

**Complexity.** O(n) time, O(1) space.

<!-- code: two_passes -->

## The general form

See [problem 678](../0678-valid-parenthesis-string/README.md): flexible brackets, checked with counts from both sides.

- 2116 Check if a Parentheses String Can Be Valid.
- 678 Valid Parenthesis String.

## Edge cases

- Odd length.
- A locked `)` at the start.

## Related problems

- 678.
