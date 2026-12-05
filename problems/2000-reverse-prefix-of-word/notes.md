## The task

Reverse the part of `word` from the start up to and including the first `ch`. If `ch` does not appear, return `word`
unchanged.

## Background

**Find, reverse, join.**

## Approaches

### 1. Find the first ch; reverse everything up to and including it

**Complexity.** O(n).

<!-- code: reverse_up_to_ch -->

## The general form

*Reverse a part of a string: cut, reverse, join.*

- 2000 Reverse Prefix of Word.
- 344 Reverse String.

## Edge cases

- `ch` not in the word.
- `ch` at the first position.

## Related problems

- 344.
