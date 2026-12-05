## The task

Return every binary string of length `n` with no two 0s next to each other (in any order).

## Background

**Build them character by character.** A 1 can always come next. A 0 can come next only if the previous character is not 0.

## Approaches

### 1. Build the strings one character at a time: a 1 can always be added, a 0 only if the previous character is not 0

**Complexity.** O(output).

<!-- code: build_strings -->

## The general form

*List every string with a local rule: backtracking that checks the rule at each step.*

- 3211 Generate Binary Strings Without Adjacent Zeros.
- 22 Generate Parentheses.

## Edge cases

- `n = 1` (`"0"` and `"1"`).

## Related problems

- 22.
