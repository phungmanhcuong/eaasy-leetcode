## The task

While two neighbouring numbers are equal, replace the leftmost such pair with their sum. Return the final array.

## Background

**A stack.** Keep the numbers processed so far on a stack; it never holds two equal neighbours. A new number can only equal the top. If it does, that
pair is the leftmost equal pair, so merge it; the sum may now equal the next number down, so keep merging.

## Approaches

### 1. Keep the processed part on a stack with no equal neighbours; push each number and, while the top two are equal, replace them by their sum (that pair is always the leftmost equal pair)

**Complexity.** O(n): each number is pushed and popped at most once.

<!-- code: merge_on_stack -->

## The general form

*Repeated "merge neighbours" rules: a stack handles the chain reactions.*

- 3834 Merge Adjacent Equal Elements.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- Merges that set off more merges.

## Related problems

- 1047, 2197.
