## The task

A command is made of `"G"`, `"()"` and `"(al)"`. Translate them to `"G"`, `"o"` and `"al"`.

## Background

**Two replacements.** The tokens never overlap, so the order of the two replacements does not matter.

## Approaches

### 1. Replace '()' with 'o' and '(al)' with 'al'

**Complexity.** O(n).

<!-- code: replace_tokens -->

## The general form

*Translate fixed tokens: replace them (or scan once if replacements could interfere).*

- 1678 Goal Parser Interpretation.
- 1410 HTML Entity Parser.

## Edge cases

- Only `G`s.

## Related problems

- 1410.
