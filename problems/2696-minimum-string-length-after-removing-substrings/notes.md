## The task

Repeatedly delete any `"AB"` or `"CD"` from the string. Return the shortest possible length.

## Background

**A stack handles chain reactions.** Removing a pair can bring two letters together that form a new pair (like `"CABD"` →
`"CD"` → `""`). Push letters one by one; if the new letter and the top of the stack form `"AB"` or `"CD"`, pop instead.

## Approaches

### 1. Push letters onto a stack; when the top and the new letter form 'AB' or 'CD', remove the top instead of pushing

**Complexity.** O(n).

<!-- code: stack_pairs -->

## The general form

See [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md): removals that create new neighbours: a
stack.

- 2696 Minimum String Length After Removing Substrings.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- Nested pairs (`"CABD"`).

## Related problems

- 1047.
