## The task

Remove the **minimum number of parentheses** from a string of letters and brackets so that the brackets are
valid. Return any valid result.

## Background

**Which brackets must go?** Exactly the unmatched ones: the minimum number of removals equals the number of
brackets left unmatched by greedy matching (see [problem 921](../0921-minimum-add-to-make-parentheses-valid/README.md),
where the same count is the number of insertions).

**Stack of indices.** Scan left to right:

- `(` → push its index;
- `)` → pop a matching `(` if there is one; otherwise mark this `)` for removal.

Indices remaining on the stack are `(` that were never closed: mark them too. Build the string without the
marked positions.

**Two passes without a stack.** Left to right, drop every `)` that would make the balance negative; then
right to left, drop the last `balance` surplus `(`. Equivalent and O(1) beyond the output.

**Checking.** Several minimal results can exist (which surplus bracket to delete): the tests verify
validity, that only brackets were removed, and the minimum length.

## Approaches

### 1. Stack of the indices of open brackets; drop every unmatched ')' on the fly and every '(' left on the stack

**Complexity.** O(n) time and space.

<!-- code: stack_of_open_indices -->

### 2. Left-to-right pass drops unmatched ')'; right-to-left pass drops the surplus '('

**Complexity.** O(n) time.

<!-- code: two_passes -->

## The general form

See [problem 921](../0921-minimum-add-to-make-parentheses-valid/README.md): repairing bracket strings.

- 1249 Minimum Remove to Make Valid Parentheses.
- 921 Minimum Add to Make Parentheses Valid.
- 301 Remove Invalid Parentheses (all minimal results).
- 20 Valid Parentheses, 32 Longest Valid Parentheses.

## Edge cases

- No brackets.
- Only closing or only opening brackets (empty bracket part).
- Already valid.

## Related problems

- 921, 301, 20.
