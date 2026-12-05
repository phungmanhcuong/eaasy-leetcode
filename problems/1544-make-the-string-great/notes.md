## The task

Repeatedly remove two neighbouring letters that are the same letter in different case (like `eE` or `Ee`),
until no such pair is left. Return the result.

## Background

**A stack does all the repeats at once.** Read the letters one by one. If the new letter cancels the letter
on top of the stack, pop it; otherwise push the new letter. Removing a pair can bring two other letters
together; the stack handles that because the next letter is compared with what is now on top.

This is the same as [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md) with a
different "cancels" rule.

## Approaches

### 1. Push letters onto a stack; when the new letter is the same letter in the other case as the top, remove both

**Complexity.** O(n).

<!-- code: stack_cancel -->

## The general form

See [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md): cancelling neighbours with a
stack.

- 1544 Make The String Great.
- 1047 Remove All Adjacent Duplicates In String.

## Edge cases

- Everything cancels (`""`).
- Same letter, same case (does not cancel).

## Related problems

- 1047.
