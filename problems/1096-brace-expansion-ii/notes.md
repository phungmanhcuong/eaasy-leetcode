## The task

A grammar describes sets of words:

- a letter `x` denotes `{x}`;
- `{e₁,e₂,…}` denotes the **union** of the sets;
- writing expressions next to each other denotes the set of all **concatenations** (one word from each).

Return the sorted list of distinct words denoted by the expression.

## Background

**This is expression evaluation with two operators.** Union (`,`) plays the role of `+`, concatenation
(juxtaposition) the role of `×`, and braces the role of parentheses. Concatenation binds tighter than the
comma. The values are **sets of strings** instead of numbers.

**Grammar.**

```text
union  := term (',' term)*
term   := factor+
factor := letter | '{' union '}'
```

**Recursive descent.** One function per rule, sharing a position in the input:

- `union` parses a term, then while the next character is `,`, parses another term and takes the set union;
- `term` starts with `{""}` (the neutral element of concatenation) and multiplies in each factor until it
  meets `,`, `}` or the end;
- a factor is a single letter, or a braced `union` (consume `{`, recurse, consume `}`).

The mutual recursion mirrors the nesting of the braces, exactly as in an arithmetic expression parser (224,
772).

**Sets remove duplicates** (`{a,{a,b}}` → `a, b`); sort at the end.

**Alternative: two stacks** (operands and operators) with an explicit concatenation operator inserted
between adjacent factors: the shunting-yard method. The recursive version is shorter and harder to get
wrong.

**Family.** 1087 (brace expansion I: no nesting), 394 (decode string: repetition instead of union), 726
(number of atoms), 736 (Lisp expression), 770.

## Approaches

### 1. Recursive descent: an expression is a union of terms, a term is a product of factors, a factor is a letter or a braced expression

**Complexity.** Proportional to the total size of the intermediate sets.

<!-- code: recursive_descent -->

## The general form

*Parse a nested expression: one recursive function per precedence level.*

- 1096 Brace Expansion II (union and concatenation of string sets).
- 224 Basic Calculator, 772 Basic Calculator III (numbers with + − × ÷).
- 394 Decode String, 726 Number of Atoms.
- 736 Parse Lisp Expression, 1106 Parsing A Boolean Expression.
- 385 Mini Parser.

## Edge cases

- A single letter or a plain word.
- Duplicates produced by different branches.
- Braces nested several levels deep.
- A product inside a union (`{a,bc{d,e}}`): precedence.

## Related problems

- 394 Decode String, 224 Basic Calculator, 1106.
