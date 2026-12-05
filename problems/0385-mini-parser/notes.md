## The task

Parse a string such as `"[123,[456,[789]]]"` into a `NestedInteger`: a value that is either a single integer or
a list whose elements are again `NestedInteger`s. The string is well formed and contains only digits, `-`, `[`,
`]` and `,`.

## Background

The inverse of problem 341: there a nested structure was read; here it is built from text. The grammar:

```text
value := integer | '[' ']' | '[' value (',' value)* ']'
```

**Recursive descent.** One function parses one `value` at the current position: if it sees a digit or `-`, it
reads an integer; if it sees `[`, it creates a list and calls **itself** for each element until the matching
`]`. A shared position index moves through the string. The code mirrors the grammar line by line; the call
stack holds the lists that are still open.

**An explicit stack.** The same process in one loop over the characters:

```text
'['        the current list (if any) goes onto the stack; start a new list
',' or ']' if a number has just ended, add it to the current list
']'        the current list is complete: pop the enclosing list and add the finished one to it
```

The only delicate point is *when a number ends*: at a `,` or a `]`, but not every `,` or `]` follows a number
(`[[1],2]`: the comma after `]`; `[]`: the bracket right after `[`). Tracking the index where the current
number started and testing "is there at least one character since then" handles all cases.

**The bare integer.** The whole input may be just `324` or `-3`, with no brackets: check for that first.

**The pattern** is the one of problem 394 (Decode String) and of every calculator problem: an opening bracket
suspends the current context, a closing bracket completes the inner value and merges it into the context that
was suspended. JSON parsers work exactly this way.

## Approaches

### 1. One pass with a stack of the lists that are still open

**Complexity.** O(n) time, O(depth) space.

**Choose it when** asked this question.

<!-- code: stack -->

### 2. Recursive descent: parse one value, calling itself for inner lists

**Complexity.** O(n) time, O(depth) recursion.

**Choose it when** you prefer to write the grammar down as code.

<!-- code: recursive_descent -->

## The general form

See the bracket table in [problem 394](../0394-decode-string/README.md). Parsers for nested text:

- 385 Mini Parser (nested lists of integers).
- 394 Decode String, 726 Number of Atoms (brackets with multipliers).
- 224 / 227 / 772 Basic Calculator (arithmetic with precedence).
- 736 Parse Lisp Expression (scopes).
- 297 Serialize and Deserialize Binary Tree, 331 (trees from token streams).

## Edge cases

- A bare integer, positive or negative.
- An empty list, also nested.
- A number directly before `]`, and a `]` directly before `,`.
- Several lists closing in a row.

## Related problems

- 341 Flatten Nested List Iterator, 394 Decode String, 224 Basic Calculator, 297.
