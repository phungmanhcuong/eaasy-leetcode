## The task

Build the longest string using at most `a` letters `a`, `b` letters `b` and `c` letters `c`, with no three
equal letters in a row. Return any longest one.

## Background

**Always use the letter with the most copies left, if allowed.** The danger is ending up with many copies of
one letter and nothing to put between them. Spending the most plentiful letter whenever possible keeps the
counts balanced.

- If the last two letters are already the most plentiful letter, use the next most plentiful one instead.
- If no letter can be written, stop.

**This is the three-letter version of [problem 984](../0984-string-without-aaa-or-bbb/README.md).** Unlike
984, not all letters have to be used: the string simply ends when nothing more fits.

**Checking.** Many longest strings exist: the tests check the rules and that the length is the best possible.

## Approaches

### 1. Each step write the letter with the most copies left, unless the last two letters are that letter; then try the next one

**Complexity.** O(a + b + c).

<!-- code: most_left_allowed -->

## The general form

See [problem 984](../0984-string-without-aaa-or-bbb/README.md): arrange letters with a limit on runs.

- 1405 Longest Happy String.
- 984 String Without AAA or BBB.
- 767 Reorganize String.

## Edge cases

- All counts zero.
- Only one letter available (at most 2).
- One letter far more common than the others.

## Related problems

- 984, 767.
