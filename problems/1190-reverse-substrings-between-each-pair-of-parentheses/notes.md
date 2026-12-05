## The task

Reverse the text inside every pair of matching parentheses, starting from the **innermost** pair, and
return the result without the parentheses.

## Background

**Method 1: a stack of buffers (direct simulation).** Keep the text of the group being read. On `(`, push
it and start a fresh buffer; on `)`, reverse the finished buffer and append it to the buffer popped from
the stack. Innermost groups are completed first, automatically.

Cost: a character nested `d` levels deep is reversed `d` times: O(n²) in the worst case
(`((((…))))`), fine for `n ≤ 2000`.

**Method 2: read the string in the right order without reversing anything (O(n)).** A character inside `d`
pairs ends up reversed `d` times: only the parity matters, and the *order of reading* can be simulated:

1. match every bracket with its partner (one stack pass);
2. walk the string with an index and a direction; on reaching a bracket, **jump to its partner and flip
   the direction**.

Entering a group at its `(` teleports to its `)` and reads backwards: exactly the reversal. Meeting a
nested bracket inside jumps again and flips back. Each bracket is visited once: O(n).

**Why the jump works.** Reading the reverse of `x(y)z` is `z`, then `y` reversed-again (i.e. forwards),
then `x`; "jump to the partner and turn around" produces this recursively.

**Stack of partial results** is the standard evaluator for nested structures: 394 (decode string: stack of
(count, text)), 726 (number of atoms), 856 (score of parentheses), 1096, 224.

## Approaches

### 1. Stack of string buffers: on ')' reverse the current buffer and append it to the one below

**Complexity.** O(n²) time in the worst case, O(n) space.

**Choose it when** asked this question.

<!-- code: stack_of_buffers -->

### 2. Pair up the brackets; walk the string, and at every bracket jump to its partner and reverse direction

**Complexity.** O(n) time, O(n) space.

**Choose it when** a linear solution is requested.

<!-- code: bracket_wormholes -->

## The general form

*Nested groups processed with a stack of partial results:*

- 1190 Reverse Substrings Between Each Pair of Parentheses.
- 394 Decode String, 726 Number of Atoms.
- 856 Score of Parentheses, 1021 Remove Outermost Parentheses.
- 224 Basic Calculator.

## Edge cases

- No parentheses.
- Empty groups `()`.
- Double nesting (reversed twice: unchanged).
- Adjacent groups.

## Related problems

- 394 Decode String, 856, 20 Valid Parentheses.
