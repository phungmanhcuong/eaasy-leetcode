## The task

Evaluate a string containing non-negative integers, `+`, `-`, parentheses and spaces. `-` may also be unary
(`-2`, `-(3+4)`). The expression is valid; `eval` and similar built-ins are not allowed.

## Background

**Without parentheses** the job is a running sum: read a number, add it with the sign of the operator in front
of it. State: `result`, the `sign` of the pending number, and the `number` being read digit by digit (the
accumulation of problem 8). A number is complete when an operator, a closing parenthesis or the end is reached.

**Parentheses are a nested instance of the same problem.** When `(` appears, everything computed so far must
wait while the group is evaluated on its own. "Suspend the current computation, start a fresh one, resume later
in reverse order" is what a **stack** is for:

```text
on '(' :   push (result so far, sign in front of the group);   result = 0, sign = +
on ')' :   group = result;   pop (before, groupSign);   result = before + groupSign * group
```

The sign saved with the frame is what makes `1 − (2 − 3)` work: the whole group's value is multiplied by −1 when
it is added to the outer sum. No expansion of signs inside the group is needed.

**Unary minus comes for free.** Starting with `result = 0` and `number = 0`, the text `-2` is processed as
`0 − 2`: the first operator finds a pending number 0 and adds it harmlessly. The same holds after `(`.

**The grammar view (recursive descent).** The language is

```text
expression = [sign] term { ('+' | '-') term }
term       = number | '(' expression ')'
```

Write one function per rule, sharing a position index. `term` calls `expression` when it meets `(`; the call
stack plays the role of the explicit stack. This is how real parsers are written, and it extends naturally:
adding `*` and `/` means inserting one more level (`factor`) between the two rules (problems 227, 772).

## Approaches

### 1. One pass with a running sum and a stack for each open parenthesis

**Complexity.** O(n) time; the stack holds two entries per unclosed parenthesis.

**Choose it when** asked this question.

> [!NOTE]
> Java: `stack.pop() * result + stack.pop()` relies on left-to-right evaluation: the first pop is the sign
> (pushed last), the second the sum before the group.

<!-- code: stack_of_signs -->

### 2. Recursive descent: an expression is terms; a term is a number or a parenthesised expression

**Complexity.** O(n) time; recursion depth equals the nesting depth (the input can be 3·10⁵ characters of
parentheses: deep nesting may exhaust the call stack, which the explicit-stack version does not). Measured: with Java's default stack, 10,000 nested
parentheses already overflow it; use approach 1 on LeetCode.

**Choose it when** the grammar is likely to grow; each rule is one function.

<!-- code: recursive_descent -->

## The general form

See the stack table in [problem 150](../0150-evaluate-reverse-polish-notation/README.md). The calculator family:

| Problem | Operators | Extra state |
|---|---|---|
| 224 Basic Calculator | `+ −`, parentheses | a frame per open parenthesis |
| 227 Basic Calculator II | `+ − * /` | the last term, so that `*` and `/` can update it |
| 772 Basic Calculator III | all of them | both: frames, and a last term per frame |
| 770 Basic Calculator IV | variables and polynomials | terms as maps of monomials |
| 394 Decode String, 726 Number of Atoms | repetition counts | a frame per bracket with a partial result |

## Edge cases

- A leading unary minus; a unary minus right after `(`.
- A minus in front of a group, and nested such groups.
- Multi-digit numbers; spaces anywhere.
- Redundant parentheses.

## Related problems

- 227 Basic Calculator II, 772 Basic Calculator III, 150 Evaluate Reverse Polish Notation, 394 Decode String.
