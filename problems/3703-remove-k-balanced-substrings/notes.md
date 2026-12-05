## The task

While possible, remove a substring made of exactly `k` `(` followed by exactly `k` `)`. Return what is left.

## Background

**A stack of runs.** Keep the result as runs of equal characters. When a `)` makes the top run exactly `k` long and the run before it is at least `k`
`(`, those `2k` characters form a removable block: drop the `)` run and take `k` from the `(` run. After a removal, neighbouring runs may join
and allow another removal later, which the stack handles as more characters arrive.

## Approaches

### 1. Keep the result as a stack of runs (character, count); after adding a ')', if the top run has exactly k ')' and the run below has at least k '(', remove those 2k characters at once; removals can chain, which the stack handles

**Complexity.** O(n).

<!-- code: runs_stack -->

## The general form

*Repeatedly remove a fixed pattern: a stack (here of runs) catches every removal, including ones created by earlier removals.*

- 3703 Remove K-Balanced Substrings.
- 1209 Remove All Adjacent Duplicates in String II.

## Edge cases

- Nothing to remove.

## Related problems

- 1209.
