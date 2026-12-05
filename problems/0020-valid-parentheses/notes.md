## The task

A string holds only the six characters `( ) [ ] { }`. Decide whether every opener is closed by the same kind of
bracket and in the right order.

## Background

Brackets nest: the opener seen **last** must be closed **first**. "Last in, first out" is exactly what a stack
gives, which is why a stack is the natural memory for anything nested: brackets, HTML tags, function calls,
arithmetic with parentheses.

A formal way to say the same thing: the valid strings form a context-free language (the Dyck language), and a
finite automaton with no extra memory cannot recognise it; one stack is the minimum that can. With a single bracket
type the stack degenerates into a counter (depth up, depth down, never negative, zero at the end); with several
types the counter is not enough because the *kind* of each open bracket must be remembered: `([)]` has perfect
counts and is still wrong.

## Approaches

### 1. Stack of expected closers

Read left to right. On an opener, push the closer it will need. On a closer, it must equal the top of the stack;
pop it. At the end the stack must be empty.

Pushing the *expected closer* instead of the opener turns the check into one comparison and removes the lookup
table from the closing branch.

**Why it is correct.** The stack always holds, innermost on top, the closers that the text read so far still owes.
A closer is legal only when it is the innermost owed one. Three things can go wrong and each has its test: a wrong
or early closer (`pop() != c`), a closer with nothing open (stack empty), an opener never closed (stack not empty
at the end).

**Complexity.** Time O(n), space O(n) in the worst case (`((((`).

**Choose it when** asked this question: it is the standard answer.

> [!NOTE]
> In Java use `ArrayDeque`, not `java.util.Stack`: `Stack` is synchronized and extends `Vector`.

<!-- code: stack -->

### 2. Remove inner pairs until nothing changes

A valid non-empty string always contains an adjacent pair `()`, `[]` or `{}` (the innermost one). Delete all such
pairs and repeat; the string is valid exactly when it ends up empty.

**Complexity.** Each round is O(n) and removes at least one pair, so up to n/2 rounds: O(n²) time in the worst case
(`((((...))))`), O(n) space for the copies.

**Choose it when** you need a two-line reference version for a random-input test, or to explain the idea of
"reduce until stable". Not for long inputs.

<!-- code: replace_pairs -->

## The general form

*Match nested open/close events with a stack.*

- **Is it balanced?** this problem.
- **What is the minimum to add or remove?** (921, 1249): count or mark what the stack cannot match.
- **Longest valid part** (32): push indices instead of characters.
- **Evaluate nested text** (394 Decode String, 224 Basic Calculator, 150 Evaluate RPN): push partial results
  instead of brackets; a closer triggers a "combine with what is below".
- **One bracket type only:** replace the stack with a depth counter (1614, 678 with a range of possible depths).

## Edge cases

- Odd length; a single character.
- A closer before any opener.
- Correct counts with crossed order (`([)]`).
- Openers left over at the end.

## Related problems

- 22 Generate Parentheses, 32 Longest Valid Parentheses, 921 Minimum Add to Make Parentheses Valid,
  1249 Minimum Remove to Make Valid Parentheses, 394 Decode String.
