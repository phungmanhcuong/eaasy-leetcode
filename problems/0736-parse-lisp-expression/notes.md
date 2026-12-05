## The task

Evaluate a Lisp-like expression: an integer, a variable, `(add e1 e2)`, `(mult e1 e2)`, or
`(let v1 e1 v2 e2 … expr)`, which binds the variables one after another and returns the value of the final
expression. Variables follow **lexical scoping**: the innermost binding wins.

## Background

A small interpreter. Three classic components.

**1. Tokeniser.** The only delimiters are spaces and parentheses. Padding every parenthesis with spaces and
splitting on whitespace yields the token list: `(`, `)`, keywords, names, numbers.

**2. Recursive-descent evaluation.** One function evaluates *the expression starting at the current token* and
leaves the position just after it. The grammar tells it what to do:

```text
expr := integer | variable | "(" "add" expr expr ")" | "(" "mult" expr expr ")"
      | "(" "let" (variable expr)* expr ")"
```

- a token that is not `(` is a number (starts with a digit or `-`) or a variable to look up;
- `add` / `mult`: evaluate two sub-expressions recursively;
- `let`: alternate between a name and an expression **until the last item**, which is the body.

**Telling the body from a binding.** In a `let`, the next token is the body if it is `(` (a name cannot start
with a parenthesis) or if the token after it is `)` (nothing follows it). Otherwise it is a variable name to
bind. This one-token lookahead is the only tricky decision in the parser.

**3. Scopes.** Each `let` opens a new scope (a map) on a stack and closes it when it ends. Looking a variable
up searches the stack from the innermost scope outwards: inner bindings *shadow* outer ones, and the outer
value reappears once the inner `let` is finished. Bindings inside one `let` are sequential: each bound
expression sees the bindings before it (`let x 1 y (add x 1) …`), and rebinding the same name replaces the
earlier value.

This is how real interpreters implement environments (a chain of frames). An alternative that avoids the
chain: one global map from name to a **stack of values**, pushing on bind and popping when the `let` ends.

## Approaches

### 1. Tokenise, then evaluate recursively with a stack of scopes for let-bindings

**Complexity.** O(n) tokens; each variable lookup walks the open scopes (O(depth)).

<!-- code: recursive_descent_scopes -->

## The general form

*Evaluate a nested expression language: tokenise, recurse on the grammar, keep an environment.*

- 736 Parse Lisp Expression (scopes).
- 224 / 227 / 772 Basic Calculator I-III (infix with precedence).
- 150 Evaluate Reverse Polish Notation (postfix: a stack, no recursion).
- 1106 Parsing A Boolean Expression, 439 Ternary Expression Parser.
- 385 Mini Parser, 394 Decode String, 726 Number of Atoms.

## Edge cases

- Shadowing, and restoring the outer value after the inner `let` ends.
- Rebinding the same variable within one `let`.
- A bound value that is itself a `let` or refers to earlier variables.
- Negative literals; names containing digits.
- A body that is a bare variable or number.

## Related problems

- 224 Basic Calculator, 772 Basic Calculator III, 1106 Parsing A Boolean Expression, 394.
