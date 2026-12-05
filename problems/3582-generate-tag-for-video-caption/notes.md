## The task

Turn a caption into a tag: `#`, then the words joined in camelCase (first word all lowercase, every later word starting with a capital and the rest
lowercase). Drop every character that is not a letter, and keep at most 100 characters in total.

## Background

**Follow the steps in order.** Split into words (extra spaces disappear), build the camelCase string, keep only letters, add `#`, cut to 100.

## Approaches

### 1. Split the caption into words, write the first in lowercase and the rest with a capital first letter, drop anything that is not a letter, put '#' in front and cut to 100 characters

**Complexity.** O(n).

<!-- code: camel_case_tag -->

## The general form

*Text formatting rules: apply them one step at a time.*

- 3582 Generate Tag for Video Caption.
- 1592 Rearrange Spaces Between Words.

## Edge cases

- Several spaces between words.
- A tag longer than 100 characters.

## Related problems

- 1592.
