## The task

The string is a valid expression with brackets. Return how deeply the brackets are nested at the deepest
point.

## Background

**Count open brackets.** Each `(` goes one level deeper and each `)` comes back up. The answer is the highest
level reached.

## Approaches

### 1. Add 1 for '(' and subtract 1 for ')'; the answer is the highest value reached

**Complexity.** O(n) time, O(1) space.

<!-- code: track_depth -->

## The general form

*Bracket problems: a running depth counter.*

- 1614 Maximum Nesting Depth of the Parentheses.
- 1021 Remove Outermost Parentheses.
- 921 Minimum Add to Make Parentheses Valid.

## Edge cases

- No brackets (0).

## Related problems

- 1021, 921.
