## The task

Read `s` from left to right and build a result: a letter is added at the end, `*` removes the last letter (if any), `#` adds a copy of the whole
result to its end, and `%` reverses the result. Return the result.

## Background

**Just follow the rules.** The input is short (at most 20 characters), so the result stays small. For a huge result, see
[problem 3614](../3614-process-string-with-special-operations-ii/README.md).

## Approaches

### 1. Build the result step by step: a letter is added, '*' removes the last letter, '#' appends a copy of the result, '%' reverses it

**Complexity.** O(final length · n).

<!-- code: follow_the_symbols -->

## The general form

*Small inputs with string commands: simulate.*

- 3612 Process String with Special Operations I.
- 3614 Process String with Special Operations II.

## Edge cases

- `*` on an empty result.

## Related problems

- 3614.
